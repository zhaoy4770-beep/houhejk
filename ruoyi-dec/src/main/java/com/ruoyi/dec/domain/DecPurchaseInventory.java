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
 * 集采库存对象 dec_purchase_inventory
 *
 * @author ruoyi
 * @date 2025-07-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_purchase_inventory")
public class DecPurchaseInventory extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 药品编码
     */
    private String drugCode;
    /**
     * 药品名称
     */
    private String drugName;
    /**
     * 医院编码
     */
    private String hospitalCode;
    /**
     * 医院名称
     */
    private String hospitalName;
    /**
     * 集采库存
     */
    private BigDecimal drugAmount;

    /**
     * 状态 0 启用  1禁用
     * */
    private String status;

    /**
     * 维护人
     * */
    private String addPeople;

    /**
     * 有效期开始日期
     */
    private Date validStartDate;

    /**
     * 有效期截止日期
     */
    private Date validEndDate;

    private Long version;
}
