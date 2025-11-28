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
 * 处方药品信息视图对象 dec_prescription_drug
 *
 * @author ruoyi
 * @date 2024-10-15
 */
@Data
@ExcelIgnoreUnannotated
public class DecPrescriptionDrugVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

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
     * 数量
     */
    @ExcelProperty(value = "药品数量")
    private BigDecimal drugAmount;

    /**
     * 成本单价
     */
    @ExcelProperty(value = "成本单价")
    private BigDecimal drugSechengPrice;

    /**
     * 零售单价
     */
    @ExcelProperty(value = "零售单价")
    private BigDecimal drugSellingPrice;

    /**
     * 金额
     */
    @ExcelProperty(value = "药品金额")
    private BigDecimal drugMoney;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remarks;

    /**
     * 医生签名数据标志
     */
    @ExcelProperty(value = "医生签名标志")
    private String visDocsignFlag;

    /**
     * 处方id
     */
    @ExcelProperty(value = "处方id")
    private Long prescriptionDetailId;

}
