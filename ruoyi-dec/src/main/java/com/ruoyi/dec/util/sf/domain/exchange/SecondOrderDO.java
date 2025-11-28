package com.ruoyi.dec.util.sf.domain.exchange;

import lombok.Data;

import java.util.List;

/**
 * @author justin.wu
 * @date 2021/5/2 0:10
 * @desc
 */
@Data
public class SecondOrderDO{
    /** 订单关键属性：必填 **/
    // "顺丰产品类型：1 特快；2标快")
    private String expressType;
    // "付款方式：1:寄方付 2:收方付")
    private Integer payMethod;
    // "产品Code")
    private String productCode;
    // "月结卡号")
    // max = 32,message = "monthlyCard 的最长为32")
    private String monthlyCard;
    // "包裹数，一个包裹对应一个运单号；若包裹数大于1，则返回一个母运单号和N-1个子运单号")
    private Integer packagesNo;

    /** 患者信息：非必填 **/
    // "患者姓名")
    // max = 50,message = "patientName最长为50")
    private String patientName;
    // max = 100,message = "patientPhone最长为100")
    // "患者电话")
    private String patientPhone;
    // max = 64,message = "patientIdentityCardNo最长为64")
    // "患者身份证号")
    private String patientIdentityCardNo;

    /** 换货：收货地址 **/
    // "收件人姓名")
    // message = "destName不能为空")
    // max = 50,message = "destName最长为50")
    private String destName;
    // "收件人省份")
    // max = 16,message = "destProvince最长为16")
    // message = "destProvince不能为空")
    private String destProvince;
    // "收件人城市")
    // message = "destCity不能为空")
    // max = 16,message = "destCity最长为16")
    private String destCity;
    // "收件人镇区")
    // message = "destDistrict不能为空")
    // max = 16,message = "destDistrict最长为16")
    private String destDistrict;
    // "收件人详细地址")
    // message = "destAddress不能为空")
    // max = 512,message = "destAddress最长为512")
    private String destAddress;
    // "收件人电话")
    // message = "destPhone不能为空")
    // max = 100,message = "destPhone最长为100")
    private String destPhone;

    /** 附加属性：非必传 **/
    // "是否下call 0:不下call 1:下call")
    // max = 4,message = "callFlag的最长为4")
    private String callFlag;
    // "下单时间")
    private String sendStartTime;
    // "寄件公司")
    // max = 128,message = "srcCompany最长为128")
    private String srcCompany;
    // "备注")
    // max = 128,message = "remark 的最长为128")
    private String remark;

    /** 微派产品：非必填 **/
    // "下微派任务：1 下单任务; 否则不下单")
    private Integer orderTaskFlag;
    // "微派产品编码")
    private String orderTaskCode;
    // "微派核销码：某些产品编码需要")
    private String verifyCode;

    /** 使用预留运单号下单 **/
    private String mailNo;

    /** 货物列表 **/
    private List<CargoDO> cargoList;
    /** 增值服务 **/
    private List<AddedServiceDO> addedServices;

    /**
     * 设置包裹的默认数量
     * @return
     */
    public Integer getPackagesNo() {
        if (packagesNo == null || packagesNo < 1){
            return 1;
        }
        return packagesNo;
    }
}
