package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 预下单
 *
 * @author zhangqian
 * @date 2022/9/16
 */
@Data
public class PreOrderDTO {

    /**
     *  客户订单号
     *  暂时可以随便填
     *  客户不需要填
     */
    private String orderId;
    /**
     *  拖寄物信息（传入则会校验托寄物品类信息）
     *  非必填
     */
    private String cargoName;
    /**
     *  收寄双方信息
     */
    private List<ContactInfoDTO> contactInfoList;
    /**
     *  顺丰月结卡号（传入则会进行高峰管控校验）
     *  非必填
     */
    private String monthlyCard;
    /**
     *  快件产品类别，支持附录《快件产品类别表》的产品编码值，仅可使用与顺丰销售约定的快件产品。
     */
    private String expressTypeId;

    /**
     * 筛单参数转换
     *
     * @param sieveOrderPlusDO
     * @return com.sf.ms.mrds.service.sfapi.dto.PreOrderDTO
     * @author zhangqian
     * @date 2022/9/16
     */
    public static PreOrderDTO parseFromSieveOrderPlusDO(SieveOrderPlusDO sieveOrderPlusDO) {
        PreOrderDTO preOrderDTO = new PreOrderDTO();

        preOrderDTO.setOrderId(UUID.randomUUID().toString());
        preOrderDTO.setExpressTypeId(sieveOrderPlusDO.getExpressType());

        List<ContactInfoDTO> contactInfoDTOList = new ArrayList<>();
        ContactInfoDTO sender = new ContactInfoDTO();
        ContactInfoDTO receiver = new ContactInfoDTO();
        contactInfoDTOList.add(sender);
        contactInfoDTOList.add(receiver);
        preOrderDTO.setContactInfoList(contactInfoDTOList);

        if (sieveOrderPlusDO.getCustomerType() == 2) {
            preOrderDTO.setMonthlyCard(sieveOrderPlusDO.getCustomerCode());
        }else{
            sender.setTel(sieveOrderPlusDO.getCustomerCode());
        }

        sender.setContactType(1);
        sender.setProvince(sieveOrderPlusDO.getSrcProvince());
        sender.setCity(sieveOrderPlusDO.getSrcCity());
        sender.setCounty(sieveOrderPlusDO.getSrcArea());
        sender.setAddress(sieveOrderPlusDO.getSrcAddress());

        receiver.setContactType(2);
        receiver.setProvince(sieveOrderPlusDO.getDestProvince());
        receiver.setCity(sieveOrderPlusDO.getDestCity());
        receiver.setCounty(sieveOrderPlusDO.getDestArea());
        receiver.setAddress(sieveOrderPlusDO.getDestAddress());
        return preOrderDTO;
    }
}
