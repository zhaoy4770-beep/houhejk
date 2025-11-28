package com.ruoyi.dec.util.sf.domain;

/**
 * Class Description
 *
 * @author zhangqian
 * @date 2022/2/23
 */
public class SubMailNoDO {

    private String hospitalCode;

    private String orderNo;

    private Object parcelQuantity;

    public String getHospitalCode() {
        return hospitalCode;
    }

    public void setHospitalCode(String hospitalCode) {
        this.hospitalCode = hospitalCode;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public Object getParcelQuantity() {
        return parcelQuantity;
    }

    public void setParcelQuantity(Object parcelQuantity) {
        this.parcelQuantity = parcelQuantity;
    }

    @Override
    public String toString() {
        return "SubMailNoDO{" +
                "hospitalCode='" + hospitalCode + '\'' +
                ", orderNo='" + orderNo + '\'' +
                ", parcelQuantity=" + parcelQuantity +
                '}';
    }
}
