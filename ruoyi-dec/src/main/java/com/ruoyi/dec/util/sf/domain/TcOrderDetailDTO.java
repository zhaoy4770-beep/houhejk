package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

import java.util.List;

/**
 * Class Description
 *
 * @author zhangqian
 * @date 2022/5/11
 */
@Data
public class TcOrderDetailDTO {

    /**
     * int(11)	0	是	用户订单商品总金额（单位：分）	100 表示1元（最大值为100万, 超过此值则按100万计算）
     */
    private Integer totalPrice;
    /**
     * int(11)	0	是	物品类型	枚举值见下面定义
     */
    private Integer productType;
    /**
     * int(11)	0	否	用户实付商家金额（单位：分）	100 表示1元
     */
    private Integer userMoney;
    /**
     * int(11)	0	否	商家实收用户金额（单位：分）	100 表示1元
     */
    private Integer shopMoney;
    /**
     * int(11)	0	是	物品重量（单位：克）	100 表示100g
     */
    private Integer weightGram;
    /**
     * int(11)	0	否	物品体积（单位：升）	1 表示1升
     */
    private Integer volumeLitre;
    /**
     * int(11)	0	否	商家收取用户的配送费（单位：分）	100 表示1元
     */
    private Integer deliveryMoney;
    /**
     * int(11)	0	是	物品个数
     */
    private Integer productNum;
    /**
     * int(11)	0	是	物品种类个数
     */
    private Integer productTypeNum;
    /**
     * array	空	是	物品详情；数组结构，详见product_detail结构
     */
    private List<TcProductDetailDTO> productDetail;

}
