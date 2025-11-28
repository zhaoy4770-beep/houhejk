package com.ruoyi.dec.util.sf.domain;


import lombok.Data;

import java.util.Date;

@Data
public class OrderThirdDO {
    /**
     * BSP订单号
     */
    private String bspOrderNo;

    /**
     * 下单时间yyyy-MM-dd HH:mm:ss
     */
    private Date orderDate;
    /**
     * 运费付款方式
     */
    private Integer payMethod;
    /**
     * 使用的顺丰产品类型 标快
     */
    private String expressType;
    /**
     * 医院代码
     */
    private String hospitalCode;
    /**
     * 产品Code
     */
    private String productCode;

    /**
     * 患者姓名
     */
    private String patientName;
    /**
     * 患者电话
     */
    private String patientPhone;
    /**
     * 患者身份证号
     */
    private String patientIdentityCardNo;

    /**
     * 寄件人姓名
     */
    private String srcName;
    /**
     * 寄件人电话
     */
    private String srcPhone;
    /**
     * 寄件人省份
     */
    private String srcProvince;
    /**
     * 寄件人城市
     */
    private String srcCity;
    /**
     * 寄件人镇区
     */
    private String srcDistrict;
    /**
     * 寄件人详细地址
     */
    private String srcAddress;

    /**
     * 寄件公司
     */
    private String srcCompany;

    /**
     * 收件人姓名
     */
    private String destName;
    /**
     * 收件人省份
     */
    private String destProvince;
    /**
     * 收件人城市
     */
    private String destCity;
    /**
     * 收件人镇区
     */
    private String destDistrict;
    /**
     * 收件人详细地址
     */
    private String destAddress;
    /**
     * 收件人电话
     */
    private String destPhone;
    /**
     * 包裹重量
     */
    private String parcelWeighs;
    /**
     * 件数
     */
    private Integer packagesNo;
    /**
     * 寄托物内容
     */
    private String depositumInfo;
    /**
     * 寄托物数量
     */
    private String depositumNo;

    /**
     * 备注
     */
    private String remark;
    /**
     * 月结卡号
     */
    private String monthlyCard;
    /**
     * 是否下call 0:不下call 1:下call
     */
    private String callFlag;
    /** 下call时间/上门取件时间 **/
    private String sendStartTime;
    /**
     *  下微派任务：1 下单任务; 否则不下单
     */
    private Integer orderTaskFlag;
    /**
     *  微派产品编码
     */
    private String orderTaskCode;
    /**
     *  微派核销码：某些产品编码需要
     */
    private String verifyCode;
    /**
     * 是否需要口令签收
     */
    private Boolean signFlag;

    /**
     * 声明价值
     */
    private Long statementValue;

//    // "标准包装金额")
//    private Long packStandardMoney;

    /**
     * 个性化包装金额
     */
    private Long packIndividuationMoney;
    /**
     * 代收金额
     */
    private Long collectionMoney;
    /**
     * 代收卡号
     */
    private String collectionNo;

    /**
     * 是否需要交接,0-不需要，1-需要
     */
    private Integer needHandover;

    /**
     * 客户处方单号,如有多个处方单号则用逗号拼接
     */
    private String prescriptionNos;

    /**
     * 配送方式,0-常温，1-温控
     */
    private Integer deliveryMethod;

    //签回单相关字段
    /**
     * 是否返回签回单（签单返还）的运单号，支持以下值： 1：要求  其它为不要求
     */
    private String needReturnTrackingNumber;

    /**
     * 是否需要温度追溯增值服务(离线),1-需要，其他为不需要
     */
    private Integer needTemperatureRetrospect;

    /**
     * 是否需要温度追溯（实时）增值服务,1-需要，0-不需要（默认）
     */
    private Integer needTemperatureMonitoring;

    /**
     * 患者姓名
     */
    private String mailNo;

    /**
     * "电子签收照片类型，为空时表示不需要该增值服务服务" +
     *             "拍照类型1：身份证正面照\n" +
     *             "拍照类型2：身份证反面照\n" +
     *             "拍照类型3：手持身份证上半身照\n" +
     *             "拍照类型4：代签人身份证正面\n" +
     *             "拍照类型5：代签人身份证反面\n" +
     *             "拍照类型6：代签人手持身份证上半身照\n" +
     *             "拍照类型7：收件人身份证正面方协议空白处照\n" +
     *             "拍照类型8：手持协议照\n" +
     *             "验证类型9：NFC身份证验证\n" +
     *             "验证类型10：OCR身份证识别\n" +
     *             "拍照类型11：ETC（车身45°/签收单/设备激活照）\n" +
     *             "拍照类型12：签收回执\n" +
     *             "拍类类型13：签单返还电子图片"
     */
    private Integer esignPictureType;


    private String takeMedicineIdentityName;

    private String takeMedicineIdentityValue;

    private String insureType;

    public String getBspOrderNo() {
        return bspOrderNo;
    }

    public void setBspOrderNo(String bspOrderNo) {
        this.bspOrderNo = bspOrderNo;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public Integer getPayMethod() {
        return payMethod;
    }

    public void setPayMethod(Integer payMethod) {
        this.payMethod = payMethod;
    }

    public String getExpressType() {
        return expressType;
    }

    public void setExpressType(String expressType) {
        this.expressType = expressType;
    }

    public String getHospitalCode() {
        return hospitalCode;
    }

    public void setHospitalCode(String hospitalCode) {
        this.hospitalCode = hospitalCode;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientPhone() {
        return patientPhone;
    }

    public void setPatientPhone(String patientPhone) {
        this.patientPhone = patientPhone;
    }

    public String getPatientIdentityCardNo() {
        return patientIdentityCardNo;
    }

    public void setPatientIdentityCardNo(String patientIdentityCardNo) {
        this.patientIdentityCardNo = patientIdentityCardNo;
    }

    public String getSrcName() {
        return srcName;
    }

    public void setSrcName(String srcName) {
        this.srcName = srcName;
    }

    public String getSrcPhone() {
        return srcPhone;
    }

    public void setSrcPhone(String srcPhone) {
        this.srcPhone = srcPhone;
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

    public String getSrcCompany() {
        return srcCompany;
    }

    public void setSrcCompany(String srcCompany) {
        this.srcCompany = srcCompany;
    }

    public String getDestName() {
        return destName;
    }

    public void setDestName(String destName) {
        this.destName = destName;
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

    public String getDestPhone() {
        return destPhone;
    }

    public void setDestPhone(String destPhone) {
        this.destPhone = destPhone;
    }

    public String getParcelWeighs() {
        return parcelWeighs;
    }

    public void setParcelWeighs(String parcelWeighs) {
        this.parcelWeighs = parcelWeighs;
    }

    public Integer getPackagesNo() {
        return packagesNo;
    }

    public void setPackagesNo(Integer packagesNo) {
        this.packagesNo = packagesNo;
    }

    public String getDepositumInfo() {
        return depositumInfo;
    }

    public void setDepositumInfo(String depositumInfo) {
        this.depositumInfo = depositumInfo;
    }

    public String getDepositumNo() {
        return depositumNo;
    }

    public void setDepositumNo(String depositumNo) {
        this.depositumNo = depositumNo;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getMonthlyCard() {
        return monthlyCard;
    }

    public void setMonthlyCard(String monthlyCard) {
        this.monthlyCard = monthlyCard;
    }

    public String getCallFlag() {
        return callFlag;
    }

    public void setCallFlag(String callFlag) {
        this.callFlag = callFlag;
    }

    public String getSendStartTime() {
        return sendStartTime;
    }

    public void setSendStartTime(String sendStartTime) {
        this.sendStartTime = sendStartTime;
    }

    public Integer getOrderTaskFlag() {
        return orderTaskFlag;
    }

    public void setOrderTaskFlag(Integer orderTaskFlag) {
        this.orderTaskFlag = orderTaskFlag;
    }

    public String getOrderTaskCode() {
        return orderTaskCode;
    }

    public void setOrderTaskCode(String orderTaskCode) {
        this.orderTaskCode = orderTaskCode;
    }

    public String getVerifyCode() {
        return verifyCode;
    }

    public void setVerifyCode(String verifyCode) {
        this.verifyCode = verifyCode;
    }

    public Boolean getSignFlag() {
        return signFlag;
    }

    public void setSignFlag(Boolean signFlag) {
        this.signFlag = signFlag;
    }

    public Long getStatementValue() {
        return statementValue;
    }

    public void setStatementValue(Long statementValue) {
        this.statementValue = statementValue;
    }

    public Long getPackIndividuationMoney() {
        return packIndividuationMoney;
    }

    public void setPackIndividuationMoney(Long packIndividuationMoney) {
        this.packIndividuationMoney = packIndividuationMoney;
    }

    public Long getCollectionMoney() {
        return collectionMoney;
    }

    public void setCollectionMoney(Long collectionMoney) {
        this.collectionMoney = collectionMoney;
    }

    public String getCollectionNo() {
        return collectionNo;
    }

    public void setCollectionNo(String collectionNo) {
        this.collectionNo = collectionNo;
    }

    public Integer getNeedHandover() {
        return needHandover;
    }

    public void setNeedHandover(Integer needHandover) {
        this.needHandover = needHandover;
    }

    public String getPrescriptionNos() {
        return prescriptionNos;
    }

    public void setPrescriptionNos(String prescriptionNos) {
        this.prescriptionNos = prescriptionNos;
    }

    public Integer getDeliveryMethod() {
        return deliveryMethod;
    }

    public void setDeliveryMethod(Integer deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    public String getNeedReturnTrackingNumber() {
        return needReturnTrackingNumber;
    }

    public void setNeedReturnTrackingNumber(String needReturnTrackingNumber) {
        this.needReturnTrackingNumber = needReturnTrackingNumber;
    }

    public Integer getNeedTemperatureRetrospect() {
        return needTemperatureRetrospect;
    }

    public void setNeedTemperatureRetrospect(Integer needTemperatureRetrospect) {
        this.needTemperatureRetrospect = needTemperatureRetrospect;
    }

    public Integer getNeedTemperatureMonitoring() {
        return needTemperatureMonitoring;
    }

    public void setNeedTemperatureMonitoring(Integer needTemperatureMonitoring) {
        this.needTemperatureMonitoring = needTemperatureMonitoring;
    }

    public Integer getEsignPictureType() {
        return esignPictureType;
    }

    public void setEsignPictureType(Integer esignPictureType) {
        this.esignPictureType = esignPictureType;
    }



    public String getTakeMedicineIdentityName() {
        return takeMedicineIdentityName;
    }

    public void setTakeMedicineIdentityName(String takeMedicineIdentityName) {
        this.takeMedicineIdentityName = takeMedicineIdentityName;
    }

    public String getTakeMedicineIdentityValue() {
        return takeMedicineIdentityValue;
    }

    public void setTakeMedicineIdentityValue(String takeMedicineIdentityValue) {
        this.takeMedicineIdentityValue = takeMedicineIdentityValue;
    }

    @Override
    public String toString() {
        return "OrderThirdDO{" +
                "bspOrderNo='" + bspOrderNo + '\'' +
                ", orderDate=" + orderDate +
                ", payMethod=" + payMethod +
                ", expressType='" + expressType + '\'' +
                ", hospitalCode='" + hospitalCode + '\'' +
                ", productCode='" + productCode + '\'' +
                ", patientName='" + patientName + '\'' +
                ", patientPhone='" + patientPhone + '\'' +
                ", patientIdentityCardNo='" + patientIdentityCardNo + '\'' +
                ", srcName='" + srcName + '\'' +
                ", srcPhone='" + srcPhone + '\'' +
                ", srcProvince='" + srcProvince + '\'' +
                ", srcCity='" + srcCity + '\'' +
                ", srcDistrict='" + srcDistrict + '\'' +
                ", srcAddress='" + srcAddress + '\'' +
                ", srcCompany='" + srcCompany + '\'' +
                ", destName='" + destName + '\'' +
                ", destProvince='" + destProvince + '\'' +
                ", destCity='" + destCity + '\'' +
                ", destDistrict='" + destDistrict + '\'' +
                ", destAddress='" + destAddress + '\'' +
                ", destPhone='" + destPhone + '\'' +
                ", parcelWeighs='" + parcelWeighs + '\'' +
                ", packagesNo=" + packagesNo +
                ", depositumInfo='" + depositumInfo + '\'' +
                ", depositumNo='" + depositumNo + '\'' +
                ", remark='" + remark + '\'' +
                ", monthlyCard='" + monthlyCard + '\'' +
                ", callFlag='" + callFlag + '\'' +
                ", signFlag=" + signFlag +
                ", statementValue=" + statementValue +
                ", packIndividuationMoney=" + packIndividuationMoney +
                ", collectionMoney=" + collectionMoney +
                ", collectionNo='" + collectionNo + '\'' +
                ", needHandover=" + needHandover +
                ", prescriptionNos='" + prescriptionNos + '\'' +
                ", deliveryMethod=" + deliveryMethod +
                ", needReturnTrackingNumber='" + needReturnTrackingNumber + '\'' +
                ", needTemperatureRetrospect=" + needTemperatureRetrospect +
                ", needTemperatureMonitoring=" + needTemperatureMonitoring +
                ", esignPictureType=" + esignPictureType +
                ", takeMedicineIdentityName=" + takeMedicineIdentityName +
                ", takeMedicineIdentityValue=" + takeMedicineIdentityValue +
                '}';
    }
}
