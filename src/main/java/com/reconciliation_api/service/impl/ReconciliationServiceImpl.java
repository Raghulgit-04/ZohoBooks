package com.reconciliation_api.service.impl;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reconciliation_api.DTO.ReconRequest;
import com.reconciliation_api.DTO.ReconResponse;
import com.reconciliation_api.DTO.SkuResponse;
import com.reconciliation_api.entity.MagentoData;
import com.reconciliation_api.entity.ReconciliationData;
import com.reconciliation_api.entity.ZohobooksData;
import com.reconciliation_api.repository.MagentoRepository;
import com.reconciliation_api.repository.ZohoRepository;
import com.reconciliation_api.service.ReconciliationService;

@Service
public class ReconciliationServiceImpl implements ReconciliationService {

    @Autowired
    private MagentoRepository magentoRepository;

    @Autowired
    private ZohoRepository zohoRepository;

    @Override
    public List<ReconResponse> getReconData(ReconRequest request) {
        List<ReconResponse> result = new ArrayList<>();

        // 1. Parsing Date Range from Request
        LocalDate fromDate = null;
        LocalDate toDate = null;
        if (request.getFromDate() != null && !request.getFromDate().trim().isEmpty() &&
                request.getToDate() != null && !request.getToDate().trim().isEmpty()) {
            try {
                fromDate = LocalDate.parse(request.getFromDate().trim());
                toDate = LocalDate.parse(request.getToDate().trim());
            } catch (DateTimeParseException e) {
                System.err.println("[Recon] Invalid date format: " + request.getFromDate());
            }
        }

        // 2. Fetch Zoho Records (Driven by moveDate)
        // Since Zoho has the date, we drive the logic from Zoho to ensure
        // we only get records for the requested date range.
        List<ZohobooksData> zohoList;
        if (fromDate != null && toDate != null) {
            zohoList = zohoRepository.findByMoveDateBetween(fromDate, toDate);
        } else {
            zohoList = zohoRepository.findAll();
        }

        // 3. Process each Zoho Record
        for (ZohobooksData zoho : zohoList) {

            // Apply SKU and Product Filters if provided
            if (request.getSku() != null && !request.getSku().trim().isEmpty() &&
                    !request.getSku().equalsIgnoreCase(zoho.getSku())) {
                continue;
            }
            if (request.getProductName() != null && !request.getProductName().trim().isEmpty() &&
                    !request.getProductName().equalsIgnoreCase(zoho.getProductName())) {
                continue;
            }

            // 4. Find matching Magento record
            // Since magento_data contains multiple snapshots per SKU (history),
            // but the user wants ONE record per Zoho entry, we filter by warehouse
            // and pick the correct match.
            List<MagentoData> magentoRecords = magentoRepository.findBySku(zoho.getSku());

            // To prevent duplicates, we only want ONE match per Warehouse for this SKU.
            // If the user specifies a warehouse, we find that one.
            // If not, we take the entries but we must be careful not to return the whole
            // history.

            String reqWarehouse = request.getWarehouseId();
            boolean hasWarehouseFilter = reqWarehouse != null && !reqWarehouse.trim().isEmpty();

            // We'll use a temporary list to track matched warehouses for this Zoho record
            // to avoid showing multiple history snapshots for the same warehouse.
            List<String> matchedWarehouses = new ArrayList<>();

            for (MagentoData mag : magentoRecords) {

                // Filter by Warehouse if requested
                if (hasWarehouseFilter && !reqWarehouse.equalsIgnoreCase(mag.getWarehouseName())) {
                    continue;
                }

                // IMPORTANT: Since magento_data has multiple rows for the same SKU/Warehouse
                // (history),
                // we only take the FIRST one we encounter (latest/current) to ensure ONE record
                // is returned.
                if (matchedWarehouses.contains(mag.getWarehouseName().toLowerCase())) {
                    continue;
                }
                matchedWarehouses.add(mag.getWarehouseName().toLowerCase());

                // 5. Build Response Entry
                ReconResponse dto = new ReconResponse();
                dto.setSku(zoho.getSku());
                dto.setProductName(zoho.getProductName());

                // Zoho Values
                dto.setZohoOpening(zoho.getOpening());
                dto.setZohoInward(zoho.getInward());
                dto.setZohoSale(zoho.getSale());
                dto.setZohoTransferOut(zoho.getTransferOut());
                dto.setZohoAdj(zoho.getAdj());
                dto.setZohoClosing(zoho.getClosing());

                // Magento Values
                dto.setMagentoOpening(mag.getOpening());
                dto.setMagentoInward(mag.getInward());
                dto.setMagentoSale(mag.getSale());
                dto.setMagentoTransferOut(mag.getTransferOut());
                dto.setMagentoAdj(mag.getAdj());
                dto.setMagentoClosing(mag.getClosing());

                dto.setWarehouseName(mag.getWarehouseName()); 

                // Variance & Status
                int variance = (mag.getClosing() != null ? mag.getClosing() : 0) -
                        (zoho.getClosing() != null ? zoho.getClosing() : 0);
                dto.setVariance(variance);
                dto.setStatus(variance == 0 ? "Matched" : "Mismatch");

                result.add(dto);
            }
        }

        return result;
    }

    @Override
    public List<ReconciliationData> getAllData() {
        throw new UnsupportedOperationException("Unimplemented method 'getAllData'");
    }

    @Override
    public List<SkuResponse> getAllSKU() {
        return zohoRepository.getAllSKU();
    }

    @Override
    public List<ZohobooksData> findByProductName(String productName) {
        return zohoRepository.findByProductName(productName);
    }
}