package com.ruoyi.dec.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 设备指令视图对象 device_commands
 *
 * @author ruoyi
 * @date 2025-03-17
 */
@Data
@ExcelIgnoreUnannotated
public class DeviceCommandsVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键，自增
     */
    @ExcelProperty(value = "主键，自增")
    private Long id;

    /**
     * 设备ID
     */
    @ExcelProperty(value = "设备ID")
    private String device;

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    private String name;

    /**
     * 设备IP地址
     */
    @ExcelProperty(value = "设备IP地址")
    private String ip;

    /**
     * 待发送指令，可选值：startHeat（开始加热）/startPack（开始包装）
     */
    @ExcelProperty(value = "待发送指令，可选值：startHeat", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "开=始加热")
    private String command;

    /**
     * 一段温度，单位为摄氏度
     */
    @ExcelProperty(value = "一段温度，单位为摄氏度")
    private Long p1Temp;

    /**
     * 一段时间，单位为分钟，允许为空
     */
    @ExcelProperty(value = "一段时间，单位为分钟，允许为空")
    private Long p1Time;

    /**
     * 二段温度，单位为摄氏度
     */
    @ExcelProperty(value = "二段温度，单位为摄氏度")
    private Long p2Temp;

    /**
     * 二段时间，单位为分钟，允许为空
     */
    @ExcelProperty(value = "二段时间，单位为分钟，允许为空")
    private Long p2Time;

    /**
     * 三段温度，单位为摄氏度
     */
    @ExcelProperty(value = "三段温度，单位为摄氏度")
    private Long p3Temp;

    /**
     * 三段时间，单位为分钟
     */
    @ExcelProperty(value = "三段时间，单位为分钟")
    private Long p3Time;

    /**
     * 包装袋数，单位为个
     */
    @ExcelProperty(value = "包装袋数，单位为个")
    private Long packPacket;

    /**
     * 包装容量，单位为毫升或克（根据设备定义）
     */
    @ExcelProperty(value = "包装容量，单位为毫升或克", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "根=据设备定义")
    private Long packVolume;

    /**
     * 指令创建时间，格式为YYYY-MM-DD HH:MM:SS
     */
    @ExcelProperty(value = "指令创建时间，格式为YYYY-MM-DD HH:MM:SS")
    private Date makeTime;

    /**
     * 备注说明
     */
    @ExcelProperty(value = "备注说明")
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
