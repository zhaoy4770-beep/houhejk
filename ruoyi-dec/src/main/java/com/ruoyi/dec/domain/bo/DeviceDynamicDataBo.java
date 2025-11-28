package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 设备动态采集业务对象 device_dynamic_data
 *
 * @author ruoyi
 * @date 2025-03-17
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DeviceDynamicDataBo extends BaseEntity {

    /**
     * 记录ID，主键
     */
    @NotBlank(message = "记录ID，主键不能为空", groups = { EditGroup.class })
    private String id;

    /**
     * 设备ID，关联设备表中的设备
     */
    @NotBlank(message = "设备ID，关联设备表中的设备不能为空", groups = { AddGroup.class, EditGroup.class })
    private String device;

    /**
     * 当前状态，可选值：heating（加热中）/free（空闲中）
     */
    private String status;

    /**
     * 当前温度，单位为摄氏度
     */
    @NotNull(message = "当前温度，单位为摄氏度不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long temp;

    /**
     * 采集时间，格式为YYYY-MM-DD HH:MM:SS
     */
    @NotNull(message = "采集时间，格式为YYYY-MM-DD HH:MM:SS不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date makeTime;

    /**
     * 备注说明
     */
    @NotBlank(message = "备注说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;


}
