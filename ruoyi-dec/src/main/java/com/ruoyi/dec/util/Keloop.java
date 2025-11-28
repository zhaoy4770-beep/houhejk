package com.ruoyi.dec.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dec.domain.bo.DecUserReceiveAddressBo;
import com.ruoyi.dec.util.KeloopSdk.KeloopSdk;
import org.springframework.boot.configurationprocessor.json.JSONArray;
import org.springframework.boot.configurationprocessor.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;

/**
 * 快跑者同城配送业务
 * */
public class Keloop {

    private static final String API_KEY = "d473d441b11131cdd7913956a93888f0";
    private static final String GEOCODING_BASE_URL = "https://restapi.amap.com/v3/geocode/geo";

    // 初始化 SDK
    public static final KeloopSdk keloopSdk = new KeloopSdk(
        "2NSE6KOOP2TJHNEW",  // team_token
        "SV1SJSPFKW19VF0ZTH5M3GXLUFPZDUQU",  // dev_key
        "TNRQOYKKSZBF2211CJR51WXTOT4DA2YQ"   // dev_secret
    );

    public static JsonNode createOrder(DecUserReceiveAddressBo bo){


        // 创建订单示例
        Map<String, Object> bodyParams = new HashMap<>();

        // 订单发送者信息
        bodyParams.put("shop_id", 1);
        bodyParams.put("shop_name", "智慧中药房");
        bodyParams.put("shop_tel", "17562793638");
        bodyParams.put("shop_address", "山东省济宁市金乡县金峰东路117号金乡县人民医院智慧中药房");
        bodyParams.put("shop_tag", "116.314872,35.060328");

//        bodyParams.put("order_content", "中医代煎");
//        bodyParams.put("order_mark", "12");
//        bodyParams.put("order_from", "美团外卖");
        // 订单发送时间
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        String formattedDate = sdf.format(new Date());
        bodyParams.put("order_time", formattedDate);

//        bodyParams.put("order_photo", "http://a4.att.hudong.com/38/47/19300001391844134804474917734_950.png");
//        bodyParams.put("note", 1527150940);

        // 客户信息
        bodyParams.put("customer_name", bo.getName()); // 客户名称
        bodyParams.put("customer_tel", bo.getPhoneNumber()); // 客户电话 隐私号通过,传递如：13034412140,7106
        bodyParams.put("customer_address", bo.getFullAddress()); //客户地址
//        bodyParams.put("customer_tag", getCustomerTag(bo.getFullAddress())); // 客户地址坐标
        bodyParams.put("customer_tag", "116.337239,35.073384"); // 客户地址坐标
        bodyParams.put("order_no", bo.getOrdercode()); // 订单号
        bodyParams.put("order_price",bo.getTotalAmount() ); // 订单的总价
        bodyParams.put("order_origin_price", bo.getTotalAmount()); // 订单的原始价格
        bodyParams.put("pay_status", 0); // 订单支付方式 0 表示已支付、1 表示货到付款
        bodyParams.put("pay_fee", 0); // 订单的原配送费
        bodyParams.put("tip", 0); // 订单的小费
//        bodyParams.put("merchant_code",9); // 商户类型 1:美食,2:甜品奶茶,3:烘焙蛋糕,4:鲜花绿植,5:生鲜果蔬,6:超市百货,7:酒水茶饮,8:数码家电,9:医药健康,0:其他



//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(new Date());
//        calendar.add(Calendar.HOUR_OF_DAY, 1);
//        String preTimes = sdf.format(calendar.getTime());
//        bodyParams.put("pre_times", preTimes); // 预计送达时间的时间戳（10 位）

        bodyParams.put("is_calc_fee", 0); // 是否收取商户配送费：0 需要快跑者计算商户配送费、1 快跑者将不计算商户配送费
        bodyParams.put("contact_tel", bo.getPhoneNumber()); // 第三方系统中的实际取单电话
        String response = keloopSdk.createOrder(bodyParams);

        // 创建ObjectMapper实例
        ObjectMapper objectMapper = new ObjectMapper();
        // 解析JSON字符串
        try {
            JsonNode rootNode = objectMapper.readTree(response);
            JsonNode data = rootNode.get("data");
            // 单号
            String tradeNo = data.get("trade_no").asText();
            // 设置出餐
            commentOrder(tradeNo);
            return rootNode;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 设置出餐
     * */
    public static boolean commentOrder(String tradeNo) throws Exception {
        // 设置出餐
        try {
            Map<String, Object> comment = new HashMap<>();
            // 订单交易号
            comment.put("trade_no",tradeNo);
            // 出餐时间
            comment.put("meal_assessment_time",String.valueOf(System.currentTimeMillis() / 1000));
            String response = keloopSdk.commentOrder(comment);
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode rootNode = objectMapper.readTree(response);
            if(!StringUtils.equals("200",rootNode.get("code").toString())){
                throw new Exception(rootNode.get("message").toString());
            }
        }catch (Exception e){
            throw new Exception("出餐失败"+e.getMessage());
        }
        return true;
    }

    /**
     * 获取订单进程
     * */
    public static JsonNode getOrderLog(String tradeNo) throws Exception {
        // 获取订单进程
        try {
            Map<String, Object> comment = new HashMap<>();
            // 订单交易号
            comment.put("trade_no",tradeNo);
            String response = keloopSdk.getOrderLog(comment);
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode rootNode = objectMapper.readTree(response);
            if(!StringUtils.equals("200",rootNode.get("code").toString())){
                throw new Exception(rootNode.get("message").toString());
            }
            return rootNode;
        }catch (Exception e){
            throw new Exception("获取订单进程失败"+e.getMessage());
        }
    }

    /**
     * 撤销订单
     * */
    public static boolean cancelOrder(String tradeNo,String reason) throws Exception {
        // 撤销订单
        try {
            Map<String, Object> comment = new HashMap<>();
            // 订单交易号
            comment.put("trade_no",tradeNo);
            comment.put("reason",reason); //撤销原因
            String response = keloopSdk.cancelOrder(comment);
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode rootNode = objectMapper.readTree(response);
            if(!StringUtils.equals("200",rootNode.get("code").toString())){
                throw new Exception(rootNode.get("message").toString());
            }
        }catch (Exception e){
            throw new Exception("撤销失败"+e.getMessage());
        }
        return true;
    }

    /**
     * 获取订单详情  用来获取送达时获取配送员送达的照片
     * */
    public static String getOrderInfo(String tradeNo) throws Exception {
        // 获取订单详情
        try {
            Map<String, Object> comment = new HashMap<>();
            // 订单交易号
            comment.put("trade_no",tradeNo);
            String response = keloopSdk.getOrderInfo(comment);
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode rootNode = objectMapper.readTree(response);
            if(!StringUtils.equals("200",rootNode.get("code").toString())){
                throw new Exception(rootNode.get("message").toString());
            }
            String s = rootNode.get("data").asText();
            System.out.println(s);
            return rootNode.get("data").get("picture_proof").asText();
        }catch (Exception e){
            throw new Exception("查询失败"+e.getMessage());
        }
    }

    /**
     * Http get request
     * 获取用户坐标
     * @param fullAddress 用户地址
     * @return 响应结果
     */
    public static String getCustomerTag(String fullAddress) {
        try {
            // 对地址进行URL编码
            String encodedAddress = URLEncoder.encode(fullAddress, StandardCharsets.UTF_8.toString());
            String url = GEOCODING_BASE_URL + "?address=" + encodedAddress + "&output=json&key=" + API_KEY;

            HttpURLConnection connection = null;
            try {
                URL requestUrl = new URL(url);
                connection = (HttpURLConnection) requestUrl.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(3000);
                connection.setReadTimeout(3000);

                // 获取响应
                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream(), "UTF-8"))) {
                        String line;
                        StringBuilder response = new StringBuilder();
                        while ((line = in.readLine()) != null) {
                            response.append(line);
                        }
                        return parseFirstLocation(response.toString());
                    }
                } else {
                    return null;
                }
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("HTTP GET request failed", e);
        }
    }


    /**
     * 获取高德API返回的第一个坐标
     * */
    private static String parseFirstLocation(String jsonResponse) throws Exception {
        JSONObject jsonObject = new JSONObject(jsonResponse);
        if (jsonObject.getInt("status") == 1) {
            JSONArray geocodes = jsonObject.getJSONArray("geocodes");
            if (geocodes.length() > 0) {
                JSONObject firstGeocode = geocodes.getJSONObject(0);
                return firstGeocode.getString("location");
            }
        }
        return null;
    }

}
