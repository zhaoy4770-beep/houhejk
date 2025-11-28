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
 * 处方出库管理视图对象 dec_prescription_outbound
 *
 * @author ruoyi
 * @date 2024-10-29
 */
@Data
@ExcelIgnoreUnannotated
public class DecPrescriptionOutboundVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 处方号
     */
    @ExcelProperty(value = "处方号")
    private String prescriptionNo;

    /**
     * 医院名称
     */
    @ExcelProperty(value = "医院名称")
    private String hospitalName;

    /**
     * 医院编码
     */
    @ExcelProperty(value = "医院编码")
    private String hospitalCode;

    /**
     * 处方数量
     */
    @ExcelProperty(value = "处方数量")
    private String prescriptionSum;

    /**
     * 患者姓名
     */
    @ExcelProperty(value = "患者姓名")
    private String patientName;

    /**
     * 副数
     */
    @ExcelProperty(value = "副数")
    private Long pairs;

    /**
     * 助记码
     */
    @ExcelProperty(value = "助记码")
    private String pinyin;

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
     * 药品出库数量
     */
    @ExcelProperty(value = "药品出库数量")
    private BigDecimal drugAmount;

    /**
     * 总金额
     */
    @ExcelProperty(value = "总金额")
    private BigDecimal drugPrice;

    /**
     * 仓库等级
     */
    @ExcelProperty(value = "仓库等级")
    private String warehouseType;

    /**
     * 进货总价
     * */
    private BigDecimal totalSechengPrice;

    /**
     * 集采金额
     * */
    private BigDecimal drugMoney;

    /**
     * 药材成本总价
     * */
    private BigDecimal costPrice;

    /**
     * 操作人
     * */
    private String createBy;
}
