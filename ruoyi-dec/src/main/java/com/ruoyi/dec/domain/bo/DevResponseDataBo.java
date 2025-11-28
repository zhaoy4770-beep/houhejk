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
 * 邮政接口返回参数业务对象 dev_response_data
 *
 * @author ruoyi
 * @date 2025-03-22
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DevResponseDataBo extends BaseEntity {

    /**
     * 
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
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
    @NotNull(message = "返回日期不能为空", groups = { AddGroup.class, EditGroup.class })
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
