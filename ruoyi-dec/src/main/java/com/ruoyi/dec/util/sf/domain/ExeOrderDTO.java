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
public class ExeOrderDTO {

    /**
     * 执⾏单类型
     * 1-运输单
     * 2-⼊库单
     * 3-出库单
     * 是
     *
     * 固定取值：1-运输单
     */
    private Integer exeOrderType;

    // 1-运输单
    /**
     * 地址取数逻辑（1-始发地和⽬的
     * 地信息均提前在 OTMS 系统维
     * 护；2-始发地信息有提前维护，
     * ⽬的地信息没有提前维护；3-始
     * 发地信息没有提前维护，⽬的地信
     * 息有提前维护；4-始发地和⽬的
     * 地信息均没有提前维护。针对提前
     * 维护的站点信息，OTMS系统会校
     * 验站点信息是否存在；对于没有提
     * 前维护的站点信息，OTMS会校验
     * 联系⼈、联系⽅式、详细地址是否
     * 填写）
     * 是
     *
     * 固定取值：4
     */
    private Integer addressFetchingLogic;


    /**
     * 始发地站点编码  否
     * 不传
     */
    private Integer startStationCode;
    /**
     * 始发地站点名称  否
     * 理解为公司名称，可不传
     */
    private String startStationName;
    /**
     * 始发地联系⼈姓名 是
     */
    private String startContactName;
    /**
     * 始发地联系⼈电话 是
     */
    private String startContactPhone;
    /**
     * 始发地详细地址，包含省市区信息  是
     */
    private String startStationAddress;


    /**
     * 始发地省份
     * 医寄通字段
     */
    private String startStationProvince;

    /**
     * 始发地市
     * 医寄通字段
     */
    private String startStationCity;

    /**
     * 始发地区
     * 医寄通字段
     */
    private String startStationDistrict;

    /**
     * 目的地省份
     * 医寄通字段
     */
    private String endStationProvince;

    /**
     * 目的地市
     * 医寄通字段
     */
    private String endStationCity;

    /**
     * 目的地区
     * 医寄通字段
     */
    private String endStationDistrict;

    /**
     * 目的地站点编码 否
     */
    private String endStationCode;
    /**
     * ⽬的地站点名称 否
     */
    private String endStationName;
    /**
     * ⽬的地联系人姓名 是
     */
    private String endContactName;
    /**
     * ⽬的地联系人电话 是
     */
    private String endContactPhone;
    /**
     * ⽬的地详细地址，包含省市区信息  是
     */
    private String endStationAddress;

    /**
     * 产品类型（1-整车、2-零担、3-快递、4-其他） 否
     */
    private Integer productType;

    /**
     * 大网产品类型  是
     * 12精温专递，223精温定航，224精温整车（生产环境与测试环境相同）
     *
     */
    private Integer expressType;
    /**
     * 付款方式 是
     */
    private Integer payMethod;

    /**
     * 温层（1-⾮温控，2-2℃~8℃，
     * 3-10℃~25℃，4-0℃~5℃）  是
     */
    private Integer temperature;
    /**
     * 运输⽅式（1-陆运，2-空运，3-
     * 海运）  否
     */
    private Integer transportType;
    /**
     * 是否保价（1-是，2-否），默认
     * 为2   否
     */
    private Integer isInsure;
    /**
     * 保价⾦额，选择保价服务时必填且
     * ⼤于 0，单位元，保留⼩数点后两
     * 位  否
     */
    private String insureValue;
//    /**
//     * 是否代收货款（1-是，2-否），
//     * 默认为2   否
//     */
//    private Integer isCod;
//    /**
//     * 代收货款⾦额，选择代收货款服务
//     * 时必填且⼤于 0，单位元，保留⼩
//     * 数点后两位   否
//     */
//    private String codValue;
    /**
     * 是否签回单（1-是，2-否），默
     * 认为2
     */
    private Integer isReturnTracking;

    /**
     * 运输单备注信息  否
     */
    private String exeOrderRemark;

    /**
     * ⽣箱逻辑（⽣箱内容）1-客户箱
     * 号、2-货品编码、3-客户箱数  否
     *
     * 固定取值：1-客户箱号
     */
    private Integer createBoxType;
    /**
     * 总重量  否
     */
    private String exeVolume;
    /**
     * 总体积 否
     */
    private String exeWeight;
    /**
     * 总箱数 否
     */
    private Integer totalBoxCount;
    /**
     * 运输执⾏单产品类型（1-常规，
     * 2-紧急，3- 回运，4-往返，5-
     * 定时，9-其他） 否
     */
    private Integer businessType;
    /**
     * 到货时间（Unix时间戳） 否
     * 不传
     */
    private Long orderEta;
    /**
     * 发货时间（Unix时间戳） 否
     * 不传
     */
    private Long orderEtd;

    /**
     * 业务员  否
     */
    private String salesman;

    /**
     * 运输单包含的货品信息列表
     */
    private List<OtmsSkuDTO> skuList;

//    /**
//     * 签收确认（1-需要签收确认，2-
//     * 不需要签收确认，默认传2） 否
//     */
//    private Integer signConfirm;
//
//    /**
//     * 保鲜服务（1-需要保鲜服务，2-
//     * 不需要保鲜服务，默认传2）
//     * 否
//     */
//    private Integer freshService;
//
//    /**
//     * 包装服务（1-需要包装服务，2-
//     * 不需要包装服务，默认传2）
//     * 否
//     */
//    private Integer packageService;
//
//    /**
//     * 是否下call（1-上门取件，2-不否
//     * 上门取件，默认传2）
//     */
//    private Integer isDocall;

//    /**
//     * 承运商（传入的值为在OTMS
//     * 维护的承运商编码，只能传一
//     * 个承运商）
//     * 否
//     */
//    private String carrierCode;

    /**
     * 签回单公司
     *
     * 签回单转三方使用条件：必须在OTMS打印顺丰面单，且用丰运进行收派件
     *
     */
    private String returnTrackingCompany;

    /**
     * 签回单地址否
     */
    private String returnTrackingAddress;

    /**
     * 签回单联系人否
     */
    private String returnTrackingContactName;

    /**
     * 签回单联系方式否
     */
    private String returnTrackingContactPhone;

    /**
     * 是否返回温控物资;（1-是，0-
     * 否，默认是0)
     * 否
     * 针对express_type=12精温专递，视业务需求而定
     */
    private Integer isReturnBox;

    /**
     * 返回温控物资类型（1-返回全部
     * 温控物资，2-只返回温度计）
     * is_return_box = 1 时该字段必
     * 填
     * 针对express_type=12精温专递，视业务需求而定
     */
    private Integer returnBoxType;


    //==========================2-⼊库单======================================

//    /**
//     * 仓库编码    是
//     */
//    private String warehouseCode;
//    /**
//     * 仓单类型
//     * 1-采购订单
//     * 2-调拨订单
//     * 3-销退订单
//     * 默认采购订单   是
//     */
//    private Integer warehouseOrderType;
//    /**
//     * 供应商编码
//     * 是: (仓单
//     * 类型:采购
//     * 订单,调拨
//     * 订单)
//     * 否:(仓单
//     * 类型:销退
//     * 订单)
//     * 注:通过
//     * [原客户
//     * 订单号]
//     * 不可以查
//     * 询原需求
//     * 订单时必填
//     */
//    private String supplierCode;
//    /**
//     * 商客编码
//     * 否: (仓单
//     * 类型:采购
//     * 订单,调拨
//     * 订单)
//     * 是:(仓单
//     * 类型:销退
//     * 订单)
//     * 注:通过
//     * [原客户
//     * 订单号]
//     * 不可以查
//     * 询原需求
//     * 订单时必
//     * 填
//     */
//    private String warehouseSupplierCode;
//    /**
//     * 原客户订单号  否
//     */
//    private String originalCustomerOrderCode;
//
////    private String exeOrderRemark;
////    /**
////     * 运输单包含的货品信息列表
////     */
////    private List<OtmsSkuDO> skuList;
//
//    //==========================3-出库单======================================
////    // "仓库编码")
////    private String warehouseCode;
////    // "仓单类型")
////    private Integer warehouseOrderType;
////    // "供应商编码")
////    private String supplierCode;
////    // "商客编码")
////    private String warehouseSupplierCode;
////    // "原客户订单号")
////    private String originalCustomerOrderCode;
////    /**
////     *  承运商编码
////     */
////    private String carrierCode;
//    /**
//     *  承运商服务类型
//     */
//    private String supplierServiceType;
////    // "付款方式")
////    private Integer payMethod;
////    // "目的地联系人姓名")
////    private String endContactName;
////    // "目的地联系人电话")
////    private String endContactPhone;
////    // "目的地详细信息")
////    private String endStationAddress;
////    // "是否保价")
////    private Integer insure;
////    // "保价金额")
////    private String insureValue;
////    // "是否代收货款")
////    private Integer isCod;
////    // "代收货款金额")
////    private String codValue;
////    // "是否签回单")
////    private Integer isReturnTracking;
////    private String exeOrderRemark;
//
////    private List<OtmsSkuDO> skuList;

}
