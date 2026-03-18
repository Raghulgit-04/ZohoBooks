package com.reconciliation_api.DTO;
import lombok.Data;

@Data
public class ReconResponse {

    private String sku;
    private String productName;

    private Integer magentoOpening;
    private Integer magentoInward;
    private Integer magentoSale;
    private Integer magentoTransferOut;
    private Integer magentoAdj;
    private Integer magentoClosing;
    private String warehouseName;


    private Integer zohoOpening;
    private Integer zohoInward;
    private Integer zohoSale;
    private Integer zohoTransferOut;
    private Integer zohoAdj;
    private Integer zohoClosing;

    private Integer variance;
    private String status;
    
    
    

}