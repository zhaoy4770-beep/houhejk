package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

import java.util.List;

/**
 * Class Description
 *
 * @author zhangqian
 * @date 2022/5/6
 */
@Data
public class OtmsOrderDTO {

    /**
     * OTMS 系统项目编码（ 需要提前在
     *     OTMS 系统内维护）
     *     是
     */
    private String projectCode;

    /**
     * OTMS 系统客户编码（ 需要提前在
     *     OTMS 系统内维护）
     *     否
     */
    private String customerCode;

    /**
     * 客户订单号 是
     * 医寄通字段
     */
    private String merchantOrderNo;
    /**
     * ⽉结卡号 否   付款方式为月结时必填
     */
    private String custId;
    /**
     * 需求订单类型（1-运输单，2-仓配单）， 默认为1 否  固定取值：1-运输单
     */
    private Integer orderType;
    /**
     * 是否需要⼈⼯审核（1需要；2不需要）
     * 不传的话，默认是不需要⼈⼯审核；
     *     注意：不需要⼈⼯审核时，系统会⾃动审核
     *     数据，会对部分⾮必填参数进⾏校验，校验
     *             不通过会导致下单失败
     *     否
     *     按照现有医药标准业务流程，暂时给定：1需要
     */
    private Integer isNeedCheck;

    /**
     * 是否直接下发（1直接下发；2不直接下发）
     * 不传的话，默认是直接下发；
     *     注意：直接下发若出现错误，会导致下单失
     *             败
     *     否
     *     按照现有医药标准业务流程，暂时给定：2不直接下发
     */
    private Integer autoPush;

    /**
     * 需求订单包含的运输单列表数据，对象数组
     * 不支持批量下单，需逐个下单，长度为1
     */
    private List<ExeOrderDTO> exeOrderList;



}
