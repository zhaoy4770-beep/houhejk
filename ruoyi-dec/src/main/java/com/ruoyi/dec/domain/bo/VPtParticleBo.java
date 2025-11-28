package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * VIEW业务对象 v_pt_26502
 *
 * @author ruoyi
 * @date 2025-07-01
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class VPtParticleBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class })
    private Long PrescriptionId;

    /**
     * 处方号
     */
    @NotBlank(message = "处方号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Code;

    /**
     * 患者姓名
     */
    @NotBlank(message = "患者姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Patient;

    /**
     * 患者年龄
     */
    @NotNull(message = "患者年龄	不能为空", groups = { AddGroup.class })
    private BigDecimal AgeYear;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class })
    private String Sex;

    /**
     * 创建时间
     */
    @NotNull(message = "创建时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date PrescribeTime;

    /**
     * 处方总金额
     */
    @NotNull(message = "处方总金额不能为空", groups = { AddGroup.class })
    private BigDecimal TotalPrice;

    /**
     * 科室名称
     */
    @NotBlank(message = "科室名称不能为空", groups = { AddGroup.class })
    private String Department;

    /**
     * 医生名称
     */
    @NotBlank(message = "医生名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PhysicianName;

    /**
     * 患者手机号
     */
    @NotBlank(message = "患者手机号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Phone;

    /**
     * 床号
     */
    @NotBlank(message = "床号不能为空", groups = { AddGroup.class })
    private String Bed;

    /**
     * 配送方式	0:快递、1:自取、2:院内
     */
    @NotBlank(message = "配送方式	0:快递、1:自取、2:院内不能为空", groups = { AddGroup.class })
    private String DeliveryWay;

    /**
     * 处方备注
     */
    @NotBlank(message = "处方备注不能为空", groups = { AddGroup.class })
    private String Description;

    /**
     * 副数
     */
    @NotNull(message = "副数不能为空", groups = { AddGroup.class })
    private Long Days;

    /**
     * 用药频率
     */
    @NotBlank(message = "用药频率不能为空", groups = { AddGroup.class })
    private String Frequency;

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class })
    private Long takeMode;

    /**
     *
     */
    @NotBlank(message = "不能为空", groups = { AddGroup.class })
    private String BaseOnHerbDose;

    /**
     * 出库时间开始
     */
    private String beginTime;

    /**
     * 出库时间结束
     */
    private String endTime;


}
