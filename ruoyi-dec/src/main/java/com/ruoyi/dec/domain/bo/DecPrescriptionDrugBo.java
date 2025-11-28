package com.ruoyi.dec.domain.bo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 处方药品信息业务对象 dec_prescription_drug
 *
 * @author ruoyi
 * @date 2024-10-15
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecPrescriptionDrugBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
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
     * 药品规格
     */
    @NotBlank(message = "药品规格不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugSpecifications;

    /**
     * 药品单位
     */
    @NotBlank(message = "药品单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugUnit;

    /**
     * 数量
     */
    @NotNull(message = "数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal drugAmount;

    /**
     * 成本单价
     */
    private BigDecimal drugSechengPrice;

    /**
     * 零售单价
     */
    private BigDecimal drugSellingPrice;

    /**
     * 金额
     */
    @NotNull(message = "金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal drugMoney;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 医生签名标志
     */
    private String visDocsignFlag;

    /**
     * 处方id
     */
    private Long prescriptionDetailId;


}
