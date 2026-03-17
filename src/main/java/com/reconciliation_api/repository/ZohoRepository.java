package com.reconciliation_api.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.reconciliation_api.DTO.skuResponse;
import com.reconciliation_api.entity.ZohobooksData;

@Repository
public interface ZohoRepository extends JpaRepository<ZohobooksData, Long> {

    List<ZohobooksData> findByProductName(String productName);

    List<ZohobooksData> findBySku(String sku);

    // Fetch all zoho rows within a date range (across all SKUs)
    // Used as the primary driver for the reconciliation response
    @Query("SELECT z FROM ZohobooksData z WHERE z.moveDate BETWEEN :fromDate AND :toDate")
    List<ZohobooksData> findByMoveDateBetween(
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    // Fetch zoho rows for a specific SKU within a date range
    @Query("SELECT z FROM ZohobooksData z WHERE z.sku = :sku AND z.moveDate BETWEEN :fromDate AND :toDate")
    List<ZohobooksData> findBySkuAndMoveDateBetween(
            @Param("sku") String sku,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate);

    @Query(value = """
                SELECT
                    id as id,
                    product_name as productName,
                    sku as sku
                FROM Zohobooks_stock_item_transaction
                WHERE sku IS NOT NULL
            """, nativeQuery = true)
    List<skuResponse> getAllSKU();
}