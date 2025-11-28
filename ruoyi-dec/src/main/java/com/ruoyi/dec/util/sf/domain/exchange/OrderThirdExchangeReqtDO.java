package com.ruoyi.dec.util.sf.domain.exchange;

import lombok.Data;

import java.util.List;

/**
 * @author justin.wu
 * @date 2021/4/30 16:49
 * @desc 支持退换货的直连下单
 */
@Data
public class OrderThirdExchangeReqtDO {
    // "版本号")
    private String version;
    // "时间戳")
    private Long timestamp;
    // "订单信息")
    private List<OrderThirdExchangeDO> orders;

}
