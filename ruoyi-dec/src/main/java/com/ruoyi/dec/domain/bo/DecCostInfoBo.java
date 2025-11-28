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
 * 费用明细业务对象 dec_cost_info
 *
 * @author ruoyi
 * @date 2024-10-21
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecCostInfoBo extends BaseEntity {


    /**
     *
     */
    @NotNull(message = "不能为空")
    private Long id;

    /**
     * 处方号
     */
    @NotBlank(message = "处方号不能为空")
    private String prescriptionNo;

    /**
     * 医院编码
     */
    @NotBlank(message = "医院编码不能为空")
    private String hospitalCode;

    /**
     * 医院名称
     */
    @NotBlank(message = "医院名称不能为空")
    private String hospitalName;

    /**
     * 患者身份证号
     */
    @NotBlank(message = "患者身份证号不能为空")
    private String patientCardId;

    /**
     * 患者姓名
     */
    @NotBlank(message = "患者姓名不能为空")
    private String patientName;

    /**
     * 区域
     */
    @NotBlank(message = "区域不能为空")
    private String region;


}
