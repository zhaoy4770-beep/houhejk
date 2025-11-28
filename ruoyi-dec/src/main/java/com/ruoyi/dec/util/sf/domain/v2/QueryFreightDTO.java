package com.ruoyi.dec.util.sf.domain.v2;

import lombok.Data;

/**
 * 时效运费查询参数
 *
 * @author zhangqian
 * @date 2023/5/15
 */
@Data
public class QueryFreightDTO {

    // 快递产品方式
    private String expressType;

    // 包裹重量
    private String parcelWeighs;

    private String srcProvince;

    private String srcCity;

    private String srcDistrict;

    public String srcAddress;

    private String destProvince;

    private String destCity;

    private String destDistrict;

    public String destAddress;

}
