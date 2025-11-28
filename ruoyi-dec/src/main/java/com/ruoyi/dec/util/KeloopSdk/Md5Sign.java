package com.ruoyi.dec.util.KeloopSdk;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

/**
 * 签名类
 */
class Md5Sign {
    /**
     * 获取签名
     * @param param 签名参数数组
     * @param accessSec 加密的key
     * @return 生产的签名
     */
    public static String getSign(Map<String, String> param, String accessSec) {
        if (param == null || param.isEmpty() || accessSec == null || accessSec.isEmpty()) {
            return null;
        }

        // 除去待签名参数数组中的空值和签名参数
        Map<String, String> filteredParam = paraFilter(param);
        Map<String, String> sortedParam = argSort(filteredParam);
        String str = createLinkstring(sortedParam);
        return md5Verify(str, accessSec);
    }

    /**
     * 判断签名是否正确
     * @param paramm 参数
     * @param encKey 密钥
     * @param sign 签名
     * @return 签名是否正确
     */
    public static boolean isSignCorrect(Map<String, String> paramm, String encKey, String sign) {
        if (sign == null || sign.isEmpty()) {
            return false;
        } else {
            String prestr = getSign(paramm, encKey);
            return prestr != null && prestr.equals(sign);
        }
    }

    /**
     * 除去数组中的空值和签名参数
     * @param param 签名参数组
     * @return 获取去掉空值与签名参数后的新签名参数组
     */
    private static Map<String, String> paraFilter(Map<String, String> param) {
        Map<String, String> paramFilter = new HashMap<>();
        for (Map.Entry<String, String> entry : param.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            // 去掉 '',null,保留数字0
            if ("sign".equals(key) || "sign_type".equals(key) || "key".equals(key) ||
                (value == null || value.isEmpty() && !isNumeric(value))) {
                continue;
            }
            paramFilter.put(key, value);
        }
        return paramFilter;
    }

    /**
     * 对数组排序
     * @param param 排序前的数组
     * @return 排序后的数组
     */
    private static Map<String, String> argSort(Map<String, String> param) {
        List<Map.Entry<String, String>> list = new ArrayList<>(param.entrySet());
        list.sort(Map.Entry.comparingByKey());

        Map<String, String> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }

    /**
     * 把数组所有元素，按照"参数=参数值"的模式用"&"字符拼接成字符串
     * @param param 需要拼接的数组
     * @return 拼接完成以后的字符串
     */
    private static String createLinkstring(Map<String, String> param) {
        StringBuilder arg = new StringBuilder();
        for (Map.Entry<String, String> entry : param.entrySet()) {
            if (arg.length() > 0) {
                arg.append("&");
            }
            arg.append(entry.getKey())
               .append("=")
               .append(entry.getValue());
        }
        return arg.toString();
    }

    /**
     * 生成签名
     * @param prestr 需要签名的字符串
     * @param sec 身份认证密钥(access_sec)
     * @return 签名结果
     */
    public static String md5Verify(String prestr, String sec) {
        String input = prestr+sec;
        try {
            // 创建MD5哈希计算器
            MessageDigest md = MessageDigest.getInstance("MD5");

            // 计算哈希
            byte[] hashBytes = md.digest(input.getBytes(StandardCharsets.UTF_8));

            // 将字节数组转换为十六进制字符串
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }

    // 辅助方法：将字节数组转换为十六进制字符串
    private static String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    // 辅助方法：检查字符串是否为数字
    private static boolean isNumeric(String str) {
        if (str == null) {
            return false;
        }
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

