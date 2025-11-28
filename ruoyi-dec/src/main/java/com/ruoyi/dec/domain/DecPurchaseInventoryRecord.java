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
 * 集采记录对象 dec_purchase_inventory_record
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_purchase_inventory_record")
public class DecPurchaseInventoryRecord extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 集采库存id
     */
    private Long inventoryId;
    /**
     * 库存记录
     */
    private BigDecimal drugAmount;
    /**
     * 1：入库  2：出库
     */
    private String type;

    /**
     * 药材名称
     * */
    private String drugName;


    /**
     * 药材编码
     * */
    private String drugCode;
}
