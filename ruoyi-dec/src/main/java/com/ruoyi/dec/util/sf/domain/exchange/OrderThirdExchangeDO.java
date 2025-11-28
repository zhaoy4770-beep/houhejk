package com.ruoyi.dec.util.sf.domain.exchange;

import lombok.Data;

/**
 * @author justin.wu
 * @date 2021/4/30 10:27
 * @desc 支持退换货的直连下单
 */
@Data
public class OrderThirdExchangeDO {
    // "客户订单号[客户自定义业务订单号]")
    private String bspOrderNo;
    /**
     * 第一程
     **/
    private FirstOrderDO firstOrder;
    /**
     * 第二程
     **/
    private SecondOrderDO secondOrder;

    private String orderId;

}
