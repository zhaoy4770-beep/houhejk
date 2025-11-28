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
 * 短信通知业务对象 sms_notifications
 *
 * @author ruoyi
 * @date 2024-10-09
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class SmsNotificationsBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 用户姓名
     */
    @NotBlank(message = "用户姓名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String userName;

    /**
     * 订单编号
     */
    @NotBlank(message = "订单编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderNumber;

    /**
     * 接收通知的电话号码
     */
    @NotBlank(message = "接收通知的电话号码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phoneNumber;

    /**
     * 短信消息内容
     */
    @NotBlank(message = "短信消息内容不能为空", groups = { AddGroup.class, EditGroup.class })
    private String message;

    /**
     * 发送时间，默认为当前时间
     */
    @NotNull(message = "发送时间，默认为当前时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sentAt;

    /**
     * 发送类型
     */
    @NotBlank(message = "发送类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String messageType;


}
