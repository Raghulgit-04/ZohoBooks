package com.reconciliation_api.service;

import java.util.List;

import com.reconciliation_api.DTO.ReconRequest;
import com.reconciliation_api.DTO.ReconResponse;
import com.reconciliation_api.DTO.skuResponse;
import com.reconciliation_api.entity.ReconciliationData;
import com.reconciliation_api.entity.ZohobooksData;

public interface ReconciliationService {

    List<ReconciliationData> getAllData();
    List<skuResponse> getAllSKU();
    List<ZohobooksData> findByProductName(String productName);
    public List<ReconResponse> getReconData(ReconRequest request);

}