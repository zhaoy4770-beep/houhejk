package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 处方列业务对象 dec_prescription
 *
 * @author ruoyi
 * @date 2024-10-08
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecPrescriptionBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 处方号
     */
    @NotBlank(message = "处方号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String prescriptionNo;

    /**
     * 医院
     */
    @NotBlank(message = "医院不能为空", groups = { AddGroup.class, EditGroup.class })
    private String receiveHospital;

    /**
     * 数据来源
     */
    private String receiveSource;

    /**
     * 状态	未处理、已处理、异常
     */
    private String receiveStatus;

    /**
     * 原始数据集1
     */
    @NotBlank(message = "原始数据集1	不能为空", groups = { AddGroup.class, EditGroup.class })
    private String receiveData1;

    /**
     * 原始数据集2
     */
    @NotBlank(message = "原始数据集2不能为空", groups = { AddGroup.class, EditGroup.class })
    private String receiveData2;

    /**
     * 原始数据集3
     */
    @NotBlank(message = "原始数据集3不能为空", groups = { AddGroup.class, EditGroup.class })
    private String receiveData3;


}
