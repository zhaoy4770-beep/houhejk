package com.ruoyi.dec.domain.vo;

import java.math.BigDecimal;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 药材视图视图对象 view_dec_drug_info
 *
 * @author ruoyi
 * @date 2025-07-11
 */
@Data
@ExcelIgnoreUnannotated
public class ViewDecDrugInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 药品字典id
     */
    private Long id;
    /**
     * 药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义
     */
    @ExcelProperty(value = "药品分类")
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
     * 产地
     */
    @ExcelProperty(value = "产地")
    private String drugOrigin;

    /**
     * 状态（0：启用，1禁用）
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=：启用，1禁用")
    private String status;

    /**
     * 拼音助记码
     */
    @ExcelProperty(value = "拼音助记码")
    private String pinyin;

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
     * 仓库级别1:一级库房;2:二级药房
     */
    @ExcelProperty(value = "仓库级别")
    private String warehouseType;

    /**
     * 生产厂商
     */
    @ExcelProperty(value = "生产厂商")
    private String drugProducer;


    /**
     * 创建者
     */

    private String createBy;

    /**
     * 创建时间
     */

    private Date createTime;

    /**
     * 更新者
     */

    private String updateBy;

    /**
     * 更新时间
     */

    private Date updateTime;

    /**
     * 二级库存
     * */
    private BigDecimal drugAmount;
}
