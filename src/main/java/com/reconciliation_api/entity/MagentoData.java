package com.reconciliation_api.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "magento_data")
public class MagentoData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sku")
    private String sku;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "Opening")
    private Integer opening;

    @Column(name = "Inward")
    private Integer inward;

    @Column(name = "Sale")
    private Integer sale;

    @Column(name = "warehouse_name")
    private String warehouseName;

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

    public String getProductName() {
        return productName;
    }

    public String getWarehouseName() {
        return warehouseName;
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

    public void setSku(String sku) {
        this.sku = sku;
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

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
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
}