package com.ruoyi.dec.util;


import java.io.UnsupportedEncodingException;
import java.util.*;
import java.util.UUID;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.sf.csim.express.service.CallExpressServiceTools;
import com.sf.csim.express.service.HttpClientUtil;
import com.sf.csim.express.service.IServiceCodeStandard;
import com.sf.csim.express.service.code.ExpressServiceCodeEnum;
import com.sf.csim.express.service.code.HZTServiceCodeEnum;

public class CallExpressNewAPIService {

	/**丰桥新沙箱测试顾客编码  Yg4Zf06w_sxZs3A5D
                      校验码  3Xdk1jqeG1Xod9nUXus8Op7DNOkchTnw
    **/
	private static final String CLIENT_CODE = "HHJKKSOYWO73";  //此处替换为您在丰桥平台获取的顾客编码
    //private static String CHECK_WORD = "QHUBAcLfegBIBKMGDINjGpWlXVOpn7gw";//生产校验码
	private static String CHECK_WORD = "1guRsjyhklozyS2WnaNyc9xeVkjqXVbD";//沙箱校验码

	//沙箱环境的地址 -PRO
	 	private static String CALL_URL_BOX = "https://sfapi-sbox.sf-express.com/std/service";
 	//生产环境的地址 -PRO
    //private static String CALL_URL_BOX = "https://bspgw.sf-express.com/std/service";



	//订单取消接口
	public static String DingDanQX(String order_sn) throws UnsupportedEncodingException {
		IServiceCodeStandard standardService = ExpressServiceCodeEnum.EXP_RECE_UPDATE_ORDER; //
		CallExpressServiceTools tools=CallExpressServiceTools.getInstance();
		Map<String, String> params = new HashMap<String, String>();
		String timeStamp = String.valueOf(System.currentTimeMillis());

		Map di2=new HashMap();
		di2.put("dealType","2");
		di2.put("orderId",order_sn);
		params.put("partnerID", CLIENT_CODE);  // 顾客编码 ，对应丰桥上获取的clientCode
		params.put("requestID", UUID.randomUUID().toString().replace("-", ""));
		params.put("serviceCode",standardService.getCode());// 接口服务码
		params.put("timestamp", timeStamp);
	//	params.put("msgData", JSON.toJSONString(di2).toString());
	//	params.put("msgDigest", tools.getMsgDigest( JSON.toJSONString(di2).toString(),timeStamp,CHECK_WORD));
		String result = HttpClientUtil.post(CALL_URL_BOX, params);
		System.out.println("取消订单返回结果：" +result);
		return result;
	}


	//订单路由查询
	public static String DingDanCX(String order_sn) throws UnsupportedEncodingException {
		IServiceCodeStandard standardService = ExpressServiceCodeEnum.EXP_RECE_SEARCH_ROUTES; //
		CallExpressServiceTools tools=CallExpressServiceTools.getInstance();
		Map<String, String> params = new HashMap<String, String>();
		String timeStamp = String.valueOf(System.currentTimeMillis());

		Map di2=new HashMap();
		di2.put("language","0");
		di2.put("trackingType","2");
		di2.put("trackingNumber",order_sn);
		di2.put("methodType","1");
    //    JSON.toJSONString(di2);
		params.put("partnerID", CLIENT_CODE);  // 顾客编码 ，对应丰桥上获取的clientCode
		params.put("requestID", UUID.randomUUID().toString().replace("-", ""));
		params.put("serviceCode",standardService.getCode());// 接口服务码
		params.put("timestamp", timeStamp);
		params.put("msgData", JSON.toJSONString(di2).toString());
		params.put("msgDigest", tools.getMsgDigest( JSON.toJSONString(di2).toString(),timeStamp,CHECK_WORD));
		String result = HttpClientUtil.post(CALL_URL_BOX, params);
		System.out.println("路由查询返回结果：" +result);
		return result;
	}

    // 订单生成接口
	public static String  DingDanShengCheng (Map di2 )throws UnsupportedEncodingException {
		IServiceCodeStandard standardService = ExpressServiceCodeEnum.EXP_RECE_CREATE_ORDER; //下订单
		CallExpressServiceTools tools=CallExpressServiceTools.getInstance();
		Map<String, String> params = new HashMap<String, String>();
		String timeStamp = String.valueOf(System.currentTimeMillis());
		params.put("partnerID", CLIENT_CODE);  // 顾客编码 ，对应丰桥上获取的clientCode
		params.put("requestID", UUID.randomUUID().toString().replace("-", ""));
		params.put("serviceCode",standardService.getCode());// 接口服务码
		params.put("timestamp", timeStamp);
		params.put("msgData", JSON.toJSONString(di2).toString());
		params.put("msgDigest", tools.getMsgDigest( JSON.toJSONString(di2).toString(),timeStamp,CHECK_WORD));
		String result = HttpClientUtil.post(CALL_URL_BOX, params);
		System.out.println("订单生成返回结果：" +result);
		return result;
	}

	//切换生产环境地址和沙箱环境URL 0是沙箱环境  1是正式环境
	public static void setCALL_URL_BOX(String flag){

        System.err.println("-------------------"+flag);
		if ("0".equals(flag)){
			CHECK_WORD = "1guRsjyhklozyS2WnaNyc9xeVkjqXVbD";
			CALL_URL_BOX = "https://sfapi-sbox.sf-express.com/std/service";
		}
//        else{
//			CHECK_WORD = "QHUBAcLfegBIBKMGDINjGpWlXVOpn7gw";//生产校验码
//			CALL_URL_BOX = "https://bspgw.sf-express.com/std/service";
//		}
	}
}
