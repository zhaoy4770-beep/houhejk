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
 * 处方药品信息对象 dec_prescription_drug
 *
 * @author ruoyi
 * @date 2024-10-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_prescription_drug")
public class DecPrescriptionDrug extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 药品编码
     */
    private String drugCode;
    /**
     * 助记码
     */
    private String pinyin;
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
     * 数量
     */
    private BigDecimal drugAmount;
    /**
     * 成本单价
     */
    private BigDecimal drugSechengPrice;
    /**
     * 零售单价
     */
    private BigDecimal drugSellingPrice;
    /**
     * 金额
     */
    private BigDecimal drugMoney;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 医生签名标志
     */
    private String visDocsignFlag;
    /**
     * 处方id
     */
    private Long prescriptionDetailId;
    /**
     * 仓库药品id
     */
    private Long inventoryId;

}
