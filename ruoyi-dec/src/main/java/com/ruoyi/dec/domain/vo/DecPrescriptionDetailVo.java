package com.ruoyi.dec.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import com.ruoyi.dec.domain.DeviceDynamicData;
import com.ruoyi.dec.domain.bo.DeviceCommandsBo;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 处方详情视图对象 dec_prescription_detail
 *
 * @author ruoyi
 * @date 2024-10-30
 */
@Data
@ExcelIgnoreUnannotated
public class DecPrescriptionDetailVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 处方号
     */
    @ExcelProperty(value = "处方号")
    private String prescriptionNo;

    /**
     * 病历号
     */
    @ExcelProperty(value = "病历号")
    private String medicalRecordNo;

    /**
     * 开方时间
     */
    @ExcelProperty(value = "开方时间")
    private Date prescriptionTime;

    /**
     * 处方类型	0:住院、1:门诊
     */
    @ExcelProperty(value = "处方类型	0:住院、1:门诊")
    private String prescriptionType;

    /**
     * 医院编码
     */
    @ExcelProperty(value = "医院编码")
    private String hospitalCode;

    /**
     * 医院名称
     */
    @ExcelProperty(value = "医院名称")
    private String hospitalName;

    /**
     * 患者姓名
     */
    @ExcelProperty(value = "患者姓名")
    private String patientName;

    /**
     * 患者年龄
     */
    @ExcelProperty(value = "患者年龄")
    private Long patientAge;

    /**
     * 患者就诊号
     */
    @ExcelProperty(value = "患者就诊号")
    private String patientVisitNo;

    /**
     * 患者住院号
     */
    @ExcelProperty(value = "患者住院号")
    private String inpatientNo;

    /**
     * 患者手机号
     */
    @ExcelProperty(value = "患者手机号")
    private String patientPhone;

    /**
     * 患者身份证号
     */
    @ExcelProperty(value = "患者身份证号")
    private String patientCardId;

    /**
     * 患者性别	0:男、1:女、2:未知
     */
    @ExcelProperty(value = "患者性别	0:男、1:女、2:未知")
    private String patientSex;

    /**
     * 医生编码
     */
    @ExcelProperty(value = "医生编码")
    private String doctorCode;

    /**
     * 医生名称
     */
    @ExcelProperty(value = "医生名称")
    private String doctorName;

    /**
     * 诊断编码
     */
    @ExcelProperty(value = "诊断编码")
    private String diagCode;

    /**
     * 诊断名称
     */
    @ExcelProperty(value = "诊断名称")
    private String diagName;

    /**
     * 科室编码
     */
    @ExcelProperty(value = "科室编码")
    private String deptCode;

    /**
     * 科室名称
     */
    @ExcelProperty(value = "科室名称")
    private String deptName;

    /**
     * 用法说明
     */
    @ExcelProperty(value = "用法说明")
    private String usemethod;

    /**
     * 副数
     */
    @ExcelProperty(value = "副数")
    private Long pairs;

    /**
     * 每日次数
     */
    @ExcelProperty(value = "每日次数")
    private String frequency;

    /**
     * 每次用量(ml)
     */
    @ExcelProperty(value = "每次用量(ml)")
    private Long usequantity;

    /**
     * 加工类型	0:汤药、1:颗粒等
     */
    @ExcelProperty(value = "加工类型	0:汤药、1:颗粒等")
    private String processType;

    /**
     * 煎药方案	0:普煎
     */
    @ExcelProperty(value = "煎药方案	0:普煎")
    private String decoctionPlan;

    /**
     * 服用方式	内服、外用
     */
    @ExcelProperty(value = "服用方式	内服、外用")
    private String takeMode;

    /**
     * 浸泡加水(ml)
     */
    @ExcelProperty(value = "浸泡加水(ml)	")
    private Long soakWater;

    /**
     * 浸泡时间(min)
     */
    @ExcelProperty(value = "浸泡时间(min)")
    private Long soakTime;

    /**
     * 是否代煎	0:不代煎、1:代煎
     */
    @ExcelProperty(value = "是否代煎	0:不代煎、1:代煎")
    private String isdaijian;

    /**
     * 配送方式	0:快递、1:自取、2:院内
     */
    @ExcelProperty(value = "配送方式	0:快递、1:自取、2:院内")
    private String deliveryMode;

    /**
     * 审核反馈
     */
    @ExcelProperty(value = "审核反馈")
    private String examineFeedback;

    /**
     * 物流地址id
     */
    @ExcelProperty(value = "物流地址id")
    private String addressId;

    /**
     * 更新者
     */
    @ExcelProperty(value = "更新者")
    private String updateBy;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updateTime;

    /**
     * 处方状态
     */
    @ExcelProperty(value = "处方状态")
    private String currentStatusName;

    /**
     * 配送单编号
     */
    @ExcelProperty(value = "配送单编号")
    private String recordcode;

    /**
     * 处方实时状态
     */
    @ExcelProperty(value = "处方实时状态")
    private String realtimeStatus;

    /**
     * 设备ID
     */
    @ExcelProperty(value = "设备ID")
    private String device;

    /**
     * 设备温度采集
     */
    private DeviceDynamicData deviceDynamicData;

    /**
     * 代煎费用
     */
    private BigDecimal decoctMoney;
    /**
     * 代煎费用
     */
    private BigDecimal adjustMoney;
    /**
     * 西医诊断编码
     */
    private String wesDiagCode;
    /**
     * 西医诊断名称
     */
    private String wesDiagName;
    /**
     * 处方备注
     */
    private String prescriptionRemark;
    /**
     * 订单总金额
     */
    private BigDecimal totalAmount;

    /**
     * 医生签名数据
     */
    private String visDocsign;

    /**
     * 病区
     */
    private String wardName;

    /**
     * 床号
     */
    private String bedNo;

    /**
     * 是否发送	0:否、1:是
     */
    private String isSending;

    /**
     * 收费单据号
     */
    private String invoiceNumber;

    /**
     * 抓药单打印次数
     * */
    private String captured;
    /**
     * 处方笺打印次数
     * */
    private String prescription;
    /**
     * 服药单打印次数
     * */
    private String medication;
    /**
     * 内服药单打印次数
     * */
    private String internal;

    /**
     * 代煎付数
     */
    private Long daijianPairs;

    /**
     * 今日第几单
     */
    private Long todayNum;
}
