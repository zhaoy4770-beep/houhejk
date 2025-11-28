package com.ruoyi.dec.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 设备指令对象 device_commands
 *
 * @author ruoyi
 * @date 2025-03-17
 */
@Data

@TableName("device_commands")
public class DeviceCommands  {

    private static final long serialVersionUID=1L;


    /**
     * 记录ID，主键
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 设备ID
     */
    private String device;
    /**
     * 设备名称
     */
    private String name;
    /**
     * 设备IP地址
     */
    private String ip;
    /**
     * 待发送指令，可选值：startHeat（开始加热）/startPack（开始包装）
     */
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
