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
 * 短信通知对象 sms_notifications
 *
 * @author ruoyi
 * @date 2024-10-09
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sms_notifications")
public class SmsNotifications extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 用户姓名
     */
    private String userName;
    /**
     * 订单编号
     */
    private String orderNumber;
    /**
     * 接收通知的电话号码
     */
    private String phoneNumber;
    /**
     * 短信消息内容
     */
    private String message;
    /**
     * 发送时间，默认为当前时间
     */
    private Date sentAt;
    /**
     * 发送类型
     */
    private String messageType;

}
