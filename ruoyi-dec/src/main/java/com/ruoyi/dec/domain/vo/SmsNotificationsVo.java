package com.ruoyi.dec.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 短信通知视图对象 sms_notifications
 *
 * @author ruoyi
 * @date 2024-10-09
 */
@Data
@ExcelIgnoreUnannotated
public class SmsNotificationsVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 用户姓名
     */
    @ExcelProperty(value = "用户姓名")
    private String userName;

    /**
     * 订单编号
     */
    @ExcelProperty(value = "订单编号")
    private String orderNumber;

    /**
     * 接收通知的电话号码
     */
    @ExcelProperty(value = "接收通知的电话号码")
    private String phoneNumber;

    /**
     * 短信消息内容
     */
    @ExcelProperty(value = "短信消息内容")
    private String message;

    /**
     * 发送时间，默认为当前时间
     */
    @ExcelProperty(value = "发送时间，默认为当前时间")
    private Date sentAt;

    /**
     * 发送类型
     */
    @ExcelProperty(value = "发送类型")
    private String messageType;


}
