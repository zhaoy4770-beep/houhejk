package com.ruoyi.dec.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 用户收货地址视图对象 dec_user_receive_address
 *
 * @author ruoyi
 * @date 2024-10-08
 */
@Data
@ExcelIgnoreUnannotated
public class DecUserReceiveAddressVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    private Long userId;

    /**
     * 收货人名称
     */
    @ExcelProperty(value = "收货人名称")
    private String name;

    /**
     * 收货人手机号
     */
    @ExcelProperty(value = "收货人手机号")
    private String phoneNumber;

    /**
     * 是否为默认
     */
    @ExcelProperty(value = "是否为默认")
    private Long defaultStatus;

    /**
     * 邮政编码
     */
    @ExcelProperty(value = "邮政编码")
    private String postCode;

    /**
     * 省份/直辖市
     */
    @ExcelProperty(value = "省份/直辖市")
    private String province;

    /**
     * 城市
     */
    @ExcelProperty(value = "城市")
    private String city;

    /**
     * 区
     */
    @ExcelProperty(value = "区")
    private String region;
    /**
     * 行政区划
     */
    @ExcelProperty(value = "行政区划")
    private String cantCode;
    /**
     * 详细地址(街道)
     */
    @ExcelProperty(value = "详细地址(街道)")
    private String detailAddress;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String remarks;

    /**
     * 处方号
     */
    private String prescriptionNo;
    /**
     * 订单号
     */
    private String ordercode;

    /**
     * 快递费用
     */
    private String expressfee;
    /**
     * 快递状态
     */
    private String shippingstatus;
    /**
     * 快递单号
     */
    private String serialno;
    /**
     * 运单号
     */
    private String waybillNo;

    /**
     * 回参报文
     */
    private String huicanbw;

    /**
     * 发货方式  ems：邮政 ，sf顺丰 ， tc同城
     * */
    private String deliveryMethod;

    /**
     * 送达凭证
     */
    private String voucher;

    /**
     * 发货人
     * */
    private String shipper;

    /**
     * 发货时间
     * */
    private Date deliveryTime;
}
