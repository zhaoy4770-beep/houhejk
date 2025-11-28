package com.ruoyi.dec.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;

import java.io.Serializable;

/**
 * 用户评价，包含物流、药房和疗效的评价信息视图对象 evaluations
 *
 * @author ruoyi
 * @date 2025-06-23
 */
@Data
@ExcelIgnoreUnannotated
public class EvaluationsVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 物流评分
     */
    @ExcelProperty(value = "物流评分")
    private Long logisticsRating;

    /**
     * 物流评价
     */
    @ExcelProperty(value = "物流评价")
    private String logisticsComment;

    /**
     * 药房评分
     */
    @ExcelProperty(value = "药房评分")
    private Long pharmacyRating;

    /**
     * 药房评价
     */
    @ExcelProperty(value = "药房评价")
    private String pharmacyComment;

    /**
     * 疗效评分
     */
    @ExcelProperty(value = "疗效评分")
    private Long efficacyRating;

    /**
     * 疗效评价
     */
    @ExcelProperty(value = "疗效评价")
    private String efficacyComment;

    /**
     * 用户的电话号码
     */

    private String phonenumber;

    /**
     * 快递地址id
     */
    @ExcelProperty(value = "快递地址id")
    private Long addressId;

    /**
     * 收货人名称
     */
    @ExcelProperty(value = "收货人")
    private String name;

    /**
     * 处方号
     */
    @ExcelProperty(value = "处方号")
    private String prescriptionNo;
}
