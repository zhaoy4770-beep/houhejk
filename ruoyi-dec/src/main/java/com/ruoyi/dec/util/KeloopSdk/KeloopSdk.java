package com.ruoyi.dec.util.KeloopSdk;

import com.ruoyi.dec.util.KeloopSdk.Md5Sign;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class KeloopSdk {
//    private static final String BASE_URL = "https://open.keloop.cn";
    private static final String BASE_URL = "http://179.120.120.219:7777";

    private static final int VERSION = 1;

    private String teamToken;  // 团队 Token
    private String devKey;     // 开发者 key
    private String devSecret;  // 开发者 密钥

    public KeloopSdk(String teamToken, String devKey, String devSecret) {
        this.teamToken = teamToken;
        this.devKey = devKey;
        this.devSecret = devSecret;

        if (devKey == null || devKey.isEmpty() || devSecret == null || devSecret.isEmpty()) {
            throw new IllegalArgumentException("dev_key 或 dev_secret 异常");
        }
        if (teamToken == null || teamToken.isEmpty()) {
            throw new IllegalArgumentException("team_token 异常");
        }
    }

    /**
     * 生成 ticket
     * @return 生成的 ticket
     */
    private String genTicket() {
        String uuid = UUID.randomUUID().toString();
        return uuid.toUpperCase();
    }

    /**
     * 封装参数
     * @param param 请求参数
     * @return 封装后的参数
     */
    private Map<String, String> genParam(Map<String, Object> param) {
        Map<String, String> data = new HashMap<>();
        data.put("version", String.valueOf(VERSION));
        data.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
        data.put("ticket", genTicket());
        data.put("team_token", teamToken);
        data.put("dev_key", devKey);

        try {
            data.put("body", new com.google.gson.Gson().toJson(param));
        } catch (Exception e) {
            data.put("body", param.toString());
        }

        String sign = Md5Sign.getSign(data, devSecret);
        data.put("sign", sign);
        return data;
    }

    /**
     * GET 请求
     * @param path 请求路径
     * @param param 请求参数
     * @return 响应结果
     */
    public String getUrl(String path, Map<String, Object> param) {
        Map<String, String> data = genParam(param);
        String url = buildUrl(BASE_URL + path, data);
        return HttpRequest.get(url);
    }

    /**
     * POST 请求
     * @param path 请求路径
     * @param param 请求参数
     * @return 响应结果
     */
    public String postUrl(String path, Map<String, Object> param) {
        Map<String, String> data = genParam(param);
        String url = BASE_URL + path;
        return HttpRequest.post(url, data);
    }

    /**
     * 检测 sign 是否正确
     * @param param 包含签名的参数
     * @return 签名是否正确
     */
    public boolean checkSign(Map<String, String> param) {
        if (!param.containsKey("sign")) {
            return false;
        }
        return Md5Sign.isSignCorrect(param, devSecret, param.get("sign"));
    }

    // ********************** 订单相关接口 ********************** //

    /**
     * 创建订单
     * */
    public String createOrder(Map<String, Object> param) {
        String path = "/open/order/createOrder";
        return postUrl(path, param);
    }

    /**
     * 获取订单详情
     * */
    public String getOrderInfo(Map<String, Object> param) {
        String path = "/open/order/getOrderInfo";
        return getUrl(path, param);
    }

    /**
     * 获取订单进程
     * */
    public String getOrderLog(Map<String, Object> param) {
        String path = "/open/order/getOrderLog";
        return getUrl(path, param);
    }

    /**
     * 计算配送费
     * */
    public String getFee(Map<String, Object> param) {
        String path = "/open/order/getFee";
        return getUrl(path, param);
    }

    /**
     * 获取订单配送员坐标
     * */
    public String getCourierTag(Map<String, Object> param) {
        String path = "/open/order/getCourierTag";
        return getUrl(path, param);
    }

    /**
     * 撤销订单
     * */
    public String cancelOrder(Map<String, Object> param) {
        String path = "/open/order/cancelOrder";
        return postUrl(path, param);
    }

    /**
     * 配送出餐
     * */
    public String commentOrder(Map<String, Object> param) {
        String path = "/open/order/commentOrder";
        return postUrl(path, param);
    }

    public String getMerchantCalc(Map<String, Object> param) {
        String path = "/open/order/getFee";
        return postUrl(path, param);
    }


    // ********************** 团队相关接口 ********************** //

    public String mealOutOrder() {
        String path = "/open/team/mealOutOrder";
        return getUrl(path, new HashMap<>());
    }

    // ********************** 商户相关接口 ********************** //

    public String getMerchants() {
        String path = "/open/merchant/getMerchants";
        return getUrl(path, new HashMap<>());
    }

    // ********************** 配送员相关接口 ********************** //

    public String getCouriers() {
        String path = "/open/courier/getCouriers";
        return getUrl(path, new HashMap<>());
    }

    // 辅助方法：构建 URL
    private String buildUrl(String baseUrl, Map<String, String> params) {
        StringBuilder url = new StringBuilder(baseUrl);
        if (!params.isEmpty()) {
            url.append("?");
            for (Map.Entry<String, String> entry : params.entrySet()) {
                if (url.charAt(url.length() - 1) != '?') {
                    url.append("&");
                }
                try {
                    url.append(URLEncoder.encode(entry.getKey(), "UTF-8"))
                       .append("=")
                       .append(URLEncoder.encode(entry.getValue(), "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return url.toString();
    }
}
