package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

/**
 * 取消订单参数
 *
 * @author zhangqian
 * @date 2022/5/6
 */

@Data
public class TcCancelOrderDTO{

    /**
     * string(64)	0	是	订单ID
     */
    private String orderId;

    /**
     * int(11)	1	否	查询订单ID类型	1、顺丰订单号 2、商家订单号
     */
    private Integer orderType;

    /**
     * 客户订单号
     */
    private String merchantOrderNo;
    /**
     * 店铺ID   是
     */
    private String shopId;
    /**
     * 店铺ID类型	1：顺丰店铺ID(默认) ；2：接入方店铺ID 	否
     */
    private Integer shopType;

    /**
     * int(11)	空	否	取消原因代码	不填时默认cancel_code=313,cancel_reason=商家发起取消
     */
    private Integer cancelCode;

    /**
     * string(128)	空	否	其他取消原因
     */
    private String cancelReason;

    /**
     * int(11)	0	是	取消时间；秒级时间戳
     */
    private Integer pushTime;


}
