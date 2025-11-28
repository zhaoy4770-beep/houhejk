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
 * 设备指令业务对象 device_commands
 *
 * @author ruoyi
 * @date 2025-03-17
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DeviceCommandsBo extends BaseEntity {

    /**
     * 主键，自增
     */

    private Long id;

    /**
     * 设备ID
     */
    @NotBlank(message = "设备ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String device;

    /**
     * 设备名称
     */
    @NotBlank(message = "设备名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 设备IP地址
     */
    @NotBlank(message = "设备IP地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ip;

    /**
     * 待发送指令，可选值：startHeat（开始加热）/startPack（开始包装）
     */
    @NotBlank(message = "待发送指令，可选值：startHeat（开始加热）/startPack（开始包装）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String command;

    /**
     * 一段温度，单位为摄氏度
     */
    private Long p1Temp;

    /**
     * 一段时间，单位为分钟，允许为空
     */
    private Long p1Time;

    /**
     * 二段温度，单位为摄氏度
     */
    private Long p2Temp;

    /**
     * 二段时间，单位为分钟，允许为空
     */
    private Long p2Time;

    /**
     * 三段温度，单位为摄氏度
     */
    private Long p3Temp;

    /**
     * 三段时间，单位为分钟
     */
    private Long p3Time;

    /**
     * 包装袋数，单位为个
     */
    private Long packPacket;

    /**
     * 包装容量，单位为毫升或克（根据设备定义）
     */
    private Long packVolume;

    /**
     * 指令创建时间，格式为YYYY-MM-DD HH:MM:SS
     */
    private Date makeTime;

    /**
     * 备注说明
     */
    private String remark;

    /**
     * 处方id
     */
    private Long prescriptionId;

    /**
     * 处方号
     */
    private String prescriptionNo;


}
