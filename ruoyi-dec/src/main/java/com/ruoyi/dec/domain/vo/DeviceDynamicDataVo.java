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
 * 设备动态采集视图对象 device_dynamic_data
 *
 * @author ruoyi
 * @date 2025-03-17
 */
@Data
@ExcelIgnoreUnannotated
public class DeviceDynamicDataVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 记录ID，主键
     */
    @ExcelProperty(value = "记录ID，主键")
    private String id;

    /**
     * 设备ID，关联设备表中的设备
     */
    @ExcelProperty(value = "设备ID，关联设备表中的设备")
    private String device;

    /**
     * 当前状态，可选值：heating（加热中）/free（空闲中）
     */

    private String status;

    /**
     * 当前温度，单位为摄氏度
     */
    @ExcelProperty(value = "当前温度，单位为摄氏度")
    private Long temp;

    /**
     * 采集时间，格式为YYYY-MM-DD HH:MM:SS
     */
    @ExcelProperty(value = "采集时间，格式为YYYY-MM-DD HH:MM:SS")
    private Date makeTime;

    /**
     * 备注说明
     */
    @ExcelProperty(value = "备注说明")
    private String remark;


}
