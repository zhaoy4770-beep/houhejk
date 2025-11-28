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
 * VIEW对象 v_pt_26502
 *
 * @author ruoyi
 * @date 2025-07-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("v_pt_26502")
public class VPtParticle extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    private Long PrescriptionId;
    /**
     * 处方号
     */
    private String Code;
    /**
     * 患者姓名
     */
    private String Patient;
    /**
     * 患者年龄
     */
    private BigDecimal AgeYear;
    /**
     *
     */
    private String Sex;
    /**
     * 创建时间
     */
    private Date PrescribeTime;
    /**
     * 处方总金额
     */
    private BigDecimal TotalPrice;
    /**
     * 科室名称
     */
    private String Department;
    /**
     * 医生名称
     */
    private String PhysicianName;
    /**
     * 患者手机号
     */
    private String Phone;
    /**
     * 床号
     */
    private String Bed;
    /**
     * 配送方式	0:快递、1:自取、2:院内
     */
    private String DeliveryWay;
    /**
     * 处方备注
     */
    private String Description;
    /**
     * 副数
     */
    private Long Days;
    /**
     * 用药频率
     */
    private String Frequency;
    /**
     *
     */
    private Long takeMode;
    /**
     *
     */
    private String BaseOnHerbDose;

}
