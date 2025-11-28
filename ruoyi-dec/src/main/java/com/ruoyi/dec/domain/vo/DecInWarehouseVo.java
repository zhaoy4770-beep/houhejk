package com.ruoyi.dec.domain.vo;

import java.math.BigDecimal;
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
 * 入库信息视图对象 dec_in_warehouse
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@Data
@ExcelIgnoreUnannotated
public class DecInWarehouseVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 单据时间
     */
    @ExcelProperty(value = "单据时间")
    private Date receiptTime;

    /**
     * 来源类型
     */
    @ExcelProperty(value = "来源类型")
    private String sourceType;

    /**
     * 入库单号
     */
    @ExcelProperty(value = "入库单号")
    private String warehouseReceipt;

    /**
     * 仓库名称
     */
    @ExcelProperty(value = "仓库名称")
    private String warehouseName;

    /**
     * 货位号
     */
    @ExcelProperty(value = "货位号")
    private String drugPlace;

    /**
     * 药品类型
     */
    @ExcelProperty(value = "药品类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "dec_medicinal_type")
    private String drugType;

    /**
     * 药品数量
     */
    @ExcelProperty(value = "药品数量")
    private BigDecimal drugAmount;

    /**
     * 进货单价
     */
    @ExcelProperty(value = "进货单价")
    private BigDecimal drugPurchasePrice;
    /**
     * 零售单价
     */
    @ExcelProperty(value = "零售单价")
    private BigDecimal drugSellingPrice;

    /**
     * 药品编码
     */
    @ExcelProperty(value = "药品编码")
    private String drugCode;

    /**
     * 药品名称
     */
    @ExcelProperty(value = "药品名称")
    private String drugName;

    /**
     * 批号
     */
    @ExcelProperty(value = "批号")
    private String batchNumber;

    /**
     * 供货商
     */
    @ExcelProperty(value = "供货商")
    private String drugSupplier;

    /**
     * 生产厂商
     */
    @ExcelProperty(value = "生产厂商")
    private String drugProducer;

    /**
     * 产地
     */
    @ExcelProperty(value = "产地")
    private String drugOrigin;

    /**
     * 备注说明
     */
    @ExcelProperty(value = "备注说明")
    private String remark;

    /**
     * 生产时间
     */
    @ExcelProperty(value = "单据时间")
    private Date manufactureDate;

    /**
     * 失效时间
     */
    @ExcelProperty(value = "失效时间")
    private Date expiringDate;

    /**
     * 药品规格
     */
    @ExcelProperty(value = "药品规格")
    private String drugSpecifications;
    /**
     * 药品单位
     */
    @ExcelProperty(value = "药品单位")
    private String drugUnit;

    /**
     * 药品等级
     */
    private String yaocaidj;

    /**
     * 药品信息id
     */
    private Long drugInfoId;

    /**
     * 库存id
     */
    private Long inventoryId;

    /**
     * 仓库类型
     */
    private String warehouseType;

    /**
     * 入库状态
     */
    @ExcelProperty(value = "入库状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "in_warehouse_status")
    private String inStatus;

    /**
     * 国药准字
     */
    private String drugStandard;

    /**
     * 随货单号
     */
    @ExcelProperty(value = "随货单号")
    private String followGoodsNo;

    /**
     * 外观
     */
    private String facade;

    /**
     * 批准文号
     */
    @ExcelProperty(value = "批准文号")
    private String approvalNumber;

    /**
     * 加成率
     */
    private BigDecimal additionOdds;

    /**
     * 验收结论
     */
    private String acceptanceConclusion;

    /**
     * 发票号
     */
    private String invoiceNumber;

    /**
     * 发票代码
     */
    private String invoiceCode;

    /**
     * 发票金额
     */
    private String invoicePrice;


    /**
     * 入库类型  1正常入库 2非正常入库
     * */
    @ExcelProperty(value = "1正常入库 2非正常入库")
    private String inType;

    private String createBy;
    private Date createTime;

    /**
     * 医院编码
     * */
    private String hospitalCode;
}
