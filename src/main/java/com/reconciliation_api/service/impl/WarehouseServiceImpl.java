package com.reconciliation_api.service.impl;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.reconciliation_api.entity.Warehouse;
import com.reconciliation_api.repository.WarehouseRepository;
import com.reconciliation_api.service.WarehouseService;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Override
    public List<Warehouse> getAllBranches() {
        return warehouseRepository.findAll();
    }
}
