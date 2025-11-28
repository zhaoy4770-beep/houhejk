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
 * 出库信息业务对象 dec_out_warehouse
 *
 * @author ruoyi
 * @date 2024-10-29
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecOutWarehouseBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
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
     * 出库类型（处方出库、非处方出库）
     */
    private String outboundType;

    /**
     * 仓库类型
     */
    private String warehouseType;

    private String orderType;

    /**
     * 出库时间开始
     */
    private String beginTime;

    /**
     * 出库时间结束
     */
    private String endTime;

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
