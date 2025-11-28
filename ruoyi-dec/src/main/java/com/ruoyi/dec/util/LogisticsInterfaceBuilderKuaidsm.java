package com.ruoyi.dec.util;
import java.util.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.dec.domain.bo.DecUserReceiveAddressBo;

public class LogisticsInterfaceBuilderKuaidsm {


        public static void main(String[] args) {
            try {
                DecUserReceiveAddressBo bo=new DecUserReceiveAddressBo();
                // 构建主体报文
                Map<String, Object> logisticsInterface = buildLogisticsInterface(bo);

                // 打印调试信息
                ObjectMapper mapper = new ObjectMapper();
                String logisticsInterfaceJson = mapper.writeValueAsString(logisticsInterface);

                // 发送请求
                String response = OrderApiUtils.sendTestOrderRequest(logisticsInterfaceJson,"030001");
                System.out.println("接口响应: " + response);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /**
         * 构建主体报文 logisticsInterface
         */
        public static Map<String, Object> buildLogisticsInterface(DecUserReceiveAddressBo bo) {
            Map<String, Object> logisticsInterface = new HashMap<>();

            // 订单信息
            logisticsInterface.put("logisticsOrderNo", bo.getId()+""); // 物流订单号
            logisticsInterface.put("batchNo", "1"); // 批次号
//            logisticsInterface.put("waybillNo", ""); // 运单号
            logisticsInterface.put("contentsAttribute", "3"); // 内件性质1：文件 3、物品 2：信函 4、包裹
            logisticsInterface.put("bizProductId", 1); // 业务产品ID
            logisticsInterface.put("bizProductNo", 2); // 业务产品编号
            logisticsInterface.put("isQuhao",1); // 是否区号
            logisticsInterface.put("deliveryPasswordFlag", 1); // 投递密码标志
//            logisticsInterface.put("volume", "1"); // 体积
//            logisticsInterface.put("width", "1"); // 宽
//            logisticsInterface.put("height", "1"); // 高
//            logisticsInterface.put("weight", "1"); // 重量
//            logisticsInterface.put("postageTotal", ""); // 邮费
//            logisticsInterface.put("valuationFee", ""); // 保价费
//            logisticsInterface.put("valuationAmount", ""); // 保价金额
//            logisticsInterface.put("shouldPay", ""); // 应付金额
//            logisticsInterface.put("actuallyPay", ""); // 实付金额
//            logisticsInterface.put("insuranceFlag", ""); // 保险标志
//            logisticsInterface.put("insuranceAmount", ""); // 保险金额
//            logisticsInterface.put("insurancePremiumAmount", ""); // 保险费
//            logisticsInterface.put("paymentMode", ""); // 付款方式
            logisticsInterface.put("codFlag", "1"); // 代收款标志
            logisticsInterface.put("codAmount", ""); // 代收款金额
            logisticsInterface.put("receiptFlag", "1"); // 回单标志
            logisticsInterface.put("receiptWaybillNo", ""); // 回单运单号
            logisticsInterface.put("valuableFlag", "1"); // 贵品标志
            logisticsInterface.put("daiBaoZhuang", "1"); // 代包装标志
//            logisticsInterface.put("orgNo", ""); // 机构编号
//            logisticsInterface.put("pickupName", ""); // 揽收人姓名
//            logisticsInterface.put("pickupNumber", ""); // 揽收人编号
//            logisticsInterface.put("pickupPhone", ""); // 揽收人电话
//            logisticsInterface.put("volumeWeight", ""); // 体积重量
//            logisticsInterface.put("feeWeight", ""); // 计费重量
//            logisticsInterface.put("exceptStartTime", ""); // 预计开始时间
//            logisticsInterface.put("exceptEndTime", ""); // 预计结束时间
//            logisticsInterface.put("remarks", ""); // 备注
//            logisticsInterface.put("message", ""); // 消息
            logisticsInterface.put("pushMethod", 1); // 推送方式
            logisticsInterface.put("receiverAgentIdType", "01"); // 收件人代理ID类型

            // 寄件人信息
            Map<String, Object> sender = new HashMap<>();
            sender.put("name", bo.getHospitalName()); // 姓名
            sender.put("postCode", "272200"); // 邮编
            sender.put("phone", "2766555"); // 电话
            sender.put("mobile", "15806679703"); // 手机
            sender.put("prov", "山东省"); // 省份
            sender.put("city", "济宁市"); // 城市
            sender.put("county", "金乡县"); // 区县
            sender.put("address", "金峰东路117号金乡县人民医院智慧中药房"); // 详细地址
            logisticsInterface.put("sender", sender);

            // 收件人信息
            Map<String, Object> receiver = new HashMap<>();
            receiver.put("name", bo.getName()); // 姓名
            receiver.put("postCode", ""); // 邮编
            receiver.put("phone", "2766555"); // 电话
            receiver.put("mobile", bo.getPhoneNumber()); // 手机
            receiver.put("prov", bo.getProvince()); // 省份
            receiver.put("city", bo.getCity()); // 城市
            receiver.put("county", bo.getRegion()); // 区县
            receiver.put("address", bo.getDetailAddress()); // 详细地址
            logisticsInterface.put("receiver", receiver);

            // 投递信息
            Map<String, Object> delivery = new HashMap<>();
            delivery.put("cardType", "1"); // 证件类型
            delivery.put("card", "1"); // 证件号码
            delivery.put("prov", "山东省"); // 省份
            delivery.put("city", "济宁市"); // 城市
            delivery.put("county", "金乡县"); // 区县
            delivery.put("address", "金峰东路117号金乡县人民医院智慧中药房"); // 详细地址
            logisticsInterface.put("delivery", delivery);

            // 内件集合（cargos）
            List<Map<String, Object>> cargos = new ArrayList<>();
            Map<String, Object> cargo = new HashMap<>();
            cargo.put("cargoName", "医用棉签(B型)"); // 商品名称
            cargo.put("cargoCategory", "汤药"); // 商品类型
            cargo.put("cargoQuantity", bo.getPairs()); // 商品数量
            cargo.put("cargoValue", bo.getTotalAmount()); // 商品价值
            cargo.put("cargoWeight", "1.0"); // 商品重量
            cargos.add(cargo);
            logisticsInterface.put("cargos", cargos);

            return logisticsInterface;
        }
    }
