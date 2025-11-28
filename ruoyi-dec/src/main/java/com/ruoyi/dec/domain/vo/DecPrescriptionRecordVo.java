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
 * 处方记录视图对象 dec_prescription_record
 *
 * @author ruoyi
 * @date 2025-06-11
 */
@Data
@ExcelIgnoreUnannotated
public class DecPrescriptionRecordVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long id;

    /**
     * 处方号
     */
    @ExcelProperty(value = "处方号")
    private String prescriptionNo;

    /**
     * 创建时间
     */
    private Date createTime;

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
     * 历史是否代煎（如"1"表示是，其他表示否）
     */
    @ExcelProperty(value = "历史是否代煎", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "如表示是，其他表示否")
    private String historyIsdaijian;

    /**
     * 新是否代煎（如"1"表示是，其他表示否）
     */
    @ExcelProperty(value = "新是否代煎", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "如表示是，其他表示否")
    private String newIsdaijian;

    /**
     * 历史代煎费
     */
    @ExcelProperty(value = "历史代煎费")
    private BigDecimal historyDecoctMoney;

    /**
     * 新代煎费
     */
    @ExcelProperty(value = "新代煎费")
    private BigDecimal newDecoctMoney;

    /**
     * 历史总价
     */
    @ExcelProperty(value = "历史总价")
    private BigDecimal historyTotalAmount;

    /**
     * 新总价
     */
    @ExcelProperty(value = "新总价")
    private BigDecimal newTotalAmount;

    /**
     * 原因或备注
     */
    @ExcelProperty(value = "原因或备注")
    private String remark;


}
