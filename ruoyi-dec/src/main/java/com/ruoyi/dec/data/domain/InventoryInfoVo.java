package com.ruoyi.dec.data.domain;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 仓库药品信息表
 */

@Data
public class InventoryInfoVo {

    private Long id;

    /**
     * 药品类型
     */
    private String drugType;
    /**
     * 助记码
     */
    private String pinyin;
    /**
     * 药品编码(医保国码)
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
     * 零售单价
     */
    private BigDecimal drugSellingPrice;
    /**
     * 成本价
     */
    private BigDecimal drugSechengPrice;
    /**
     * 库存
     */
    private BigDecimal drugAmount;
}
