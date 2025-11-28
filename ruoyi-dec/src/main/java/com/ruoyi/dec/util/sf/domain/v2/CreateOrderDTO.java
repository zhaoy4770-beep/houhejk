package com.ruoyi.dec.util.sf.domain.v2;

import lombok.Data;

/**
 * 创建订单
 *
 * @author zhangqian
 * @date 2023/5/15
 */
@Data
public class CreateOrderDTO {

    // 客户订单号
    private String merchantOrderNo;

    // 快递类型
    private String expressType;

    // 支付方式 1 寄付 2到付 3寄付转第三方
    private Integer payMethod;

    // 月结卡号
    private String monthlyCard;

    // 是否下call 0:不下call 1:下call
    private String callFlag;

    // 预约小哥上门时间
    private String sendStartTime;

    // 预留运单号
    private String mailNo;

    // 声明价值
    private Long statementValue;

    // 保价类型
    private String insureType;

    // 包裹数，一个包裹对应一个运单号；若包裹数大于1，则返回一个母运单号和N-1个子运单号
    private Integer packagesNo;

    // 产品Code,病案寄递:MEDICAL_CHART,中药寄递:CHINESE_HERBAL,其他:OTHER
    private String productCode;

    // 是否需要交接,0-不需要，1-需要
    private Integer needHandover;

    // 备注
    private String remark;

    // 附加数据
    private String attach;

    // 患者信息
    private PatientInfoDTO patientInfo;

    // 收寄人信息
    private ContactInfoDTO contactInfo;

    // 托寄物信息
    private CargoDetailDTO cargoDetail;

    // 微派相关参数
    private WeiPaiParamsDTO weiPaiParams;

    // 服务参数
    private ServiceDTO service;

    @Data
    public static class PatientInfoDTO {
        // 患者姓名
        private String patientName;

        // 患者电话
        private String patientPhone;

        // 患者身份证号
        private String patientIdentityCardNo;

        // 客户处方单号,如有多个处方单号则用逗号拼接
        private String prescriptionNos;

        // 取药凭证名称
        private String takeMedicineIdentityName;

        // 取药凭证内容
        private String takeMedicineIdentityValue;
    }

    @Data
    public static class ContactInfoDTO {
        // 寄件人姓名
        private String srcName;
        // 寄件人电话
        private String srcPhone;
        private String srcProvince;
        private String srcCity;
        private String srcDistrict;
        private String srcAddress;

        // 寄件公司名称
        private String srcCompany;
        // 收件人姓名
        private String destName;
        private String destPhone;
        private String destProvince;
        private String destCity;
        private String destDistrict;
        private String destAddress;
    }

    @Data
    public static class CargoDetailDTO {
        // 包裹重量
        private String parcelWeighs;

        // 寄托物内容
        private String depositumInfo;

        // 寄托物数量
        private String depositumNo;
    }

    @Data
    public static class WeiPaiParamsDTO {
        // 下微派任务：1 下单任务; 否则不下单
        private Integer orderTaskFlag;
        // 微派产品编码
        private String orderTaskCode;
        // 微派核销码：某些产品编码需要
        private String verifyCode;
    }

    @Data
    public static class ServiceDTO {
        // 是否需要密钥认证
        private Boolean signFlag;
        // "电子签收照片类型，为空时表示不需要该增值服务服务" +
        private Integer esignPictureType;
        // 是否返回签回单（签单返还）的运单号，支持以下值： 1：要求  其它为不要求
        private String needReturnTrackingNumber;
        // 代收卡号
        private String collectionNo;
        // 代收金额
        private Long collectionMoney;
        // 个性化包装金额
        private Long packIndividuationMoney;
    }

}
