package com.ruoyi.dec.util.sf.domain;


public class QuerySfWaybillDo {
    /**
     * 运单号
     */
    private String waybillNo;
    /**
     * 1:表示按订单查询  ; 2:表示按运单查询
     */
    private String trackingType;

    private String trackingNumber;
    /**
     * 订单号
     */
    private String orderId;
    /**
     * 校验手机号
     */
    private String phone;
    /**
     * 月结卡号
     */
    private String monthlyCardNo;

    public String getWaybillNo() {
        return waybillNo;
    }

    public void setWaybillNo(String waybillNo) {
        this.waybillNo = waybillNo;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMonthlyCardNo() {
        return monthlyCardNo;
    }

    public void setMonthlyCardNo(String monthlyCardNo) {
        this.monthlyCardNo = monthlyCardNo;
    }

    public String getTrackingType() {
        return trackingType;
    }

    public void setTrackingType(String trackingType) {
        this.trackingType = trackingType;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    @Override
    public String toString() {
        return "QuerySfWaybillDo{" +
                "waybillNo='" + waybillNo + '\'' +
                ", trackingType='" + trackingType + '\'' +
                ", orderId='" + orderId + '\'' +
                ", phone='" + phone + '\'' +
                ", monthlyCardNo='" + monthlyCardNo + '\'' +
                '}';
    }
}
