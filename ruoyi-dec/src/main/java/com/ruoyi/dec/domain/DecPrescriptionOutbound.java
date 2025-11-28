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
 * 处方出库管理对象 dec_prescription_outbound
 *
 * @author ruoyi
 * @date 2024-10-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_prescription_outbound")
public class DecPrescriptionOutbound extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    private Long id;
    /**
     * 处方号
     */
    private String prescriptionNo;
    /**
     * 医院名称
     */
    private String hospitalName;
    /**
     * 医院编码
     */
    private String hospitalCode;
    /**
     * 患者姓名
     */
    private String patientName;
    /**
     * 副数
     */
    private Long pairs;
    /**
     * 助记码
     */
    private String pinyin;
    /**
     * 药品编码
     */
    private String drugCode;
    /**
     * 药品名称
     */
    private String drugName;
    /**
     * 药品规格
     */
    private String drugSpecifications;
    /**
     * 药品单位
     */
    private String drugUnit;
    /**
     * 零售单价
     */
    private BigDecimal drugSellingPrice;
    /**
     * 成本单价
     */
    private BigDecimal drugSechengPrice;
    /**
     * 药品出库数量
     */
    private BigDecimal drugAmount;

    /**
     * 药品名称
     */
    private String warehouseType;

    /**
     * 总价
     */
    private BigDecimal drugPrice;

    /**
     * 处方数量
     */
    private String prescriptionSum;



}
