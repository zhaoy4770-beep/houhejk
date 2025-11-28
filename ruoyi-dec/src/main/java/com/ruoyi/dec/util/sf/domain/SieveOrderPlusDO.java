package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

/**
 * @author justin.wu
 * @date 2021/8/10 16:20
 * @desc 筛单接口-高峰管控
 */
@Data
public class SieveOrderPlusDO {
    private String version;
    private Long timestamp;

    private Integer customerType;
    private String customerCode;


    private String expressType;

    private String srcAddress;
    private String srcProvince;
    private String srcCity;
    private String srcArea;

    private String destAddress;
    private String destProvince;
    private String destCity;
    private String destArea;

    private String consignedTm;

}
