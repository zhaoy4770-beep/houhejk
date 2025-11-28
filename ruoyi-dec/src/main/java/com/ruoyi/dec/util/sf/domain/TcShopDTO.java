package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

/**
 * 同城急送店铺信息
 * 目前该字段仅用于填充直连订单表的发货人信息
 * 同城是是通过shopId来获取商铺地址的
 *
 * @author zhangqian
 * @date 2022/5/11
 */
@Data
public class TcShopDTO {
    /**
     * 是	店铺string（64）
     */
    private String shopName;
    /**
     * 是	店铺电话string（64）
     */
    private String shopPhone;
    /**
     * 是	店铺地址string（255）
     */
    private String shopAddress;
    /**
     * 是	店铺经度string（32）
     */
    private String shopLng;
    /**
     * 是	店铺纬度string（32）
     */
    private String shopLat;

}
