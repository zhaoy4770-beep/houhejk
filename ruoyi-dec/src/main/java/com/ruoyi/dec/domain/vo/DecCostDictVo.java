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
 * 费用字典视图对象 dec_cost_dict
 *
 * @author ruoyi
 * @date 2024-10-21
 */
@Data
@ExcelIgnoreUnannotated
public class DecCostDictVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 区域
     */
    @ExcelProperty(value = "区域")
    private String region;

    /**
     * 首重金额
     */
    @ExcelProperty(value = "首重金额")
    private BigDecimal initWeightMoney;

    /**
     * 续重金额
     */
    @ExcelProperty(value = "续重金额")
    private BigDecimal continueWeightMoney;

    /**
     * 其他金额
     */
    @ExcelProperty(value = "其他金额")
    private BigDecimal otherMoney;

    /**
     * 代煎费用
     */
    @ExcelProperty(value = "代煎费用")
    private BigDecimal decoctMoney;


}
