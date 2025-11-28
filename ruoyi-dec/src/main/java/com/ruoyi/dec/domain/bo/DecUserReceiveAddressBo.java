package com.ruoyi.dec.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 用户收货地址业务对象 dec_user_receive_address
 *
 * @author ruoyi
 * @date 2024-10-08
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class DecUserReceiveAddressBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 用户id
     */
    @NotNull(message = "用户id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long userId;

    /**
     * 收货人名称
     */
    @NotBlank(message = "收货人名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String name;

    /**
     * 收货人手机号
     */
    @NotBlank(message = "收货人手机号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phoneNumber;

    /**
     * 是否为默认
     */
    @NotNull(message = "是否为默认不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long defaultStatus;

    /**
     * 邮政编码
     */
    @NotBlank(message = "邮政编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String postCode;

    /**
     * 省份/直辖市
     */
    @NotBlank(message = "省份/直辖市不能为空", groups = { AddGroup.class, EditGroup.class })
    private String province;

    /**
     * 城市
     */
    @NotBlank(message = "城市不能为空", groups = { AddGroup.class, EditGroup.class })
    private String city;

    /**
     * 区
     */
    @NotBlank(message = "区不能为空", groups = { AddGroup.class, EditGroup.class })
    private String region;
    /**
     * 行政区划
     */
    @NotBlank(message = "行政区划不能为空", groups = { AddGroup.class, EditGroup.class })
    private String cantCode;
    /**
     * 详细地址(街道)
     */
    @NotBlank(message = "详细地址(街道)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String detailAddress;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 处方号
     */
    @NotBlank(message = "处方号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String prescriptionNo;

    /**
     * 订单号
     */
    private String ordercode;

    /**
     * 快递费用
     */
    private String expressfee;
    /**
     * 快递状态
     */
    private String shippingstatus;
    /**
     * 快递单号
     */
    private String serialno;

    /**
     *处方id
     */
    private List<Long> ids;

    /**
     * 医院名称
     */
    private String hospitalName;
    /**
     * 副数
     */
    private Long pairs;

    /**
     * 订单总金额
     */
    private BigDecimal totalAmount;
    /**
     * 运单号
     */
    private String waybillNo;

    /**
     * 发货方式  ems：邮政 ，sf顺丰 ， tc同城
     * */
    private String deliveryMethod;

    /**
     * 发货人
     * */
    private String shipper;

    /**
     * 发货时间
     * */
    private String deliveryTime;

    /**
     * 发货时间开始
     */
    private String beginDeliveryTime;

    /**
     * 发货时间结束
     */
    private String endDeliveryTime;

    /**
     * 拼接完整地址
     *
     * @return 拼接后的完整地址字符串
     */
    public String getFullAddress() {
        StringBuilder fullAddress = new StringBuilder();

        // 添加省份
        if (province != null && !province.isEmpty()) {
            fullAddress.append(province);
        }

        // 添加城市
        if (city != null && !city.isEmpty()) {
            fullAddress.append(city);
        }

        // 添加区
        if (region != null && !region.isEmpty()) {
            fullAddress.append(region);
        }

        // 添加行政区划
        if (cantCode != null && !cantCode.isEmpty()) {
            fullAddress.append(cantCode);
        }

        // 添加详细地址
        if (detailAddress != null && !detailAddress.isEmpty()) {
            fullAddress.append(detailAddress);
        }

        return fullAddress.toString();
    }

}
