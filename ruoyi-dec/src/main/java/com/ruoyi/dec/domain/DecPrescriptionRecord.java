package com.ruoyi.dec.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.experimental.Accessors;

/**
 * 处方记录对象 dec_prescription_record
 *
 * @author ruoyi
 * @date 2025-06-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "dec_prescription_record",autoResultMap = true)
@Accessors(chain = true)
public class DecPrescriptionRecord extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 主键ID
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 处方号
     */
    private String prescriptionNo;

    /**
     * 医院编码
     */
    private String hospitalCode;

    /**
     * 医院名称
     */
    private String hospitalName;
    /**
     * 历史是否代煎（如"1"表示是，其他表示否）
     */
    private String historyIsdaijian;
    /**
     * 新是否代煎（如"1"表示是，其他表示否）
     */
    private String newIsdaijian;
    /**
     * 历史代煎费
     */
    private BigDecimal historyDecoctMoney;
    /**
     * 新代煎费
     */
    private BigDecimal newDecoctMoney;
    /**
     * 历史总价
     */
    private BigDecimal historyTotalAmount;
    /**
     * 新总价
     */
    private BigDecimal newTotalAmount;
    /**
     * 原因或备注
     */
    private String remark;

}
