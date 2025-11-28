package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 打印记录业务对象 dec_print_record
 *
 * @author ruoyi
 * @date 2024-10-30
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecPrintRecordBo extends BaseEntity {

    /**
     * 唯一id
     */
    private Long id;

    /**
     * 打印编号
     */
    private String code;

    /**
     * 处方号
     */
    private String prescriptionNo;

    /**
     * 打印人员名称
     */
    private String printUser;

    /**
     * 打印人员唯一id
     */
    private Long printUserId;

    /**
     * 配送单
     */
    private String peisongd;

    /**
     * 上传状态
     */
    private String status;

    /**
     * 上传人
     */
    private String shangchuanBy;

    /**
     * 上传时间
     */
    private Date shangchuanTime;


}
