package com.ruoyi.dec.util;

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

public class SmsSendDemo {

    private  static final String INF_URL = "http://39.105.175.123:9088/mxt/send";
    private final static String username = "sdhgjk";
    private final static String password = "xiao123QWE";
    private final static String epid = "302352";


    public static String SmsSendMap (Map<String,Object> ma)throws Exception{
        String message = ma.get("duanxingnr")+"";
        String linkid = "";// 商户唯一标示 20 位长度
        String subcode = "";//
        Map<String, String> pmap = new HashMap<String, String>();
        pmap.put("username", username);
        pmap.put("password", password);
        pmap.put("phone", ma.get("MOBILE_NO")+"");
        pmap.put("message", URLEncoder.encode(message, "UTF-8"));
        pmap.put("epid", epid);
        pmap.put("linkid", linkid);
        pmap.put("subcode", subcode);
        String pstr = "";
        if (pmap != null && pmap.size() > 0) {
            for (Map.Entry<String, String> entry : pmap.entrySet()) {
                pstr += "&" + entry.getKey() + "=" + entry.getValue();
            }
            pstr = pstr.substring(1);
        }
        sendGet(INF_URL + "?" + pstr);
        return "";
    }


    public static String sendGet(String url) {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        BufferedReader in = null;
        try {
            HttpGet get = new HttpGet(url);
            CloseableHttpResponse httpResponse = null;
            httpResponse = httpClient.execute(get);
            try {
                HttpEntity entity = httpResponse.getEntity();
                if (null != entity) {
                    String tempStr = "";
                    in = new BufferedReader(new InputStreamReader(entity.getContent()));
                    StringBuffer content = new StringBuffer();
                    while ((tempStr = in.readLine()) != null) {
                        content.append(tempStr);
                    }
                    return content.toString();
                }
            } finally {
                httpResponse.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
                if (httpClient != null) {
                    httpClient.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return "";
    }
}
