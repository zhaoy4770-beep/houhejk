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
 * 颗粒药材视图对象 v_detail_26502
 *
 * @author ruoyi
 * @date 2025-07-01
 */
@Data
@ExcelIgnoreUnannotated
public class VDetailParticleVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 药品编码
     */
    @ExcelProperty(value = "药品编码")
    private String HisCode;

    /**
     * 药品名称
     */
    @ExcelProperty(value = "药品名称")
    private String Name;

    /**
     * 药品数量(一副药)
     */
    @ExcelProperty(value = "药品数量(一副药)")
    private BigDecimal HerbDose;

    /**
     * 药品单位
     */
    @ExcelProperty(value = "药品单位")
    private String Unit;

    /**
     * 零售单价(一副药)
     */
    @ExcelProperty(value = "零售单价(一副药)")
    private BigDecimal UnitPrice;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private BigDecimal Total;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long IndexNo;


}
