package com.ruoyi.dec.domain;

import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户评价，包含物流、药房和疗效的评价信息对象 evaluations
 *
 * @author ruoyi
 * @date 2025-06-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("evaluations")
public class Evaluations extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 物流评分
     */
    private Long logisticsRating;
    /**
     * 物流评价
     */
    private String logisticsComment;
    /**
     * 药房评分
     */
    private Long pharmacyRating;
    /**
     * 药房评价
     */
    private String pharmacyComment;
    /**
     * 疗效评分
     */
    private Long efficacyRating;
    /**
     * 疗效评价
     */
    private String efficacyComment;
    /**
     * 电话号码
     */
    private String phonenumber;
    /**
     * 快递地址id
     */
    private Long addressId;

    /**
     * 收货人名称
     */
    private String name;

    /**
     * 处方号
     */
    private String prescriptionNo;

}
