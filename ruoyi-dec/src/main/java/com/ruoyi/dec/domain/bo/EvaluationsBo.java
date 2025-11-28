package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户评价，包含物流、药房和疗效的评价信息业务对象 evaluations
 *
 * @author ruoyi
 * @date 2025-06-23
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class EvaluationsBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id", groups = { EditGroup.class })
    private Long id;

    /**
     * 物流评分
     */
    @NotNull(message = "物流评分不能为空", groups = { AddGroup.class, EditGroup.class })
    private String logisticsRating;

    /**
     * 物流评价
     */
    @NotBlank(message = "物流评价不能为空", groups = { AddGroup.class, EditGroup.class })
    private String logisticsComment;

    /**
     * 药房评分
     */
    @NotNull(message = "药房评分不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pharmacyRating;

    /**
     * 药房评价
     */
    @NotBlank(message = "药房评价不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pharmacyComment;

    /**
     * 疗效评分
     */
    @NotNull(message = "疗效评分不能为空", groups = { AddGroup.class, EditGroup.class })
    private String efficacyRating;

    /**
     * 疗效评价
     */
    @NotBlank(message = "疗效评价不能为空", groups = { AddGroup.class, EditGroup.class })
    private String efficacyComment;

    /**
     * 电话号码
     */

    private String phonenumber;

    /**
     * 快递地址id
     */

    private Long addressId;

    /**
     * 收货人名称
     */
    @NotBlank(message = "收货人名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 处方号
     */
    @NotBlank(message = "处方号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String prescriptionNo;

}
