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
 * 颗粒药材业务对象 v_detail_26502
 *
 * @author ruoyi
 * @date 2025-07-01
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class VDetailParticleBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class })
    private Long PrescriptionId;

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class })
    private Long DetailId;

    /**
     * 药品编码
     */
    @NotBlank(message = "药品编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String HisCode;

    /**
     * 药品名称
     */
    @NotBlank(message = "药品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Name;

    /**
     * 药品数量(一副药)
     */
    @NotNull(message = "药品数量(一副药)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal HerbDose;

    /**
     * 药品单位
     */
    @NotBlank(message = "药品单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Unit;

    /**
     * 零售单价(一副药)
     */
    @NotNull(message = "零售单价(一副药)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal UnitPrice;

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Total;

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long IndexNo;


}
