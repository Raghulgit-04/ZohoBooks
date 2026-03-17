package com.reconciliation_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.reconciliation_api.entity.MagentoData;
import java.util.Optional;

@Repository
public interface MagentoRepository extends JpaRepository<MagentoData, Long> {

    Optional<MagentoData> findByProductName(String productName);
    Optional<MagentoData> findBySku(String sku);
    

}