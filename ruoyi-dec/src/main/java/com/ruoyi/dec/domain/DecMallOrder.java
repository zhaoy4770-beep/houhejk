package com.ruoyi.dec.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 配送订单对象 dec_mall_order
 *
 * @author ruoyi
 * @date 2024-10-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_mall_order")
public class DecMallOrder extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 订单id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 处方号
     */
    private String prescriptionNo;
    /**
     * 病历号
     */
    private String medicalRecordNo;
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
     * 患者性别	
     */
    private String patientSex;
    /**
     * 医生名称
     */
    private String doctorName;
    /**
     * 科室名称
     */
    private String deptName;
    /**
     * 副数
     */
    private Long pairs;
    /**
     * 加工类型	汤药、制丸等
     */
    private String processType;
    /**
     * 订单编号
     */
    private String orderSn;
    /**
     * 订单总金额
     */
    private BigDecimal totalAmount;
    /**
     * 应付金额（实际支付金额）
     */
    private BigDecimal payAmount;
    /**
     * 运费金额
     */
    private BigDecimal freightAmount;
    /**
     * 支付方式：0->未支付；1->支付宝；2->微信App支付；3->微信小程序支付,4->医院支付
     */
    private Long payType;
    /**
     * 订单来源
     */
    private Long sourceType;
    /**
     * 订单状态：0->待付款；1->待发货；2->已发货；3->已完成；4->已关闭/取消；5->无效订单
     */
    private Long status;
    /**
     * 订单类型：0->正常订单
     */
    private Long orderType;
    /**
     * 物流公司(配送方式)
     */
    private String deliveryCompany;
    /**
     * 物流单号
     */
    private String deliverySn;
    /**
     * 自动确认时间（天）
     */
    private Long autoConfirmDay;
    /**
     * 发票类型：0->不开发票；1->电子发票；2->纸质发票
     */
    private Long billType;
    /**
     * 发票抬头
     */
    private String billHeader;
    /**
     * 发票内容
     */
    private String billContent;
    /**
     * 收票人电话
     */
    private String billReceiverPhone;
    /**
     * 收票人邮箱
     */
    private String billReceiverEmail;
    /**
     * 收货人姓名
     */
    private String receiverName;
    /**
     * 收货人电话
     */
    private String receiverPhone;
    /**
     * 收货人邮编
     */
    private String receiverPostCode;
    /**
     * 省份/直辖市
     */
    private String receiverProvince;
    /**
     * 城市
     */
    private String receiverCity;
    /**
     * 区
     */
    private String receiverRegion;
    /**
     * 详细地址
     */
    private String receiverDetailAddress;
    /**
     * 订单备注
     */
    private String note;
    /**
     * 确认收货状态：0->未确认；1->已确认
     */
    private Long confirmStatus;
    /**
     * 删除状态：0->未删除；1->已删除
     */
    private Long deleteStatus;
    /**
     * 是否需要真实发货 1 需要 0不需要
     */
    private Integer realDelivery;
    /**
     * 发货时间
     */
    private Date deliveryTime;
    /**
     * 确认收货时间
     */
    private Date receiveTime;
    /**
     * 评价时间 
     */
    private Date commentTime;
    /**
     * 支付者openid
     */
    private String openid;
    /**
     * 预留1
     */
    private String yuliu1;
    /**
     * 预留2
     */
    private String yuliu2;
    /**
     * 预留3
     */
    private String yuliu3;

}
