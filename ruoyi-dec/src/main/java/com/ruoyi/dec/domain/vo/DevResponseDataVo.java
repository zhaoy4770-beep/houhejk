package com.ruoyi.dec.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 邮政接口返回参数视图对象 dev_response_data
 *
 * @author ruoyi
 * @date 2025-03-22
 */
@Data
@ExcelIgnoreUnannotated
public class DevResponseDataVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 序列号
     */
    @ExcelProperty(value = "序列号")
    private String serialNo;

    /**
     * 返回代码
     */
    @ExcelProperty(value = "返回代码")
    private String retCode;

    /**
     * 返回消息
     */
    @ExcelProperty(value = "返回消息")
    private String retMsg;

    /**
     * 返回体（JSON格式）
     */
    @ExcelProperty(value = "返回体", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "J=SON格式")
    private String retBody;

    /**
     * 返回日期
     */
    @ExcelProperty(value = "返回日期")
    private Date retDate;

    /**
     * 是否成功
     */
    @ExcelProperty(value = "是否成功")
    private Integer success;

    /**
     * 运单号（从retBody解析）
     */
    @ExcelProperty(value = "运单号", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "从=retBody解析")
    private String waybillNo;

    /**
     * 内部订单号（从retBody解析）
     */
    @ExcelProperty(value = "内部订单号", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "从=retBody解析")
    private String innerOrderNo;

    /**
     * 快递地址id
     */
    @ExcelProperty(value = "快递地址id")
    private Long addressId;

    /**
     * 快递订单号
     */
    @ExcelProperty(value = "快递订单号")
    private String ordercode;

    /**
     * 发货状态
     */
    @ExcelProperty(value = "发货状态")
    private String shippingstatus;


}
