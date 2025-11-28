package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 处方流程状态业务对象 dec_prescription_status
 *
 * @author ruoyi
 * @date 2024-10-15
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecPrescriptionStatusBo extends BaseEntity {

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
     * 医院名称
     */
    @NotBlank(message = "医院编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hospitalCode;

    /**
     * 医院名称
     */
    @NotBlank(message = "医院名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hospitalName;

    /**
     * 当前状态编码
     */
    @NotBlank(message = "当前状态编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currentStatusCode;

    /**
     * 当前状态名称
     */
    @NotBlank(message = "当前状态名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currentStatusName;

    /**
     * 处方详情id
     */
    private Long prescriptionDetailId;

    private String orderType;

    /**
     * 统计时间开始
     */
    private String beginTime;

    /**
     * 统计时间结束
     */
    private String endTime;

    /**
     * 图片路径
     * */
    private String imagePath;
}
