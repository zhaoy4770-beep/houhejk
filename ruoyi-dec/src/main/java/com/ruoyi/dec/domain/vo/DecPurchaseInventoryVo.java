package com.ruoyi.dec.domain.vo;

import java.math.BigDecimal;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 集采库存视图对象 dec_purchase_inventory
 *
 * @author ruoyi
 * @date 2025-07-10
 */
@Data
@ExcelIgnoreUnannotated
public class DecPurchaseInventoryVo implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 集采库存
     */
    @ExcelProperty(value = "集采库存")
    private BigDecimal drugAmount;


    /**
     * 状态 0 启用  1禁用
     * */
    private String status;

    /**
     * 维护人
     * */
    @ExcelProperty(value = "维护人")
    private String addPeople;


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

    @JsonFormat(pattern = "yyyy-MM-dd")
    @ExcelProperty(value = "有效期开始")
    private Date validStartDate;

    /**
     * 有效期截止日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @ExcelProperty(value = "有效期截止")
    private Date validEndDate;
}
