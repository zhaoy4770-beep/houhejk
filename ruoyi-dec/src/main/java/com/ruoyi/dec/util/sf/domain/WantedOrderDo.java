package com.ruoyi.dec.util.sf.domain;


public class WantedOrderDo {

    /**
     * 运单号
     */
    private String waybillNo;
    /**
     * 1转寄，2退回,4再派,8修改收件人信息,10修改代收货款,12作废
     */
    private String serviceCode;
    /**
     * 发起方
     */
    private String role;
    /**
     * 付款类型
     */
    private String payMode;
    /**
     * 月结卡号
     */
    private String monthlyCardNo;
    /**
     * 产品类型
     */
    private String productType;
    /**
     * 代收货款金额
     */
    private Double codAmount;
    /**
     * 新目的地信息
     */
    private NewDestAddressReqDTO newDestAddress;

    public String getWaybillNo() {
        return waybillNo;
    }

    public void setWaybillNo(String waybillNo) {
        this.waybillNo = waybillNo;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPayMode() {
        return payMode;
    }

    public void setPayMode(String payMode) {
        this.payMode = payMode;
    }

    public String getMonthlyCardNo() {
        return monthlyCardNo;
    }

    public void setMonthlyCardNo(String monthlyCardNo) {
        this.monthlyCardNo = monthlyCardNo;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public Double getCodAmount() {
        return codAmount;
    }

    public void setCodAmount(Double codAmount) {
        this.codAmount = codAmount;
    }

    public NewDestAddressReqDTO getNewDestAddress() {
        return newDestAddress;
    }

    public void setNewDestAddress(NewDestAddressReqDTO newDestAddress) {
        this.newDestAddress = newDestAddress;
    }

    @Override
    public String toString() {
        return "WantedOrderDo{" +
                "waybillNo='" + waybillNo + '\'' +
                ", serviceCode='" + serviceCode + '\'' +
                ", role='" + role + '\'' +
                ", payMode='" + payMode + '\'' +
                ", monthlyCardNo='" + monthlyCardNo + '\'' +
                ", productType='" + productType + '\'' +
                ", codAmount=" + codAmount +
                ", newDestAddress=" + newDestAddress +
                '}';
    }
}
