package com.reconciliation_api.entity;
import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "final_zoho")
public class ZohobooksData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "sku")
    private String sku;

    @Column(name = "zoho_move_date")
    private LocalDate moveDate;

    @Column(name = "Opening")
    private Integer opening;

    @Column(name = "Inward")
    private Integer inward;

    @Column(name = "Sale")
    private Integer sale;

    @Column(name = "Transfer_Out")
    private Integer transferOut;

    @Column(name = "Adj")
    private Integer adj;

    @Column(name = "Closing")
    private Integer closing;


    // getters and setters

    public Long getId() {
        return id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getProductName() {
        return productName;
    }  

    public LocalDate getMoveDate() {
        return moveDate;
    }

    public Integer getOpening() {
        return opening;
    }

    public Integer getInward() {
        return inward;
    }

    public Integer getSale() {
        return sale;
    }

    public Integer getTransferOut() {
        return transferOut;
    }

    public Integer getAdj() {
        return adj;
    }

    public Integer getClosing() {
        return closing;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setOpening(Integer opening) {
        this.opening = opening;
    }

    public void setInward(Integer inward) {
        this.inward = inward;
    }

    public void setSale(Integer sale) {
        this.sale = sale;
    }

    public void setTransferOut(Integer transferOut) {
        this.transferOut = transferOut;
    }

    public void setAdj(Integer adj) {
        this.adj = adj;
    }

    public void setClosing(Integer closing) {
        this.closing = closing;
    }

    public void setMoveDate(LocalDate moveDate) {
        this.moveDate = moveDate;
    }
    
}