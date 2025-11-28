package com.ruoyi.dec.util.sf.client;

import com.alibaba.fastjson.JSONObject;
import com.ruoyi.dec.util.sf.domain.Resp;
import com.ruoyi.dec.util.sf.util.HttpUtils;
import com.ruoyi.dec.util.sf.util.ShaUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * Class Description
 *
 * @author zhangqian
 * @date 2023/5/19
 */
public class MrdsClientV2 {

    private static final Logger logger = LoggerFactory.getLogger(MrdsClientV2.class);

    private final String hospitalCode;

    private final String secretKey;

    private final String mrdsHost;

    public MrdsClientV2(String mrdsHost, String hospitalCode, String secretKey) {
        this.mrdsHost = mrdsHost;
        this.hospitalCode = hospitalCode;
        this.secretKey = secretKey;
    }

//    public Resp createOrder(CreateOrderDTO createOrderDTO) throws IOException {
//        String url = mrdsHost + ConstantV2.URI_CREATE_ORDER;
//        return requestMrdsServer(url, createOrderDTO);
//    }
//
//    public Resp preOrder(PreOrderDTO preOrderDTO) throws IOException {
//        Long timestamp = System.currentTimeMillis();
//
//        String aa = JSONObject.toJSONString(preOrderDTO) + secretKey + timestamp;
//        System.out.println(aa);
//
//        String toVerifyText = URLEncoder.encode(aa, "UTF-8");
//        System.out.println(toVerifyText);
//
//        String sign = ShaUtils.sha512(toVerifyText);
//
//        String uri = mrdsHost + Constant.URI_PRE_ORDER;
//
//        Map<String, Object> headers = new HashMap<>();
//        headers.put("sign", sign);
//        headers.put("hospitalCode", hospitalCode);
//        headers.put("timestamp", timestamp);
//
//        String response = HttpUtils.postWithJson(uri, preOrderDTO,headers);
//
//        if (StringUtils.isEmpty(response)) {
//            return Resp.fail("请求MRDS服务器失败");
//        }
//
//        return JSONObject.parseObject(response, Resp.class);
//    }


    public Resp requestMrdsServer(String url, Object params) {

        long timestamp = System.currentTimeMillis();

        String toVerifyText = JSONObject.toJSONString(params) + secretKey + timestamp;
        System.out.println(toVerifyText);

        String sign = ShaUtils.sha512(toVerifyText);

        Map<String, Object> headers = new HashMap<>();
        headers.put("sign", sign);
        headers.put("hospitalCode", hospitalCode);
        headers.put("timestamp", timestamp);

        String response = HttpUtils.postWithJson(url, params, headers);

        if (StringUtils.isEmpty(response)) {
            return Resp.fail("请求MRDS服务器失败");
        }

        return JSONObject.parseObject(response, Resp.class);
    }

}
