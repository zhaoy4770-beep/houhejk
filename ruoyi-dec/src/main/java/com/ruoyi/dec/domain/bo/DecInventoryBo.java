package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 库存信息业务对象 dec_inventory
 *
 * @author ruoyi
 * @date 2024-10-11
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecInventoryBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 仓库名称
     */
    @NotBlank(message = "仓库名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehouseName;

    /**
     * 货位号
     */
    private String drugPlace;


    private String batchNumber;

    /**
     * 药品编码
     */
    @NotBlank(message = "药品编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugCode;

    /**
     * 药品分类：1 中药饮片 2 中药颗粒 3 中成药 4 自定义
     */
    private String drugType;

    /**
     * 药品名称
     */
    @NotBlank(message = "药品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugName;

    /**
     * 药品总数量
     */
    @NotBlank(message = "药品总数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private String drugAmount;

    /**
     * 药品出库数量
     */
    private String drugOutBoundAmount;

    /**
     * 修改、出库标志
     */
    private Boolean flag;

    /**
     * 出库说明
     */
    private String drugOutBoundRemark;


    private String drugSpecifications;

    private String drugUnit;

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
     * 库存上限
     */
    private BigDecimal inventoryMaximum;

    /**
     * 库存下限
     */
    private BigDecimal inventoryMinimal;


    /**
     * 零售单价
     */
//    @NotNull(message = "零售单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal drugSellingPrice;

    /**
     * 成本单价
     */
//    @NotNull(message = "成本单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal drugSechengPrice;

    /**
     * 助记码
     */
    private String pinyin;

    /**
     * 状态
     */
    @NotBlank(message = "状态（0正常 1停用）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String status;

    private Long drugInfoId;

    private String sxxstatus;   //查询低于下限数量药材


    /**
     * 仓库类型
     */
    private String warehouseType;


    /**
     * 库存状态
     */
    private String inventoryDiscrepancy;

    /**
     * 处方出库状态
     */
    private String prescriptionDifference;

    /**
     * 库存盘点开始
     */
    private String beginTime;

    /**
     * 库存盘点结束
     */
    private String endTime;

    /**
     * 出库类型
     * */
    private String outType;
    /**
     * 删除标志（0代表存在 2代表删除）
     * */
    private String delFlag;

    private String type;

    private Long version;


    /**
     * 医院编码
     * */
    private String hospitalCode;
}
