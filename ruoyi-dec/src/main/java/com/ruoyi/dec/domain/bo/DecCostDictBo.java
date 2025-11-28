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
 * 费用字典业务对象 dec_cost_dict
 *
 * @author ruoyi
 * @date 2024-10-21
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecCostDictBo extends BaseEntity {

    /**
     *
     */
    @NotNull(message = "不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 区域
     */
    @NotBlank(message = "区域不能为空", groups = { EditGroup.class })
    private String region;

    /**
     * 首重金额
     */
    @NotNull(message = "首重金额不能为空", groups = { EditGroup.class })
    private BigDecimal initWeightMoney;

    /**
     * 续重金额
     */
    @NotNull(message = "续重金额不能为空", groups = { EditGroup.class })
    private BigDecimal continueWeightMoney;

    /**
     * 其他金额
     */
    @NotNull(message = "其他金额不能为空", groups = { EditGroup.class })
    private BigDecimal otherMoney;

    /**
     * 代煎费用
     */
    @NotNull(message = "代煎费用不能为空", groups = { EditGroup.class })
    private BigDecimal decoctMoney;


}
