package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.dec.data.domain.PdaInfoBo;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 处方详情业务对象 dec_prescription_detail
 *
 * @author ruoyi
 * @date 2024-10-30
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecPrescriptionDetailBo extends BaseEntity {

    /**
     *
     */
    private Long id;

    /**
     * 处方号
     */
    private String prescriptionNo;

    /**
     * 病历号
     */
    private String medicalRecordNo;

    /**
     * 开方时间
     */

    private Date prescriptionTime;

    /**
     * 处方类型	0:住院、1:门诊
     */
    private String prescriptionType;

    /**
     * 医院编码
     */
    private String hospitalCode;

    /**
     * 医院名称
     */
    private String hospitalName;

    /**
     * 患者姓名
     */
    private String patientName;

    /**
     * 患者年龄
     */
    private Long patientAge;

    /**
     * 患者就诊号
     */
    private String patientVisitNo;

    /**
     * 患者住院号
     */
    private String inpatientNo;

    /**
     * 患者手机号
     */
    private String patientPhone;

    /**
     * 患者身份证号
     */
    private String patientCardId;

    /**
     * 患者性别	0:男、1:女、2:未知
     */
    private String patientSex;

    /**
     * 医生编码
     */
    private String doctorCode;

    /**
     * 医生名称
     */
    private String doctorName;

    /**
     * 诊断编码
     */
    private String diagCode;

    /**
     * 诊断名称
     */
    private String diagName;

    /**
     * 科室编码
     */
    private String deptCode;

    /**
     * 科室名称
     */
    private String deptName;

    /**
     * 用法说明
     */
    private String usemethod;

    /**
     * 副数
     */
    private Integer pairs;

    /**
     * 每日次数
     */
    private String frequency;

    /**
     * 每次用量(ml)
     */
    private Long usequantity;

    /**
     * 每次用量单位（待删除）
     */
    private String useunit;

    /**
     * 加工类型	0:汤药、1:颗粒等
     */
    private String processType;

    /**
     * 煎药方案	0:普煎
     */
    private String decoctionPlan;

    /**
     * 服用方式	内服、外用
     */
    private String takeMode;

    /**
     * 浸泡加水(ml)
     */
    private Long soakWater;

    /**
     * 浸泡时间(min)
     */
    private Long soakTime;

    /**
     * 是否代煎	0:不代煎、1:代煎
     */
    private String isdaijian;

    /**
     * 配送方式	0:快递、1:自取、2:院内
     */
    private String deliveryMode;

    /**
     * 审核反馈
     */
    private String examineFeedback;

    /**
     * 物流地址id
     */
    private String addressId;
    /**
     * 物流地址Ids
     */
    private String addressIds;

    /**
     * 处方最新状态
     */
    private String currentStatusName;

    /**
     * 配送单编号
     */
    private String recordcode;

    /**
     * 处方实时状态
     */
    private String realtimeStatus;

    /**
     * 设备指令
     */
    private DeviceCommandsBo deviceCommandsBo;
    /**
     * 设备ID
     */
    private String device;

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
     * 其他金额
     */
    private BigDecimal otherMoney;

    /**
     * PDA数据
     */
    private PdaInfoBo pdaInfoBo;

    /**
     * 医生签名数据
     */
    private String visDocsign;

    /**
     * 开方时间开始
     */
    private String beginTime;

    /**
     * 开方时间结束
     */
    private String endTime;

    /**
     * 处理时间开始
     */
    private String beginUpdateTime;

    /**
     * 处理时间结束
     */
    private String endUpdateTime;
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
     * 代煎付数
     */
    private Long daijianPairs;

    /**
     * 处方实时状态列表
     */
    private String realtimeStatusList;

    /**
     * 今日第几单
     */
    private Long todayNum;

    /**
     * 处方查询状态  1-正常  2-作废
     * */
    private String prescriptionStatus;

    /**
     * 图片路径
     * */
    private String imagePath;

    /**
     * 退药状态  0正常退药 ， 1退药补库存
     * */
    private String backType;

    /**
     * 药材类型
     * */
    private String medicinalType;
}
