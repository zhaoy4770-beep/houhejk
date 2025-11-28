package com.ruoyi.dec.domain.vo;

import java.math.BigDecimal;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;

import java.io.Serializable;

/**
 * 库存信息视图对象 dec_inventory
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@Data
@ExcelIgnoreUnannotated
public class DecInventoryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 仓库名称
     */
    @ExcelProperty(value = "仓库名称")
    private String warehouseName;

    /**
     * 货位号
     */
    @ExcelProperty(value = "货位号")
    private String drugPlace;

    /**
     * 批号
     */
    @ExcelProperty(value = "批号")
    private String batchNumber;


    /**
     * 药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义
     */
    private String drugType;

    /**
     * 药品编码
     */
    @ExcelProperty(value = "药品编码")
    private String drugCode;

    /**
     * 药品名称
     */
    @ExcelProperty(value = "药品名称")
    private String drugName;

    /**
     * 药品总数量
     */
    @ExcelProperty(value = "药品总数量")
    private BigDecimal drugAmount;

    /**
     * 二级库存
     */
    @ExcelProperty(value = "二级库存")
    private BigDecimal drugAmountTwo;

    /**
     * 药品规格
     */
    @ExcelProperty(value = "药品规格")
    private String drugSpecifications;

    /**
     * 药品单位
     */
    @ExcelProperty(value = "药品单位")
    private String drugUnit;

    /**
     * 供货商
     */
    @ExcelProperty(value = "供货商")
    private String drugSupplier;

    /**
     * 生产厂商
     */
    @ExcelProperty(value = "生产厂商")
    private String drugProducer;

    /**
     * 产地
     */
    @ExcelProperty(value = "产地")
    private String drugOrigin;

    /**
     * 库存上限
     */
    @ExcelProperty(value = "库存上限")
    private BigDecimal inventoryMaximum;

    /**
     * 库存下限
     */
    @ExcelProperty(value = "库存下限")
    private BigDecimal inventoryMinimal;

    /**
     * 零售单价
     */
    @ExcelProperty(value = "零售单价")
    private BigDecimal drugSellingPrice;

    /**
     * 成本单价
     */
    @ExcelProperty(value = "成本单价")
    private BigDecimal drugSechengPrice;

    /**
     * 助记码
     */
    @ExcelProperty(value = "助记码")
    private String pinyin;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    private String status;

    /**
     * 药品id
     */
    @ExcelProperty(value = "药品id")
    private Long drugInfoId;


    /**
     * 仓库类型
     */
    @ExcelProperty(value = "仓库类型")
    private String warehouseType;

    /**
     * 低补货单位数量
     */
    private Long minReplenish;

    /**
     * 限价
     */
    private BigDecimal limitedPrice;

    /**
     * 一级库存
     * */
    private BigDecimal primaryInventory;

    private BigDecimal replenishNum;
}
