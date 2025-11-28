package com.ruoyi.dec.util;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.ssl.SSLContextBuilder;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLContext;
import java.nio.charset.StandardCharsets;

import java.security.Security;
import java.text.SimpleDateFormat;
import java.util.*;


/**
 * 订单接口工具类
 */
public class OrderApiUtils {



    public static void main(String[] args) {
        try {
            // 构造业务数据（直接使用单行JSON）
            String logisticsJson = "[\n" +
                "  {\n" +
                "    \"createdTime\": \"2020-10-20 10:00:00\",\n" +
                "    \"ecommerceUserId\": \"xyd\",\n" +
                "    \"senderNo\": \"90000009515594\",\n" +
                "    \"logisticsOrderNo\": \"LP00086773322982\",\n" +
                "    \"batchNo\": \"1\",\n" +
                "    \"waybillNo\": \"9891787223649\",\n" +
                "    \"oneBillFlag\": \"0\",\n" +
                "    \"oneBillNum\": \"1\",\n" +
                "    \"submailNo\": \"12345678\",\n" +
                "    \"oneBillFeeType\": \"1\",\n" +
                "    \"contentsAttribute\": \"1\",\n" +
                "    \"productType\": \"1\",\n" +
                "    \"bizProductNo\": \"1\",\n" +
                "    \"weight\": \"20\",\n" +
                "    \"volume\": \"12.3\",\n" +
                "    \"length\": \"23\",\n" +
                "    \"width\": \"2\",\n" +
                "    \"height\": \"12\",\n" +
                "    \"postageTotal\": \"123\",\n" +
                "    \"pickupNotes\": \"无\",\n" +
                "    \"insuranceFlag\": \"1\",\n" +
                "    \"insuranceAmount\": \"21\",\n" +
                "    \"insurancePremiumAmount\": \"12\",\n" +
                "    \"deliverType\": \"2\",\n" +
                "    \"deliverPreDate\": \"2020-10-12 00:00:00\",\n" +
                "    \"deliverPreEndDate\": \"2021-10-12 10:00:00\",\n" +
                "    \"pickupType\": \"1\",\n" +
                "    \"pickupPreBeginTime\": \"2020-10-12 00:00:00\",\n" +
                "    \"pickupPreEndTime\": \"2021-10-12 10:00:00\",\n" +
                "    \"paymentMode\": \"1\",\n" +
                "    \"codFlag\": \"1\",\n" +
                "    \"codAmount\": \"\",\n" +
                "    \"receiptFlag\": \"1\",\n" +
                "    \"receiptWaybillNo\": \"\",\n" +
                "    \"electronicPreferentialNo\": \"\",\n" +
                "    \"electronicPreferentialAmount\": \"\",\n" +
                "    \"valuableFlag\": \"0\",\n" +
                "    \"senderSafetyCode\": \"\",\n" +
                "    \"receiverSafetyCode\": \"\",\n" +
                "    \"note\": \"\",\n" +
                "    \"projectId\": \"\",\n" +
                "    \"teanIncrementFlag\": \"0\",\n" +
                "    \"returnMobile\": \"\",\n" +
                "    \"sender\": {\n" +
                "      \"name\": \"张三\",\n" +
                "      \"postCode\": \"322000\",\n" +
                "      \"phone\": \"18178977225\",\n" +
                "      \"mobile\": \"18178977225\",\n" +
                "      \"prov\": \"江西省\",\n" +
                "      \"city\": \"南昌市\",\n" +
                "      \"county\": \"昌北区\",\n" +
                "      \"address\": \"稠义路1号金汇化纤8楼左边大门\"\n" +
                "    },\n" +
                "    \"pickup\": {\n" +
                "      \"name\": \"张三\",\n" +
                "      \"postCode\": \"322000\",\n" +
                "      \"phone\": \"18178977225\",\n" +
                "      \"mobile\": \"18178977225\",\n" +
                "      \"prov\": \"江西省\",\n" +
                "      \"city\": \"南昌市\",\n" +
                "      \"county\": \"昌北区\",\n" +
                "      \"address\": \"稠义路1号金汇化纤8楼左边大门\"\n" +
                "    },\n" +
                "    \"receiver\": {\n" +
                "      \"name\": \"张三\",\n" +
                "      \"postCode\": \"322000\",\n" +
                "      \"phone\": \"18178977225\",\n" +
                "      \"mobile\": \"18178977225\",\n" +
                "      \"prov\": \"江西省\",\n" +
                "      \"city\": \"南昌市\",\n" +
                "      \"county\": \"昌北区\",\n" +
                "      \"address\": \"稠义路1号金汇化纤8楼左边大门\"\n" +
                "    },\n" +
                "    \"cargos\": [\n" +
                "      {\n" +
                "        \"cargoName\": \"文件\",\n" +
                "        \"cargoCategory\": \"\",\n" +
                "        \"cargoQuantity\": \"\",\n" +
                "        \"cargoValue\": \"\",\n" +
                "        \"cargoWeight\": \"\",\n" +                "        \"cargoMailNo\": \"\",\n" +
                "        \"orderNo\": \"\",\n" +
                "        \"length\": \"\",\n" +
                "        \"width\": \"\",\n" +
                "        \"high\": \"\"\n" +
                "      }\n" +
                "    ]\n" +
                "  }\n" +
                "]"; // 你的完整JSON

            // 发送请求
            String response = OrderApiUtils.sendTestOrderRequest(logisticsJson,"030001");
           // System.out.println("接口响应: " + response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    static {
        Security.addProvider(new BouncyCastleProvider()); // 添加BouncyCastle支持
    }

    /**
     * 发送订单接口请求（测试环境）
     */
    public static String sendTestOrderRequest(String logisticsInterface,String  apiCode) throws Exception {
        // 协议客户信息
        String senderNo = "1100214731640";
        String authorization = "Uuw5F9JPyorKs2mc";
        String sk = "SkNmTThKRGxEQ0Zvckl1Sw=="; // 新密钥

        // 加密逻辑
        String dataToEncrypt = logisticsInterface + sk; // 明文拼接
        String encryptedData = sm4Encrypt(dataToEncrypt, sk);

        // 请求参数
        List<NameValuePair> params = new ArrayList<>();
        params.add(new BasicNameValuePair("apiCode", apiCode));
        params.add(new BasicNameValuePair("senderNo", senderNo));
        params.add(new BasicNameValuePair("authorization", authorization));
        params.add(new BasicNameValuePair("timeStamp", getCurrentTime()));
        params.add(new BasicNameValuePair("logitcsInterface", "|$4|"+encryptedData));

        // 发送请求到测试环境地址
        return sendPostRequest("http://179.120.120.219:7777/amp-prod-api/f/amp/api/test", params);
    }

    /**
     * SM4加密（ECB模式 + PKCS7填充）
     */
    private static String sm4Encrypt(String data, String base64Key) throws Exception {
        // Base64解码密钥
        byte[] keyBytes = Base64.getDecoder().decode(base64Key);
        if (keyBytes.length != 16) {
            throw new IllegalArgumentException("SM4密钥长度必须为16字节，当前长度: " + keyBytes.length);
        }

        // 初始化加密器
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "SM4");
        Cipher cipher = Cipher.getInstance("SM4/ECB/PKCS7Padding", "BC");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        // 加密并Base64编码
        byte[] encrypted = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encrypted);
    }

    /**
     * 创建绕过SSL验证的HttpClient
     */
    private static CloseableHttpClient createInsecureHttpClient() throws Exception {
        SSLContext sslContext = new SSLContextBuilder()
            .loadTrustMaterial(null, (chain, authType) -> true) // 信任所有证书
            .build();

        return HttpClients.custom()
            .setSSLHostnameVerifier(NoopHostnameVerifier.INSTANCE)
            .setSSLSocketFactory(new SSLConnectionSocketFactory(sslContext))
            .build();
    }

    /**
     * 发送POST请求（绕过SSL）
     */
    private static String sendPostRequest(String url, List<NameValuePair> params) throws Exception {
        try (CloseableHttpClient httpClient = createInsecureHttpClient()) {
            HttpPost httpPost = new HttpPost(url);
            httpPost.setEntity(new UrlEncodedFormEntity(params, StandardCharsets.UTF_8));

            // 打印请求参数（调试用）
            System.out.println("[调试] 请求参数: " + params);

            try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
                // 读取响应
                Scanner scanner = new Scanner(response.getEntity().getContent(), StandardCharsets.UTF_8.name());
                String responseBody = scanner.useDelimiter("\\A").next();
                scanner.close();
                return responseBody;
            }
        }
    }

    /**
     * 生成时间戳
     */
    private static String getCurrentTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

}
