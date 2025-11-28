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
 * 药品信息视图对象 dec_drug_info
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@Data
@ExcelIgnoreUnannotated
public class DecDrugInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 药品类型
     */
    @ExcelProperty(value = "药品类型")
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
     * 货位号
     */
    @ExcelProperty(value = "货位号")
    private String drugPlace;

    /**
     * 状态（0正常 1停用）
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
    private String status;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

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

    private BigDecimal drugPurchasePrice;

    /**
     * 单付最大量
     */
    private BigDecimal maxAmount;
}
