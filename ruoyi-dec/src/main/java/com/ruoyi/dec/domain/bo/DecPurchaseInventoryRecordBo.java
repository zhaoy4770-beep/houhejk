package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集采记录业务对象 dec_purchase_inventory_record
 *
 * @author ruoyi
 * @date 2025-08-25
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecPurchaseInventoryRecordBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 集采库存id
     */
    @NotNull(message = "集采库存id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long inventoryId;

    /**
     * 库存记录
     */
    @NotNull(message = "库存记录不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal drugAmount;

    /**
     * 1：入库  2：出库
     */
    @NotBlank(message = "1：入库  2：出库不能为空", groups = { AddGroup.class, EditGroup.class })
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
