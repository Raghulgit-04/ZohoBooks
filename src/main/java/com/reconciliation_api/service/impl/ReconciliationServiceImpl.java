package com.reconciliation_api.service.impl;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reconciliation_api.DTO.ReconRequest;
import com.reconciliation_api.DTO.ReconResponse;
import com.reconciliation_api.DTO.skuResponse;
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

        // ─── Step 1: Parse date range from frontend ───────────────────────────────
        // Payload: { "fromDate": "2024-11-01", "toDate": "2025-11-30" }
        // If both are absent/empty → no date filter → return all zoho records
        LocalDate fromDate = null;
        LocalDate toDate = null;

        String rawFrom = request.getFromDate();
        String rawTo = request.getToDate();

        if (rawFrom != null && !rawFrom.trim().isEmpty()
                && rawTo != null && !rawTo.trim().isEmpty()) {
            try {
                fromDate = LocalDate.parse(rawFrom.trim()); // "YYYY-MM-DD"
                toDate = LocalDate.parse(rawTo.trim());
                System.out.println("[DateFilter] fromDate=" + fromDate + "  toDate=" + toDate);
            } catch (DateTimeParseException e) {
                System.err.println("[DateFilter] Invalid date format: fromDate=" + rawFrom + ", toDate=" + rawTo);
            }
        } else {
            System.out.println("[DateFilter] No date filter — returning all records");
        }

        // ─── Step 2: Fetch Zoho records filtered by date ──────────────────────────
        // Drive the loop from Zoho (date-filtered) → then look up Magento by SKU.
        // This guarantees: 1 Zoho row = 1 response entry (no Magento duplicates).
        List<ZohobooksData> zohoList;

        if (fromDate != null && toDate != null) {
            // SQL-level date filter → only rows where zoho_move_date BETWEEN fromDate AND
            // toDate
            zohoList = zohoRepository.findByMoveDateBetween(fromDate, toDate);
        } else {
            // No date filter → fetch all zoho records
            zohoList = zohoRepository.findAll();
        }

        // ─── Step 3: Build response ───────────────────────────────────────────────
        for (ZohobooksData zoho : zohoList) {

            // SKU filter (optional — sent from frontend)
            if (request.getSku() != null && !request.getSku().trim().isEmpty()
                    && !request.getSku().equalsIgnoreCase(zoho.getSku())) {
                continue;
            }

            // Product name filter (optional)
            if (request.getProductName() != null && !request.getProductName().trim().isEmpty()
                    && !request.getProductName().equalsIgnoreCase(zoho.getProductName())) {
                continue;
            }

            // Look up the ONE Magento record for this SKU
            Optional<MagentoData> magOpt = magentoRepository.findBySku(zoho.getSku());
            if (magOpt.isEmpty()) {
                continue; // no matching Magento record → skip
            }
            MagentoData mag = magOpt.get();

            // Warehouse filter — empty string means "show all"
            String wId = request.getWarehouseId();
            if (wId != null && !wId.trim().isEmpty()
                    && !wId.equalsIgnoreCase(mag.getWarehouseName())) {
                continue;
            }

            // Build response DTO — 1 Zoho row = 1 response entry
            ReconResponse dto = new ReconResponse();

            dto.setSku(mag.getSku());
            dto.setProductName(mag.getProductName());

            // Magento values
            dto.setMagentoOpening(mag.getOpening());
            dto.setMagentoInward(mag.getInward());
            dto.setMagentoSale(mag.getSale());
            dto.setMagentoTransferOut(mag.getTransferOut());
            dto.setMagentoAdj(mag.getAdj());
            dto.setMagentoClosing(mag.getClosing());

            // Zoho values
            dto.setZohoOpening(zoho.getOpening());
            dto.setZohoInward(zoho.getInward());
            dto.setZohoSale(zoho.getSale());
            dto.setZohoTransferOut(zoho.getTransferOut());
            dto.setZohoAdj(zoho.getAdj());
            dto.setZohoClosing(zoho.getClosing());

            // Variance & status
            int variance = mag.getClosing() - zoho.getClosing();
            dto.setVariance(variance);
            dto.setStatus(variance == 0 ? "Matched" : "Mismatch");

            result.add(dto);
        }

        return result;
    }

    @Override
    public List<ReconciliationData> getAllData() {
        throw new UnsupportedOperationException("Unimplemented method 'getAllData'");
    }

    @Override
    public List<skuResponse> getAllSKU() {
        return zohoRepository.getAllSKU();
    }

    @Override
    public List<ZohobooksData> findByProductName(String productName) {
        return zohoRepository.findByProductName(productName);
    }
}