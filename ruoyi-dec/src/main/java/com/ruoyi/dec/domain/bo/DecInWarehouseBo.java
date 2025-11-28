package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 入库信息业务对象 dec_in_warehouse
 *
 * @author ruoyi
 * @date 2024-10-11
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecInWarehouseBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 单据时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date receiptTime;

    /**
     * 来源类型
     */
//    @NotBlank(message = "来源类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sourceType;

    /**
     * 入库单号
     */
    @NotBlank(message = "入库单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehouseReceipt;

    /**
     * 仓库名称
     */
    @NotBlank(message = "仓库名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehouseName;

    /**
     * 货位号
     */
//    @NotBlank(message = "货位号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugPlace;

    /**
     * 药品类型
     */
    private String drugType;

    /**
     * 药品数量
     */
    @NotNull(message = "药品数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal drugAmount;

    /**
     * 进货单价
     */
    @NotNull(message = "进货单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal drugPurchasePrice;
    /**
     * 药品id
     */
    @NotBlank(message = "药品ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugInfoId;
    /**
     * 药品编码
     */
    @NotBlank(message = "药品编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugCode;

    /**
     * 药品名称
     */
    @NotBlank(message = "药品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugName;

    /**
     * 批号
     */
//    @NotBlank(message = "批号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String batchNumber;

    /**
     * 供货商
     */
//    @NotBlank(message = "供货商不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugSupplier;

    /**
     * 生产厂商
     */
//    @NotBlank(message = "生产厂商不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugProducer;

    /**
     * 产地
     */
    private String drugOrigin;

    /**
     * 备注说明
     */
    private String remark;

    /**
     * 生产时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date manufactureDate;

    /**
     * 失效时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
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
     * 库存id
     */
    private String inventoryId;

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

    /**
     * 单据时间开始
     */
    private String beginTime;

    /**
     * 单据时间结束
     */
    private String endTime;

    /**
     * 医院编码
     * */
    private String hospitalCode;

    /**
     * id列表
     * */
    private String ids;
}
