package com.reconciliation_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.reconciliation_api.entity.MagentoData;
import java.util.List;

@Repository
public interface MagentoRepository extends JpaRepository<MagentoData, Long> {

    @Query("SELECT m FROM MagentoData m WHERE m.productName = :productName ORDER BY m.id DESC")
    List<MagentoData> findByProductName(@Param("productName") String productName);

    // Ordered by ID DESC so the newest history/snapshot is always first in the list
    @Query("SELECT m FROM MagentoData m WHERE m.sku = :sku ORDER BY m.id DESC")
    List<MagentoData> findBySku(@Param("sku") String sku);
}