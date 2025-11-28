package com.ruoyi.dec.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 入库信息对象 dec_in_warehouse
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_in_warehouse")
public class DecInWarehouse extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 单据时间
     */
    private Date receiptTime;
    /**
     * 来源类型
     */
    private String sourceType;
    /**
     * 入库单号
     */
    private String warehouseReceipt;
    /**
     * 仓库名称
     */
    private String warehouseName;
    /**
     * 货位号
     */
    private String drugPlace;
    /**
     * 药品数量
     */
    private BigDecimal drugAmount;
    /**
     * 进货单价
     */
    private BigDecimal drugPurchasePrice;
    /**
     * 药品编码
     */
    private String drugCode;
    /**
     * 药品类型
     */
    private String drugType;
    /**
     * 药品名称
     */
    private String drugName;
    /**
     * 批号
     */
    private String batchNumber;
    /**
     * 供货商
     */
    private String drugSupplier;
    /**
     * 生产厂商
     */
    private String drugProducer;
    /**
     * 产地
     */
    private String drugOrigin;
    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @TableLogic
    private String delFlag;
    /**
     * 药品信息id
     */
    private Long drugInfoId;
    /**
     * 库存信息id
     */
    private Long inventoryId;

    /**
     * 备注说明
     */
    private String remark;

    /**
     * 生产时间
     */
    private Date manufactureDate;

    /**
     * 失效时间
     */
    private Date expiringDate;

    /**
     * 药品规格
     */
    private String drugSpecifications;
    /**
     * 药品单位
     */
    private String drugUnit;


    /**
     * 药品等级
     */
    private String yaocaidj;

    /**
     * 仓库类型
     */
    private String warehouseType;

    /**
     * 入库状态
     */
    private String inStatus;

    /**
     * 国药准字
     */
    private String drugStandard;

    /**
     * 随货单号
     */
    private String followGoodsNo;

    /**
     * 外观
     */
    private String facade;

    /**
     * 批准文号
     */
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
    private String inType;

    private String createBy;
    private Date createTime;

    /**
     * 医院编码
     * */
    private String hospitalCode;

}
