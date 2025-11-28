package com.ruoyi.dec.util;

import java.util.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.dec.util.OrderApiUtils;

public class LogisticsInterfaceBuilder {

    public static void main(String[] args) {
        try {
            Map<String,Object> map=new HashMap<>();
            // 构建主体报文
            Map<String, Object> logisticsInterface = buildLogisticsInterface(map);

            // 打印调试信息
            System.out.println("构建的报文: " + logisticsInterface);
            // 将logisticsInterface转换为JSON字符串
            ObjectMapper mapper = new ObjectMapper();
            String logisticsInterfaceJson = mapper.writeValueAsString(logisticsInterface);
            // 发送请求
            System.out.println("+========"+logisticsInterfaceJson);
            String response = OrderApiUtils.sendTestOrderRequest("["+logisticsInterfaceJson+"]","020003");
            System.out.println("接口响应: ====" + response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 构建主体报文 logisticsInterface
     */
    public static Map<String, Object> buildLogisticsInterface(Map<String,Object> map) {
        Map<String, Object> logisticsInterface = new HashMap<>();

        // 订单信息
        logisticsInterface.put("createdTime", new Date()); // 订单接入时间，格式：yyyy-MM-dd HH:mm:ss
       // logisticsInterface.put("ecommerceUserId", "xyd"); // 电商客户标识
       // logisticsInterface.put("senderNo", "90000009515594"); // 协议客户代码
        logisticsInterface.put("logisticsOrderNo", map.get("prescription_no")); // 物流订单号
//        logisticsInterface.put("batchNo", "1"); // 批次号
//        logisticsInterface.put("waybillNo", "9891787223649"); // 运单号
//        logisticsInterface.put("oneBillFlag", "0"); // 一票多件标志：0正常，1一票多件
//        logisticsInterface.put("oneBillNum", "1"); // 一票多件数量
//        logisticsInterface.put("submailNo", "12345678"); // 子单号
//        logisticsInterface.put("oneBillFeeType", "1"); // 一票多件计费方式：1主单统一计费，2分单免首重计费，3平均重量计费，4主分单单独计费
        logisticsInterface.put("contentsAttribute", "3"); // 内件性质：1文件，2信函，3物品，4包裹
        logisticsInterface.put("productType", "11"); // 业务产品分类：1特快专递，2快递包裹，3到付，9即日，10电商标快，11标准快递
//        logisticsInterface.put("bizProductNo", "1"); // 业务产品编号
//        logisticsInterface.put("weight", "20"); // 订单重量，单位：克
//        logisticsInterface.put("volume", "12.3"); // 订单体积，单位：立方厘米
//        logisticsInterface.put("length", "23"); // 长，单位：厘米
//        logisticsInterface.put("width", "2"); // 宽，单位：厘米
//        logisticsInterface.put("height", "12"); // 高，单位：厘米
//        logisticsInterface.put("postageTotal", "123"); // 邮费，单位：元
        logisticsInterface.put("pickupNotes", "无"); // 备注
//        logisticsInterface.put("insuranceFlag", "1"); // 保险保价标志：1基本，2保价，3保险
//        logisticsInterface.put("insuranceAmount", "21"); // 保价金额，单位：元
//        logisticsInterface.put("insurancePremiumAmount", "12"); // 保险金额，单位：元
//        logisticsInterface.put("deliverType", "2"); // 投递方式：1客户自提，2上门投递，3智能包裹柜，4网点代投
//        logisticsInterface.put("deliverPreDate", "2020-10-12 00:00:00"); // 投递预约开始时间，格式：yyyy-MM-dd HH:mm:ss
//        logisticsInterface.put("deliverPreEndDate", "2021-10-12 10:00:00"); // 投递预约结束时间，格式：yyyy-MM-dd HH:mm:ss
//        logisticsInterface.put("pickupType", "1"); // 揽收方式：0客户送货上门，1机构上门揽收
//        logisticsInterface.put("pickupPreBeginTime", "2020-10-12 00:00:00"); // 揽收预约起始时间，格式：yyyy-MM-dd HH:mm:ss
//        logisticsInterface.put("pickupPreEndTime", "2021-10-12 10:00:00"); // 揽收预约截至时间，格式：yyyy-MM-dd HH:mm:ss
//        logisticsInterface.put("paymentMode", "1"); // 付款方式：1寄件人，2收件人，3第三方，4收件人集中付费，5免费，6寄/收件人，7预付卡
//        logisticsInterface.put("codFlag", "1"); // 代收款标志：1代收货款，2代缴费，9无
//        logisticsInterface.put("codAmount", "0"); // 代收款金额，单位：元（不能为空）
//        logisticsInterface.put("receiptFlag", "1"); // 回单标识：1基本，2回执，3短信，5电子返单，6格式返单，7自备返单，8反向返单
//        logisticsInterface.put("receiptWaybillNo", ""); // 回单运单号
//        logisticsInterface.put("electronicPreferentialNo", ""); // 电子优惠券号
//        logisticsInterface.put("electronicPreferentialAmount", "0"); // 电子优惠券金额，单位：元（不能为空）
//        logisticsInterface.put("valuableFlag", "0"); // 贵品标识：0无，1有
//        logisticsInterface.put("senderSafetyCode", ""); // 寄件人安全码
//        logisticsInterface.put("receiverSafetyCode", ""); // 收件人安全码
//        logisticsInterface.put("note", ""); // 备注（针对公安交管邮件）
//        logisticsInterface.put("projectId", ""); // 项目ID
//        logisticsInterface.put("teanIncrementFlag", "0"); // 特安标识：0否，1是
//        logisticsInterface.put("returnMobile", ""); // 退件手机号

        // 寄件人信息
        Map<String, Object> sender = new HashMap<>();
        sender.put("name", "金乡县人民医院"); // 用户姓名
        sender.put("postCode", "272200"); // 用户邮编
        sender.put("phone", "15806679703"); // 用户电话
        sender.put("mobile", "15806679703"); // 用户手机
        sender.put("prov", "山东省"); // 省份
        sender.put("city", "济宁市"); // 市
        sender.put("county", "金乡县"); // 县（区）
        sender.put("address", "金峰东路117号智慧中医房"); // 详细地址
        logisticsInterface.put("sender", sender);

        // 收件人信息
        Map<String, Object> receiver = new HashMap<>();
        receiver.put("name", map.get("hospital_name")); // 用户姓名
        receiver.put("postCode", "322000"); // 用户邮编
        receiver.put("phone", "15806679703"); // 用户电话
        receiver.put("mobile", "15806679703"); // 用户手机
        receiver.put("prov", "山东省"); // 省份
        receiver.put("city", "济宁市"); // 市
        receiver.put("county", "金乡县"); // 县（区）
        if("金乡县中医医院".equals(map.get("hospital_name"))){
            if(map.get("prescription_type").equals("1")){
                receiver.put("address", "金乡县新华路117号"+map.get("dept_name")); // 详细地址
            }else{
                receiver.put("address", "金乡县新华路117号门诊楼"); // 详细地址
            }
        }
        logisticsInterface.put("receiver", receiver);
        // 内件集合（cargos）
        List<Map<String, Object>> cargos = new ArrayList<>();
        Map<String, Object> cargo = new HashMap<>();
        cargo.put("cargoName", "中药"); // 商品名称
//        cargo.put("cargoCategory", ""); // 商品类型
//        cargo.put("cargoQuantity", "1"); // 商品数量（不能为空）
//        cargo.put("cargoValue", "0"); // 商品单价，单位：元（不能为空）
//        cargo.put("cargoWeight", "0"); // 商品重量，单位：克（不能为空）
//        cargo.put("cargoMailNo", ""); // 商品邮件号
//        cargo.put("orderNo", ""); // 订单号（用于一票多件）
//        cargo.put("length", "0"); // 长，单位：厘米（用于一票多件，不能为空）
//        cargo.put("width", "0"); // 宽，单位：厘米（用于一票多件，不能为空）
//        cargo.put("high", "0"); // 高，单位：厘米（用于一票多件，不能为空）
        cargos.add(cargo);
        logisticsInterface.put("cargos", cargos);

        return logisticsInterface;
    }
}
