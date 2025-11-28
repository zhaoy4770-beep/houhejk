package com.ruoyi.dec.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.handlers.FastjsonTypeHandler;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 处方列对象 dec_prescription
 *
 * @author ruoyi
 * @date 2024-10-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "dec_prescription",autoResultMap = true)
public class DecPrescription extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 处方号
     */
    private String prescriptionNo;
    /**
     * 医院
     */
    private String receiveHospital;
    /**
     * 数据来源
     */
    private String receiveSource;
    /**
     * 状态	未接收、已处接收、数据异常
     */
    private String receiveStatus;
    /**
     * 原始数据集1-处方基本信息
     */
    @TableField(value = "receive_data1", typeHandler = FastjsonTypeHandler.class)
    private Map<String,Object> receiveData1;
    /**
     * 原始数据集2-处方药品信息
     */
    @TableField(value = "receive_data2", typeHandler = FastjsonTypeHandler.class)
    private List<Map<String,Object>> receiveData2;
    /**
     * 原始数据集3
     */
    @TableField(value = "receive_data3", typeHandler = FastjsonTypeHandler.class)
    private Map<String,Object> receiveData3;

}
