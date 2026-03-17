package com.reconciliation_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.reconciliation_api.DTO.ReconRequest;
import com.reconciliation_api.DTO.ReconResponse;
import com.reconciliation_api.DTO.skuResponse;
import com.reconciliation_api.entity.ReconciliationData;
import com.reconciliation_api.entity.Warehouse;
import com.reconciliation_api.service.ReconciliationService;
import com.reconciliation_api.service.WarehouseService;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api")
public class ReconciliationController {

    @Autowired
    private ReconciliationService reconciliationService;

    @Autowired
    private WarehouseService warehouseService;

    @GetMapping("/totalStockSummary")
    public List<ReconciliationData> getAllData() {
        return reconciliationService.getAllData();
    }
    @PostMapping("/centralWarehouse")
    public List<ReconResponse> getReconData(@RequestBody ReconRequest request) {

        return reconciliationService.getReconData(request);

    }
    
    @GetMapping("/allBranches")
    public List<Warehouse> getAllBranches() {
        return warehouseService.getAllBranches();
    }
    
    @GetMapping("/allSKU")
    public List<skuResponse> getAllSKU() {
        return reconciliationService.getAllSKU();
    }

}   

