package com.reconciliation_api.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
@Data
@Entity
@Table(name = "Warehouse_master")
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "wh_id")
    private String whId;

    @Column(name = "magento_id")
    private String magentoId;

    @Column(name = "zohobooks_id")
    private String zohobooksId;

    @Column(name = "magento_name")
    private String magentoName;

    @Column(name = "zoho_name")
    private String zohoName;

    @Column(name = "status")
    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // getters and setters
}