package com.ruoyi.dec.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 费用明细对象 dec_cost_info
 *
 * @author ruoyi
 * @date 2024-10-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_cost_info")
public class DecCostInfo extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 处方号
     */
    private String prescriptionNo;
    /**
     * 医院编码
     */
    private String hospitalCode;
    /**
     * 医院名称
     */
    private String hospitalName;
    /**
     * 患者身份证号
     */
    private String patientCardId;
    /**
     * 患者姓名
     */
    private String patientName;
    /**
     * 副数
     */
    private Long pairs;
    /**
     * 每日次数
     */
    private Long frequency;
    /**
     * 每次用量
     */
    private Long usequantity;
    /**
     * 区域
     */
    private String region;
    /**
     * 代煎总费
     */
    private BigDecimal decoctTotalCost;
    /**
     * 快递总费
     */
    private BigDecimal expTotalCost;

}
