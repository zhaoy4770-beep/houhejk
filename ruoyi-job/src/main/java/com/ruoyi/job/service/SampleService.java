package com.ruoyi.job.service;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.dec.domain.DecMallOrder;
import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;
import com.ruoyi.dec.mapper.DecMallOrderMapper;
import com.ruoyi.dec.mapper.DecPrescriptionDetailMapper;
import com.ruoyi.dec.util.CallExpressNewAPIService;
import com.ruoyi.dec.util.LogisticsInterfaceBuilder;
import com.ruoyi.dec.util.OrderApiUtils;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import java.util.*;
import javax.annotation.Resource;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * XxlJob开发示例（Bean模式）
 * <p>
 * 开发步骤：
 * 1、任务开发：在Spring Bean实例中，开发Job方法；
 * 2、注解配置：为Job方法添加注解 "@XxlJob(value="自定义jobhandler名称", init = "JobHandler初始化方法", destroy = "JobHandler销毁方法")"，注解value值对应的是调度中心新建任务的JobHandler属性的值。
 * 3、执行日志：需要通过 "XxlJobHelper.log" 打印执行日志；
 * 4、任务结果：默认任务结果为 "成功" 状态，不需要主动设置；如有诉求，比如设置任务结果为失败，可以通过 "XxlJobHelper.handleFail/handleSuccess" 自主设置任务结果；
 *
 * @author xuxueli 2019-12-11 21:52:51
 */
@Slf4j
@Service
@Component
public class SampleService {

    @Resource
    private  DecPrescriptionDetailMapper prescriptionDetailMapper;
    @Resource
    private  DecMallOrderMapper decMallOrderMapper;

    /**
     * 1、简单任务示例（Bean模式）
     */
    @XxlJob("demoJobHandler")
    public void demoJobHandler(String flag) throws Exception {

            try {
                Map<String,Object> mapse=new HashMap<>();
                List<Map<String,Object>>  limap= prescriptionDetailMapper.seladdresspeis(mapse);
                // 遍历 List<Map<String, Object>>
                for (Map<String, Object> mapli : limap) {
                    // 构建主体报文
                    Map<String, Object> logisticsInterface = LogisticsInterfaceBuilder.buildLogisticsInterface(mapli);
                    // 打印调试信息
                    // 将logisticsInterface转换为JSON字符串
                    ObjectMapper mapper = new ObjectMapper();
                    String logisticsInterfaceJson = mapper.writeValueAsString(logisticsInterface);
                    // 发送请求
                  //  System.out.println("+========"+logisticsInterfaceJson);
                    String response = OrderApiUtils.sendTestOrderRequest("["+logisticsInterfaceJson+"]","020003");
                    System.out.println("接口响应: ====" + response);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

        System.err.println("--------------------------------------------------");
        XxlJobHelper.log("XXL-JOB, Hello World.");

        }




}
