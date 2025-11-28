package com.ruoyi.dec.domain.bo;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 处方记录业务对象 dec_prescription_record
 *
 * @author ruoyi
 * @date 2025-06-11
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecPrescriptionRecordBo extends BaseEntity {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 创建时间
     */
    private Date createTime;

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
