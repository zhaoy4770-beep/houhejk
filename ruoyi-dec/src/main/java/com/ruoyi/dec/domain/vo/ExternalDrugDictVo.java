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
 * 外部系统药品字典视图对象 external_drug_dict
 *
 * @author ruoyi
 * @date 2025-03-06
 */
@Data
@ExcelIgnoreUnannotated
public class ExternalDrugDictVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 医院ID
     */
    @ExcelProperty(value = "医院ID")
    private Long hospitalId;

    /**
     * 编码类别编号
     */
    @ExcelProperty(value = "编码类别编号")
    private String classifyCode;

    /**
     * 药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义
     */
    @ExcelProperty(value = "药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义")
    private Integer drugType;

    /**
     * 药品名称
     */
    @ExcelProperty(value = "药品名称")
    private String drugName;

    /**
     * 拼音
     */
    @ExcelProperty(value = "拼音")
    private String py;

    /**
     * 药品编码
     */
    @ExcelProperty(value = "药品编码")
    private String drugCode;

    /**
     * 医保国码
     */
    @ExcelProperty(value = "医保国码")
    private String nationalCode;

    /**
     * 药品规格
     */
    @ExcelProperty(value = "药品规格")
    private String spec;

    /**
     * 最小包装量
     */
    @ExcelProperty(value = "最小包装量")
    private Integer minPackQuantity;

    /**
     * 最小包装单位
     */
    @ExcelProperty(value = "最小包装单位")
    private String minPackUnit;

    /**
     * 生产厂商
     */
    @ExcelProperty(value = "生产厂商")
    private String manufacturer;

    /**
     * 用法用量
     */
    @ExcelProperty(value = "用法用量")
    private String drugUsage;

    /**
     * 默认剂量
     */
    @ExcelProperty(value = "默认剂量")
    private String dosage;

    /**
     * 最小剂量
     */
    @ExcelProperty(value = "最小剂量")
    private String minDosage;

    /**
     * 最大剂量
     */
    @ExcelProperty(value = "最大剂量")
    private String maxDosage;

    /**
     * 剂量单位
     */
    @ExcelProperty(value = "剂量单位")
    private String unit;

    /**
     * 零售价，单位（元）
     */
    @ExcelProperty(value = "零售价，单位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "元=")
    private BigDecimal price;

    /**
     * 进货价，单位（元）
     */
    @ExcelProperty(value = "进货价，单位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "元=")
    private BigDecimal cost;

    /**
     * 库存量
     */
    @ExcelProperty(value = "库存量")
    private Integer stock;

    /**
     * 库存量预警值
     */
    @ExcelProperty(value = "库存量预警值")
    private Integer stockWarnValue;

    /**
     * 上架状态： 1 上架、 0 下架
     */
    @ExcelProperty(value = "上架状态： 1 上架、 0 下架")
    private Integer status;

    /**
     * 医保信息（是否可以进医保的说明）
     */
    @ExcelProperty(value = "医保信息", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "是=否可以进医保的说明")
    private String insuranceInfo;


}
