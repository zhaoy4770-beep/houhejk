package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

/**
 * Class Description
 *
 * @author zhangqian
 * @date 2022/5/6
 */
@Data
public class TcOrderDTO {
    /**
     * 同城开发者ID可在顺丰同城开放平台上自助申请   是
     */
    private Integer devId;
    /**
     * 店铺ID   是
     */
    private String shopId;
    /**
     * 店铺ID类型	1：顺丰店铺ID(默认) ；2：接入方店铺ID 	否
     */
    private Integer shopType;
    /**
     * 商家订单号	不允许重复 	是
     */
    private String merchantOrderNo;
    /**
     * 商家预计备餐时长	分钟级时间 比如: 10 分钟 则传入 10 否
     */
    private Integer shopPreparationTime;
    /**
     * 订单接入来源  固定值医寄通   是
     */
    private String orderSource;
    /**
     *  取货序号	与order_source配合使用
     * 如：饿了么10号单，表示如下：
     * order_source=2;order_sequence=10。
     * 用于骑士快速寻找配送物   否
     */
    private String orderSequence;

    /**
     *  坐标类型	1：百度坐标，2：高德坐标(默认) 否
     */
    private Integer lbsType;
    /**
     *  用户支付方式	1：已付款 0：货到付款    是
     */
    private Integer payType;
    /**
     *  用户下单时间	秒级时间戳   是
     */
    private Integer orderTime;
    /**
     *  是否是预约单	0：非预约单；1：预约单    是
     */
    private Integer isAppoint;
    /**
     *  预约单类型	预约单的时候传入,1：预约单送达单；2：预约单上门单  否
     */
    private Integer appointType;
    /**
     *  用户期望送达时间	若传入自此段且时间大于配送时效，
     *  则按照预约送达单处理，时间小于配送时效按照立即单处理；
     *  appoint_type=1时需必传,秒级时间戳；
     *   否
     */
    private Integer expectTime;
    /**
     *  用户期望上门时间	appoint_type=2时需必传,秒级时间戳
     *   否
     */
    private Integer expectPickupTime;
    /**
     *  商家期望送达时间	只展示给骑士，不参与时效考核；秒级时间戳    否
     */
    private Integer shopExpectTime;
    /**
     *  是否保价，0：非保价；1：保价 是
     */
    private Integer isInsured;
    /**
     *  是否优先派单，0：否 1：是  是
     */
    private Integer isPriorityAssign;
    /**
     *  是否是专人直送订单，0：否；1：是   是
     */
    private Integer isPersonDirect;
    /**
     *  配送交通工具，0：否；1：电动车；2：小轿车  否
     */
    private Integer vehicle;
    /**
     *  保价金额	单位：分    否
     */
    private Integer declaredValue;
    /**
     *  订单小费，不传或者传0为不加小费	单位分，加小费最低不能少于100分   	否
     */
    private Integer gratuityFee;
    /**
     *  订单备注    否
     */
    private String remark;
    /**
     *  物流流向	1：从门店取件送至用户；2：从用户取件送至门店    否
     */
    private Integer riderPickMethod;

    /**
     *  返回字段控制标志位（二进制）	1:商品总价格，2:配送距离，4:物品重量，8:起送时间，16:期望送达时间，32:支付费用，64:实际支付金额，128:优惠券总金额，256:结算方式
     *  例如全部返回为填入511
     *  否
     */
    private Integer returnFlag;

    /**
     *  推单时间	秒级时间戳   是
     */
    private Integer pushTime;
    /**
     *  版本号	参照文档主版本号填写  是
     *  如：文档版本号1.7,version=17
     */
    private Integer version;

    /**
     *  收货人信息	Obj，详见receive结构 是
     */
    private TcReceiveDTO receive;

    /**
     *  发货店铺信息	Obj，详见shop结构，是
     *  如无特殊说明此字段可忽略
     */
    private TcShopDTO shop;

    /**
     *  订单详情	Obj，详见order_detail结构    是
     */
    private TcOrderDetailDTO orderDetail;

//    /**
//     *  多点取货信息	详细见multi_pickup_info结构  否
//     */
//    private String multiPickupInfo;
}
