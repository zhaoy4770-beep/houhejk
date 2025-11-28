package com.ruoyi.dec.common.constants;

public class ProcessStatus {

    //作废
    public static final String[] CANCEL = {"cancel","作废"};
    //作废
    public static final String[] CANCEL_PHARMACY = {"cancel_pharmacy","药房作废"};
    //待审核
    public static final String[] EXAMINE_PLAN = {"examine_plan","待审核"};
    //审核通过
    public static final String[] EXAMINE_PASS = {"examine_pass","已审核"};
    //待配药
    public static final String[] DISPENS_PLAN = {"dispens_plan","待配药"};
    //已配药
    public static final String[] DISPENS_END = {"dispens_end","已配药"};
    //待核对
    public static final String[] CHECK_PLAN = {"check_plan","待核对"};
    //已核对
    public static final String[] CHECK_END = {"check_end","已核对"};
    //待泡药
    public static final String[] SOAK_PLAN = {"soak_plan","待泡药"};
    //泡药中
    public static final String[] SOAK_IN = {"soak_in","泡药中"};
    //泡药完成
    public static final String[] SOAK_END = {"soak_end","泡药完成"};
    //煎药开始
    public static final String[] DECOCTION_IN = {"decoction_in","煎煮中"};
    //煎药完成
    public static final String[] DECOCTION_END = {"decoction_end","煎煮完成"};
    //包装完成
    public static final String[] PACKAGE_END = {"package_end","包装完成"};
    //待发货
    public static final String[] EXPRESS_PLAN = {"express_plan","待发货"};
    //待确认
    public static final String[] CONFIRMATION_PLAN = {"confirmation_plan","待确认"};
    //已确认
    public static final String[] CONFIRMATION_END = {"confirmation_end","已确认"};
    //已发货
    public static final String[] EXPRESS_END = {"express_send","已发货"};
    //待配送
    public static final String[] DELIVERY_PLAN = {"delivery_plan","待配送"};
    //已配送
    public static final String[] DELIVERY_END = {"delivery_ing","已配送"};
    //待自提
    public static final String[] SELF_PLAN = {"self_plan","待自提"};
    //已自提
    public static final String[] SELF_END = {"self_end","已自提"};
}
