package com.ruoyi.dec.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 药品信息对象 dec_drug_info
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_drug_info")
public class DecDrugInfo extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 药品类型
     */
    private String drugType;
    /**
     * 药品编码
     */
    private String drugCode;
    /**
     * 药品名称
     */
    private String drugName;
    /**
     * 药品规格
     */
    private String drugSpecifications;
    /**
     * 药品单位
     */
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
    private String status;
    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @TableLogic
    private String delFlag;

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


    /**
     * 单付最大量
     */
    private BigDecimal maxAmount;
}
