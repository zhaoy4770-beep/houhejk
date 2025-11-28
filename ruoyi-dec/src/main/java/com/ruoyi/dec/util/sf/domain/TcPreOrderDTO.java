package com.ruoyi.dec.util.sf.domain;

import com.alibaba.fastjson.JSONArray;
import lombok.Data;

/**
 * 同城订单预下单参数
 *
 * @author zhangqian
 * @date 2022/5/6
 */
@Data
public class TcPreOrderDTO{

    /**
     * 店铺ID   是
     */
    private String shopId;
    /**
     * 店铺ID类型	1：顺丰店铺ID(默认) ；2：接入方店铺ID 	否
     */
    private Integer shopType;

    /**
     * 用户地址经度 是
     */
    private String userLng;

    /**
     * 用户地址纬度 是
     */
    private String userLat;

    /**
     * 用户详细地址 是
     */
    private String userAddress;

    /**
     * 发单城市，用来校验是否跨城；请填写城市的中文名称，如北京市、深圳市 否
     */
    private String cityName;

    /**
     * 	是	物品重量（单位：克）
     */
    private Integer weight;
    /**
     *  是	物品类型	枚举值见下面定义
     */
    private Integer productType;
    /**
     *  否	用户订单总金额（单位：分）
     */
    private Integer totalPrice;
    /**
     *  否	是否是预约单	0：非预约单；1：预约单
     */
    private Integer isAppoint;
    /**
     *  否	预约单类型	预约单的时候传入，1：预约单送达单；2：预约单上门单
     */
    private Integer appointType;
    /**
     *  否	用户期望送达时间	若传入自此段且时间大于配送时效，则按照预约送达单处理，时间小于配送时效按照立即单处理；appoint_type=1时需必传,秒级时间戳
     */
    private Integer expectTime;
    /**
     *  否	用户期望上门时间	appoint_type=2时需必传,秒级时间戳
     */
    private Integer expectPickupTime;
    /**
     *  否	坐标类型，1：百度坐标，2：高德坐标
     */
    private Integer lbsType;
    /**
     *  否	代收金额	单位：分
     */
    private Integer receiveUserMoney;
    /**
     *  否	是否保价，0：非保价；1：保价
     */
    private Integer isInsured;
    /**
     *  否	是否是专人直送订单，0：否；1：是
     */
    private Integer isPersonDirect;
    /**
     *  否	配送交通工具，0：否；1：电动车；2：小轿车
     */
    private Integer vehicle;
    /**
     *  否	保价金额	单位：分
     */
    private Integer declaredValue;
    /**
     *  否	订单小费，不传或者传0为不加小费	单位分，加小费最低不能少于100分
     */
    private Integer gratuityFee;
    /**
     *  否	物流流向	1：从门店取件送至用户；
     */
    private Integer riderPickMethod;
    /**
     *  否	返回字段控制标志位（二进制）	1:商品总价格，2:配送距离，4:物品重量，8:起送时间，16:期望送达时间，32:支付费用，64:实际支持金额，128:优惠券总金额，256:结算方式
     */
    private Integer returnFlag;

    /**
     *  是	推单时间	秒级时间戳
     */
    private Integer pushTime;
    /**
     *  否	发货店铺信息；obj，详见shop结构	平台级开发者需要传入
     */
    private TcShopDTO shop;

    /**
     *  否	多点取货信息	详细见multi_pickup_info结构
     *  pickup_shop_address	string（64）	空	是	取货点地址
     * pickup_lng	string（32）	空	是	取货点经度
     * pickup_lat	string（32）	空	是	取货点纬度
     *
     */
    private JSONArray multiPickupInfo;

}
