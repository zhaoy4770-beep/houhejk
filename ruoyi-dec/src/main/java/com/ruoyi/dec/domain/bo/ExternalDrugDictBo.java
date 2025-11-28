package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 外部系统药品字典业务对象 external_drug_dict
 *
 * @author ruoyi
 * @date 2025-03-06
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class ExternalDrugDictBo extends BaseEntity {

    /**
     *
     */
    private Long id;

    /**
     * 医院ID
     */
    @NotNull(message = "医院ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hospitalId;

    /**
     * 编码类别编号
     */
    @NotBlank(message = "编码类别编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String classifyCode;

    /**
     * 药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义
     */
    @NotNull(message = "药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer drugType;

    /**
     * 药品名称
     */
    @NotBlank(message = "药品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugName;

    /**
     * 拼音
     */
    @NotBlank(message = "拼音不能为空", groups = { AddGroup.class, EditGroup.class })
    private String py;

    /**
     * 药品编码
     */
    @NotBlank(message = "药品编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugCode;

    /**
     * 医保国码
     */
    @NotBlank(message = "医保国码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String nationalCode;

    /**
     * 药品规格
     */
    @NotBlank(message = "药品规格不能为空", groups = { AddGroup.class, EditGroup.class })
    private String spec;

    /**
     * 最小包装量
     */
    @NotNull(message = "最小包装量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer minPackQuantity;

    /**
     * 最小包装单位
     */
    @NotBlank(message = "最小包装单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String minPackUnit;

    /**
     * 生产厂商
     */
    @NotBlank(message = "生产厂商不能为空", groups = { AddGroup.class, EditGroup.class })
    private String manufacturer;

    /**
     * 用法用量
     */
    @NotBlank(message = "用法用量不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugUsage;

    /**
     * 默认剂量
     */
    @NotBlank(message = "默认剂量不能为空", groups = { AddGroup.class, EditGroup.class })
    private String dosage;

    /**
     * 最小剂量
     */
    @NotBlank(message = "最小剂量不能为空", groups = { AddGroup.class, EditGroup.class })
    private String minDosage;

    /**
     * 最大剂量
     */
    @NotBlank(message = "最大剂量不能为空", groups = { AddGroup.class, EditGroup.class })
    private String maxDosage;

    /**
     * 剂量单位
     */
    @NotBlank(message = "剂量单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String unit;

    /**
     * 零售价，单位（元）
     */
    @NotNull(message = "零售价，单位（元）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal price;

    /**
     * 进货价，单位（元）
     */
    @NotNull(message = "进货价，单位（元）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal cost;

    /**
     * 库存量
     */
    @NotNull(message = "库存量不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer stock;

    /**
     * 库存量预警值
     */
    @NotNull(message = "库存量预警值不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer stockWarnValue;

    /**
     * 上架状态： 1 上架、 0 下架
     */
    @NotNull(message = "上架状态： 1 上架、 0 下架不能为空", groups = { AddGroup.class, EditGroup.class })
    private Integer status;

    /**
     * 医保信息（是否可以进医保的说明）
     */
    @NotBlank(message = "医保信息（是否可以进医保的说明）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String insuranceInfo;


}
