package com.reconciliation_api.service;

import java.util.List;

import com.reconciliation_api.DTO.ReconRequest;
import com.reconciliation_api.DTO.ReconResponse;
import com.reconciliation_api.DTO.SkuResponse;
import com.reconciliation_api.entity.ReconciliationData;
import com.reconciliation_api.entity.ZohobooksData;

public interface ReconciliationService {

    List<ReconciliationData> getAllData();
    List<SkuResponse> getAllSKU();
    List<ZohobooksData> findByProductName(String productName);
    List<ReconResponse> getReconData(ReconRequest request);
}