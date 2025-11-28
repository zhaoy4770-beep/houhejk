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
 * 药品信息业务对象 dec_drug_info
 *
 * @author ruoyi
 * @date 2024-10-11
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecDrugInfoBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 药品类型
     */
    @NotBlank(message = "药品类型不能为空", groups = { AddGroup.class, EditGroup.class })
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
    private String drugSupplier;

    /**
     * 生产厂商
     */
    private String drugProducer;

    /**
     * 产地
     */
    private String drugOrigin;

    /**
     * 货位号
     */
    private String drugPlace;

    /**
     * 状态（0正常 1停用）
     */
    @NotBlank(message = "状态（0正常 1停用）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;


    /**
     * 拼音助记码
     */
    private String pinyin;

    /**
     * 低补货单位数量
     */
    private Long minReplenish;

    /**
     * 吸水系数
     */
    private BigDecimal absorptionCoefficient;

    /**
     * 限价
     */
    private BigDecimal limitedPrice;

    private String drugTypes;

    /**
     * 单付最大量
     */
    private BigDecimal maxAmount;
}
