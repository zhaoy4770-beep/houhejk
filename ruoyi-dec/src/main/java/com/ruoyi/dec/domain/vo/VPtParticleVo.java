package com.ruoyi.dec.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 颗粒处方视图对象 v_pt_26502
 *
 * @author ruoyi
 * @date 2025-07-01
 */
@Data
@ExcelIgnoreUnannotated
public class VPtParticleVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    private Long PrescriptionId;
    /**
     * 处方号
     */
    @ExcelProperty(value = "处方号")
    private String Code;

    /**
     * 患者姓名
     */
    @ExcelProperty(value = "患者姓名")
    private String Patient;

    /**
     * 患者年龄
     */
    @ExcelProperty(value = "患者年龄	")
    private BigDecimal AgeYear;

    /**
     *
     */
    @ExcelProperty(value = "")
    private String Sex;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date PrescribeTime;

    /**
     * 处方总金额
     */
    @ExcelProperty(value = "处方总金额")
    private BigDecimal TotalPrice;

    /**
     * 科室名称
     */
    @ExcelProperty(value = "科室名称")
    private String Department;

    /**
     * 医生名称
     */
    @ExcelProperty(value = "医生名称")
    private String PhysicianName;

    /**
     * 患者手机号
     */
    @ExcelProperty(value = "患者手机号")
    private String Phone;

    /**
     * 床号
     */
    @ExcelProperty(value = "床号")
    private String Bed;

    /**
     * 配送方式	0:快递、1:自取、2:院内
     */
    @ExcelProperty(value = "配送方式	0:快递、1:自取、2:院内")
    private String DeliveryWay;

    /**
     * 处方备注
     */
    @ExcelProperty(value = "处方备注")
    private String Description;

    /**
     * 副数
     */
    @ExcelProperty(value = "副数")
    private Long Days;

    /**
     * 用药频率
     */
    @ExcelProperty(value = "用药频率")
    private String Frequency;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long takeMode;

    /**
     *
     */
    @ExcelProperty(value = "")
    private String BaseOnHerbDose;


}
