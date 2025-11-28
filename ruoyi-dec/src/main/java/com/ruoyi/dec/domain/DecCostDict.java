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
 * 费用字典对象 dec_cost_dict
 *
 * @author ruoyi
 * @date 2024-10-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_cost_dict")
public class DecCostDict extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 区域
     */
    private String region;
    /**
     * 首重金额
     */
    private BigDecimal initWeightMoney;
    /**
     * 续重金额
     */
    private BigDecimal continueWeightMoney;
    /**
     * 其他金额
     */
    private BigDecimal otherMoney;
    /**
     * 代煎费用
     */
    private BigDecimal decoctMoney;

}
