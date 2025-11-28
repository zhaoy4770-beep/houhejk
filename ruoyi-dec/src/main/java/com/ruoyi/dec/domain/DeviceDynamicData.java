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
 * 设备动态采集对象 device_dynamic_data
 *
 * @author ruoyi
 * @date 2025-03-17
 */
@Data
@TableName("device_dynamic_data")
public class DeviceDynamicData  {

    private static final long serialVersionUID=1L;

    /**
     * 记录ID，主键
     */
    @TableId(value = "id")
    private String id;
    /**
     * 设备ID，关联设备表中的设备
     */
    private String device;
    /**
     * 当前状态，可选值：heating（加热中）/free（空闲中）
     */
    private String status;
    /**
     * 当前温度，单位为摄氏度
     */
    private Long temp;
    /**
     * 采集时间，格式为YYYY-MM-DD HH:MM:SS
     */
    private Date makeTime;
    /**
     * 备注说明
     */
    private String remark;

    // 无参构造方法
    public DeviceDynamicData() {
    }

    // 构造方法
    public DeviceDynamicData(String id,String device,Long temp, String status,Date makeTime,String remark) {
        this.id = id;
        this.device = device;
        this.temp = temp;
        this.status = status;
        this.makeTime = makeTime;
        this.remark = remark;
    }


}
