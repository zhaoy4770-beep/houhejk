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
 * 处方出库管理业务对象 dec_prescription_outbound
 *
 * @author ruoyi
 * @date 2024-10-29
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecPrescriptionOutboundBo extends BaseEntity {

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
     * 药品名称
     */
    private String warehouseType;

    /**
     * 分组条件
     */
    private String searchType;

    /**
     * 出库时间开始
     */
    private String beginTime;

    /**
     * 出库时间结束
     */
    private String endTime;

    /**
     * 是否作废
     * */
    private String prescriptionStatus;

    /**
     * 是否集采
     * */
    private String isJiCai;

    /**
     * 开方时间开始
     */
    private String beginPrescriptionTime;

    /**
     * 开方时间结束
     */
    private String endPrescriptionTime;

}
