package com.ruoyi.dec.domain.vo;

import java.math.BigDecimal;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 集采记录视图对象 dec_purchase_inventory_record
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Data
@ExcelIgnoreUnannotated
public class DecPurchaseInventoryRecordVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 集采库存id
     */
    @ExcelProperty(value = "集采库存id")
    private Long inventoryId;

    /**
     * 库存记录
     */
    @ExcelProperty(value = "库存记录")
    private BigDecimal drugAmount;

    /**
     * 1：入库  2：出库
     */
    @ExcelProperty(value = "1：入库  2：出库")
    private String type;

    /**
     * 药材名称
     * */
    private String drugName;

    /**
     * 药材编码
     * */
    private String drugCode;


    /**
     * 创建者
     */
    @ExcelProperty(value = "创建者")
    private String createBy;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 更新者
     */
    @ExcelProperty(value = "更新者")
    private String updateBy;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updateTime;


}
