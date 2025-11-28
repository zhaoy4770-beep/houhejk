package com.ruoyi.dec.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.experimental.Accessors;

/**
 * 处方流程状态对象 dec_prescription_status
 *
 * @author ruoyi
 * @date 2024-10-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_prescription_status")
@Accessors(chain = true)
public class DecPrescriptionStatus extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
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
     * 医院名称
     */
    private String hospitalCode;
    /**
     * 当前状态编码
     */
    private String currentStatusCode;
    /**
     * 当前状态名称
     */
    private String currentStatusName;
    /**
     * 处方详情id
     */
    private Long prescriptionDetailId;

    /**
     * 图片路径
     * */
    private String imagePath;

}
