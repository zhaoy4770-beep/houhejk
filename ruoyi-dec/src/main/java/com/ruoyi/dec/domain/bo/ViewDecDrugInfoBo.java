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
 * 药材视图业务对象 view_dec_drug_info
 *
 * @author ruoyi
 * @date 2025-07-11
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class ViewDecDrugInfoBo extends BaseEntity {

    /**
     * 药品字典id
     */
    @NotNull(message = "药品字典id不能为空", groups = { AddGroup.class })
    private Long id;

    /**
     * 药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义
     */
    @NotBlank(message = "药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugType;

    /**
     * 药品编码
     */
    @NotBlank(message = "药品编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugCode;

    /**
     * 药品名称
     */
    @NotBlank(message = "药品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugName;

    /**
     * 药品规格
     */
    @NotBlank(message = "药品规格不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugSpecifications;

    /**
     * 药品单位
     */
    @NotBlank(message = "药品单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugUnit;

    /**
     * 供货商
     */
    @NotBlank(message = "供货商不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugSupplier;

    /**
     * 产地
     */
    @NotBlank(message = "产地不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugOrigin;

    /**
     * 状态（0：启用，1禁用）
     */
    @NotBlank(message = "状态（0：启用，1禁用）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    /**
     * 拼音助记码
     */
    @NotBlank(message = "拼音助记码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pinyin;

    /**
     * 零售单价
     */
    @NotNull(message = "零售单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal drugSellingPrice;

    /**
     * 成本单价
     */
    @NotNull(message = "成本单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal drugSechengPrice;

    /**
     * 1:一级库房;2:二级药房
     */
    @NotBlank(message = "1:一级库房;2:二级药房不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehouseType;

    /**
     * 生产厂商
     * */
    private String drugProducer;

    /**
     * 二级库存
     * */
    private BigDecimal drugAmount;
}
