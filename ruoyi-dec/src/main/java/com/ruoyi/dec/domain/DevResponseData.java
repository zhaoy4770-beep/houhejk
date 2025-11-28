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
 * 邮政接口返回参数对象 dev_response_data
 *
 * @author ruoyi
 * @date 2025-03-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dev_response_data")
public class DevResponseData extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 序列号
     */
    private String serialNo;
    /**
     * 返回代码
     */
    private String retCode;
    /**
     * 返回消息
     */
    private String retMsg;
    /**
     * 返回体（JSON格式）
     */
    private String retBody;
    /**
     * 返回日期
     */
    private Date retDate;
    /**
     * 是否成功
     */
    private Integer success;
    /**
     * 运单号（从retBody解析）
     */
    private String waybillNo;
    /**
     * 内部订单号（从retBody解析）
     */
    private String innerOrderNo;
    /**
     * 快递地址id
     */
    private Long addressId;
    /**
     * 快递订单号
     */
    private String ordercode;
    /**
     * 发货状态
     */
    private String shippingstatus;

}
