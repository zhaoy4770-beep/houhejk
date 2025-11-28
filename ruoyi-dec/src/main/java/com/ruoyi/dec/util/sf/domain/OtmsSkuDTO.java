package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

/**
 * Class Description
 *
 * @author zhangqian
 * @date 2022/5/6
 */
@Data
public class OtmsSkuDTO {

    /**
     * 是:(生箱类
     * 型为‘客户
     * 箱号’的运
     * 输单)
     * 否：(其他)
     * 若客户无特殊要求，可默认箱号为1进行传值
     */
    private String boxNo;

    /**
     *  箱长否
     */
    private Double boxLength;

    /**
     *  箱宽否
     */
    private Double boxWidth;

    /**
     *  箱高否
     */
    private Double boxHeight;

    /**
     *  箱重量否
     */
    private Double boxWeight;

    /**
     *  箱体积否
     */
    private Double boxVolume;

    /**
     *  箱客户个性化字段
     * (根据系统中项目可配置能力传不同的
     * key) 否
     */
    private String boxCustomerExtraInfo;

    /**
     * 批号   否
     */
    private String produceNumber;
    /**
     * 生产日期（时间戳）   否
     */
    private Long produceDate;
    /**
     * 有效期（时间戳）   否
     */
    private Long expireDate;
    /**
     * 货品单价（单位元，保留两位⼩数）   否
     */
    private String unitPrice;
    /**
     * 货品编号   否
     */
    private String skuNo;
    /**
     * 货品名称   是
     */
    private String skuName;
    /**
     * 货品数量，需⼤于 0   是
     */
    private Integer skuCount;
    /**
     * 单个货品重量
     * 运输单：
     * 是，
     * 出⼊库
     * 单：否
     */
    private String skuWeight;
    /**
     * 单个货品体积
     * 运输单：
     * 是，
     * 出⼊库
     * 单：否
     */
    private String skuVolume;


    /**
     *  上市许可持有人 否
     */
    private String permitHolder;

    /**
     * 货品客户个性化字段
     * (根据系统中项目可配置能力传不同的
     * key)
     * 否
     */
    private String skuCustomerExtraInfo;


    /**
     * 结算箱规（非必填默认为中箱）
     *     否
     *     针对express_type=12精温专递，视业务需求而定
     */
    private String trboxType;


}
