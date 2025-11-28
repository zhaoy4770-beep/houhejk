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
 * 药材视图对象 view_dec_drug_info
 *
 * @author ruoyi
 * @date 2025-07-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("view_dec_drug_info")
public class ViewDecDrugInfo extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 药品字典id
     */
    private Long id;
    /**
     * 药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义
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
     * 产地
     */
    private String drugOrigin;
    /**
     * 状态（0：启用，1禁用）
     */
    private String status;
    /**
     * 拼音助记码
     */
    private String pinyin;
    /**
     * 零售单价
     */
    private BigDecimal drugSellingPrice;
    /**
     * 成本单价
     */
    private BigDecimal drugSechengPrice;
    /**
     * 1:一级库房;2:二级药房
     */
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
