package com.ruoyi.dec.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集采库存业务对象 dec_purchase_inventory
 *
 * @author ruoyi
 * @date 2025-07-10
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecPurchaseInventoryBo extends BaseEntity {

    private Long id;

    /**
     * 药品编码
     */
    @NotBlank(message = "药品编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugCode;

    /**
     * 药品名称
     */
    @NotBlank(message = "药品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugName;

    /**
     * 医院编码
     */
    @NotBlank(message = "医院编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hospitalCode;

    /**
     * 医院名称
     */
    @NotBlank(message = "医院名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hospitalName;

    /**
     * 集采库存
     */
    @NotNull(message = "集采库存不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 维护人
     * */
    private BigDecimal amount;

    /**
     * 1=增加，2=扣减
     * */
    private String operationType;

    /**
     * 有效期开始日期
     */

    private String validStartDate;

    /**
     * 有效期截止日期
     */

    private String validEndDate;

    private String addType;
}
