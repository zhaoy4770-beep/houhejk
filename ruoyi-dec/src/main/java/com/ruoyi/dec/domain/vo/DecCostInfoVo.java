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
 * 费用明细视图对象 dec_cost_info
 *
 * @author ruoyi
 * @date 2024-10-21
 */
@Data
@ExcelIgnoreUnannotated
public class DecCostInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 处方号
     */
    @ExcelProperty(value = "处方号")
    private String prescriptionNo;

    /**
     * 医院编码
     */
    @ExcelProperty(value = "医院编码")
    private String hospitalCode;

    /**
     * 医院名称
     */
    @ExcelProperty(value = "医院名称")
    private String hospitalName;

    /**
     * 患者身份证号
     */
    @ExcelProperty(value = "患者身份证号")
    private String patientCardId;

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
     * 每日次数
     */
    @ExcelProperty(value = "每日次数")
    private Long frequency;

    /**
     * 每次用量
     */
    @ExcelProperty(value = "每次用量")
    private Long usequantity;

    /**
     * 区域
     */
    @ExcelProperty(value = "区域")
    private String region;

    /**
     * 代煎总费
     */
    @ExcelProperty(value = "代煎总费")
    private BigDecimal decoctTotalCost;

    /**
     * 快递总费
     */
    @ExcelProperty(value = "快递总费")
    private BigDecimal expTotalCost;


}
