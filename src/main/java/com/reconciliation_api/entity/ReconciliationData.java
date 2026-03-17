package com.reconciliation_api.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "reconcilliation_data")
public class ReconciliationData {

    @Id
    @Column(name = "magento_id")
    private Long magentoId;

    @Column(name = "sku")
    private String sku;

    @Column(name = "warehouse_id")
    private String warehouseId;

    @Column(name = "warehouse_name")
    private String warehouseName;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "inward")
    private Integer inward;

    @Column(name = "outward")
    private Integer outward;

    @Column(name = "current_closing_stock")
    private Integer currentClosingStock;

    @Column(name = "mode")
    private String mode;

    @Column(name = "magento_move_date")
    private LocalDateTime magentoMoveDate;

    @Column(name = "zoho_id")
    private Long zohoId;

    @Column(name = "transfer_id")
    private String transferId;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "operation_type")
    private String operationType;

    @Column(name = "source_location")
    private String sourceLocation;

    @Column(name = "destination_location")
    private String destinationLocation;

    @Column(name = "zoho_move_date")
    private LocalDateTime zohoMoveDate;


}
