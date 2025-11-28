package com.ruoyi.dec.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 颗粒药材对象 v_detail_26502
 *
 * @author ruoyi
 * @date 2025-07-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("v_detail_26502")
public class VDetailParticle extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 
     */
    private Long PrescriptionId;
    /**
     * 
     */
    private Long DetailId;
    /**
     * 药品编码
     */
    private String HisCode;
    /**
     * 药品名称
     */
    private String Name;
    /**
     * 药品数量(一副药)
     */
    private BigDecimal HerbDose;
    /**
     * 药品单位
     */
    private String Unit;
    /**
     * 零售单价(一副药)
     */
    private BigDecimal UnitPrice;
    /**
     * 
     */
    private BigDecimal Total;
    /**
     * 
     */
    private Long IndexNo;

}
