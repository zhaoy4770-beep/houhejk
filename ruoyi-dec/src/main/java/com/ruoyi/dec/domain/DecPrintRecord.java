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
 * 打印记录对象 dec_print_record
 *
 * @author ruoyi
 * @date 2024-10-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_print_record")
public class DecPrintRecord extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 唯一id
     */
    @TableId(value = "id")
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
