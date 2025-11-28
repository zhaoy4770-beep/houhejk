package com.ruoyi.dec.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import java.math.BigDecimal;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出库信息对象 dec_out_warehouse
 *
 * @author ruoyi
 * @date 2024-10-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dec_out_warehouse")
public class DecOutWarehouse extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;
    /**
     * 助记码
     */
    private String pinyin;
    /**
     * 药品编码
     */
    private String drugCode;
    /**
     * 药品名称
     */
    private String drugName;
    /**
     * 药品规格
     */
    private String drugSpecifications;
    /**
     * 药品单位
     */
    private String drugUnit;
    /**
     * 零售单价
     */
    private BigDecimal drugSellingPrice;
    /**
     * 成本单价
     */
    private BigDecimal drugSechengPrice;
    /**
     * 药品数量
     */
    private BigDecimal drugAmount;
    /**
     * 出库类型 1:处方出库、0:非处方出库
     */
    private String outboundType;
    /**
     * 处方详情id
     */
    private Long prescriptionDetailId;
    /**
     * 药品字典id
     */
    private Long drugInfoId;
    /**
     * 库存id
     */
    private Long inventoryId;
    /**
     * 出库说明
     */
    private String outboundRemark;
    /**
     * 仓库类型
     */
    private String warehouseType;

    /**
     * 出库类型
     * */
    private String outType;


    /**
     * 退药状态  0正常退药 ， 1退药补库存
     * */
    private String backType;

    /**
     * 医院编码
     * */
    private String hospitalCode;
}
