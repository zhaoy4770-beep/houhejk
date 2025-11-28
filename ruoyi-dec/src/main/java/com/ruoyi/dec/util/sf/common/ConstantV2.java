package com.ruoyi.dec.util.sf.common;

/**
 * 常量
 *
 * @author zhangqian
 * @date 2020/9/11
 */
public class ConstantV2 {

    private static final String OPEN_API_URI_PREFIX = "/open/api/v2";

    /**
     * 预下单
     */
    public static final String URI_PRE_ORDER = OPEN_API_URI_PREFIX + "/preOrder";

    /**
     * 时效运费查询
     */
    public static final String URI_FREIGHT_QUERY = OPEN_API_URI_PREFIX + "/freightQuery";

    /**
     * 直连下单
     */
    public static final String URI_CREATE_ORDER = OPEN_API_URI_PREFIX + "/createOrder";

    /**
     * 退换货下单
     */
    public static final String URI_ADD_EXCHANGE_ORDER = OPEN_API_URI_PREFIX + "/addExchangeOrder";



    /**
     * 路由查询
     */
    public static final String URI_LIST_ORDER_ROUTE = OPEN_API_URI_PREFIX + "/listOrderRoute";

    /**
     * 路由查询
     */
    public static final String URI_QUERY_ROUTES = OPEN_API_URI_PREFIX + "/queryRoutes";

    /**
     * 上门回调
     */
    public static final String URI_HANDOVER = OPEN_API_URI_PREFIX + "/handover";


    /**
     * 订单筛选（筛单）
     */
    public static final String URI_SIEVE_ORDER = OPEN_API_URI_PREFIX + "/sieveOrder";

    /**
     * 高峰管控（筛单）
     */
    public static final String URI_SIEVE_ORDER_PLUS = OPEN_API_URI_PREFIX + "/sieveOrderPlus";

    /**
     * 取消运单
     */
    public static final String URI_CANCEL_ORDER = OPEN_API_URI_PREFIX + "/cancelThirdOrder";

    /**
     * 路由拦截
     */
    public static final String URI_WANTED_ORDER = OPEN_API_URI_PREFIX + "/wantedOrder";

    /**
     * 清单运费查询
     */
    public static final String URI_SFWAY_BILL = OPEN_API_URI_PREFIX + "/sfwaybill";

    /**
     * 面单查询
     */
    public static final String URI_LIST_SELF_PRINT = OPEN_API_URI_PREFIX + "/listSelfPrintDO";

    /**
     * 打印面单
     */
    public static final String URI_PRINT_WAYBILLS = OPEN_API_URI_PREFIX + "/printWaybills";

    /**
     * 获取微派结果
     */
    public static final String URI_GET_WP_RESULT = OPEN_API_URI_PREFIX + "/getTaskResult";

    /**
     * 保费查询
     */
    public static final String URI_SUPPORT_VALUE = OPEN_API_URI_PREFIX + "/supportValue";

    /**
     * 查询运单温湿度，只有开通了IN130温度追溯（离线）增值服务的订单才能使用此接口
     */
    public static final String URI_GET_MAIL_HUMITURE = OPEN_API_URI_PREFIX + "/getMailHumiture";

    /**
     * 实时温度查询
     */
    public static final String URI_TEMPERATURE = OPEN_API_URI_PREFIX + "/order/temperature";

    /**
     * 获取订单详情
     */
    public static final String URI_ORDER_DETAIL = OPEN_API_URI_PREFIX + "/thirdOrderDetail";

    /**
     * 清单运费查询
     */
    public static final String URI_SUB_MAIL_NO = OPEN_API_URI_PREFIX + "/addSubMailNo";

    /**
     * 通用的取消订单
     */
    public static final String URI_COMMON_CANCEL_ORDER = OPEN_API_URI_PREFIX + "/cancelOrder";

    /**
     * otms新增订单
     */
    public static final String URI_OTMS_ADD_ORDER = OPEN_API_URI_PREFIX + "/otms/addOrder";

    /**
     * otms取消订单
     */
    public static final String URI_OTMS_CANCEL_ORDER = OPEN_API_URI_PREFIX + "/otms/cancelOrder";

    /**
     * otms取消订单
     */
    public static final String URI_OTMS_LIST_ROUTE = OPEN_API_URI_PREFIX + "/otms/listOtmsOrderRoute";

    /**
     * 同城急送创建订单
     */
    public static final String URI_SFTC_CREATE_ORDER = OPEN_API_URI_PREFIX + "/tc/createOrder";

    public static final String URI_SFTC_PRE_CREATE_ORDER = OPEN_API_URI_PREFIX + "/tc/preCreateOrder";

    /**
     * 同城急送取消订单
     */
    public static final String URI_SFTC_CANCEL_ORDER = OPEN_API_URI_PREFIX + "/tc/cancelOrder";

    public static final String URI_SFTC_LIST_ORDER_FEED = OPEN_API_URI_PREFIX + "/tc/listOrderFeed";

    public static final String URI_SFTC_GET_ORDER_STATUS = OPEN_API_URI_PREFIX + "/tc/getOrderStatus";

    public static final String URI_SFTC_GET_CALLBACK_INFO = OPEN_API_URI_PREFIX + "/tc/getCallbackInfo";

    public static final String URI_SFTC_RIDER_VIEW_V2 = OPEN_API_URI_PREFIX + "/tc/riderViewV2";


    /**
     * 生成运单号
     */
    public static final String URI_API_GENERATE_MAIL_NO = OPEN_API_URI_PREFIX + "/generateMailNo";




    /**
     * 路由注册
     */
    public static final String URI_REGISTER_ROUTE = OPEN_API_URI_PREFIX + "/registerRoute";

}
