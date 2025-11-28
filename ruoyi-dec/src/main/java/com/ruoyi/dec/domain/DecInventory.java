package com.ruoyi.dec.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 库存信息对象 dec_inventory
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_inventory")
public class DecInventory extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 仓库名称
     */
    private String warehouseName;
    /**
     * 货位号
     */
    private String drugPlace;
    /**
     * 批号
     */
    private String batchNumber;
    /**
     * 药品编码
     */
    private String drugCode;
    /**
     * 药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义
     */
    private String drugType;
    /**
     * 药品名称
     */
    private String drugName;
    /**
     * 药品总数量
     */
    private BigDecimal drugAmount;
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
     * 库存上限
     */
    private BigDecimal inventoryMaximum;
    /**
     * 库存下限
     */
    private BigDecimal inventoryMinimal;
    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @TableLogic
    private String delFlag;
    /**
     * 药品字典id
     */
    private Long drugInfoId;

    /**
     * 零售单价
     */
    private BigDecimal drugSellingPrice;

    /**
     * 成本单价
     */
    private BigDecimal drugSechengPrice;

    /**
     * 助记码
     */
    private String pinyin;

    /**
     * 状态
     */
    private String status;


    /**
     * 仓库类型
     */
    private String warehouseType;

    private Long version;

}
