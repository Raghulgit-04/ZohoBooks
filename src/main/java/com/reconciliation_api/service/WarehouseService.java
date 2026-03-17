package com.reconciliation_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.reconciliation_api.entity.Warehouse;

@Service
public interface WarehouseService {

    List<Warehouse> getAllBranches();
}