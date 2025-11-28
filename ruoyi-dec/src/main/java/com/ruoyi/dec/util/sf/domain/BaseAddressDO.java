package com.ruoyi.dec.util.sf.domain;


/**
 * @author:80003823 - fei.liang
 * @Date: 2019/6/21 15:26
 **/
public class BaseAddressDO {

    /**
     * 包裹重量
     */
    private String parcelWeighs;
    /**
     * 快递产品方式
     */
    private String expressType;
    /**
     * 寄件地址-省
     */
    private String srcProvince;
    /**
     * 寄件地址-市
     */
    private String srcCity;
    /**
     * 寄件地址-区
     */
    private String srcDistrict;
    /**
     * 寄件地址-详细地址
     */
    public String srcAddress;
    /**
     * 收件地址-省
     */
    private String destProvince;
    /**
     * 收件地址-市
     */
    private String destCity;
    /**
     * 收件地址-区
     */
    private String destDistrict;
    /**
     * 收件地址-详细地址
     */
    public String destAddress;

    public String getParcelWeighs() {
        return parcelWeighs;
    }

    public void setParcelWeighs(String parcelWeighs) {
        this.parcelWeighs = parcelWeighs;
    }

    public String getExpressType() {
        return expressType;
    }

    public void setExpressType(String expressType) {
        this.expressType = expressType;
    }

    public String getSrcProvince() {
        return srcProvince;
    }

    public void setSrcProvince(String srcProvince) {
        this.srcProvince = srcProvince;
    }

    public String getSrcCity() {
        return srcCity;
    }

    public void setSrcCity(String srcCity) {
        this.srcCity = srcCity;
    }

    public String getSrcDistrict() {
        return srcDistrict;
    }

    public void setSrcDistrict(String srcDistrict) {
        this.srcDistrict = srcDistrict;
    }

    public String getSrcAddress() {
        return srcAddress;
    }

    public void setSrcAddress(String srcAddress) {
        this.srcAddress = srcAddress;
    }

    public String getDestProvince() {
        return destProvince;
    }

    public void setDestProvince(String destProvince) {
        this.destProvince = destProvince;
    }

    public String getDestCity() {
        return destCity;
    }

    public void setDestCity(String destCity) {
        this.destCity = destCity;
    }

    public String getDestDistrict() {
        return destDistrict;
    }

    public void setDestDistrict(String destDistrict) {
        this.destDistrict = destDistrict;
    }

    public String getDestAddress() {
        return destAddress;
    }

    public void setDestAddress(String destAddress) {
        this.destAddress = destAddress;
    }

    @Override
    public String toString() {
        return "BaseAddressDO{" +
                "parcelWeighs='" + parcelWeighs + '\'' +
                ", expressType='" + expressType + '\'' +
                ", srcProvince='" + srcProvince + '\'' +
                ", srcCity='" + srcCity + '\'' +
                ", srcDistrict='" + srcDistrict + '\'' +
                ", srcAddress='" + srcAddress + '\'' +
                ", destProvince='" + destProvince + '\'' +
                ", destCity='" + destCity + '\'' +
                ", destDistrict='" + destDistrict + '\'' +
                ", destAddress='" + destAddress + '\'' +
                '}';
    }
}
