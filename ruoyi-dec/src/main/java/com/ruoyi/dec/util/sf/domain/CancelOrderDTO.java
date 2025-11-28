package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

/**
 * API取消订单参数
 *
 * @author zhangqian
 * @date 2022/5/15
 */
@Data
public class CancelOrderDTO {

    private String merchantOrderNo;

    private String hospitalCode;

    private String cancelCode;

    private String cancelReason;

    private Integer step;

}
