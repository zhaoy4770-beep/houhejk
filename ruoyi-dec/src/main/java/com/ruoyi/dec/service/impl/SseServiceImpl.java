package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.sql.SqlUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionDetailVo;
import com.ruoyi.dec.mapper.DecPrescriptionDetailMapper;
import com.ruoyi.dec.service.ISseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.*;

/**
 * sse
 * @author
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class SseServiceImpl  implements ISseService {

    // 线程池配置
    private static final int CORE_POOL_SIZE = 5;
    private static final int MAX_POOL_SIZE = 10;
    private static final int QUEUE_CAPACITY = 100;
    private final Executor asyncExecutor = new ThreadPoolExecutor(
        CORE_POOL_SIZE,
        MAX_POOL_SIZE,
        60L, TimeUnit.SECONDS,
        new ArrayBlockingQueue<>(QUEUE_CAPACITY),
        new ThreadPoolExecutor.CallerRunsPolicy()
    );

    private final Map<String, SseEmitter> emitters = new ConcurrentHashMap<>();

    private final DecPrescriptionDetailMapper decPrescriptionDetailMapper;

    @Value("${ding.ddUrl}")
    private String ddUrl;

    //中医院
    private final static String ZY_Receive_Source = "49409956437082811A2101";
    private final static String ZY_Receive_Source_Name = "金乡县中医医院";
    private final static String ZY_AccessToken = "a1ba7c8857eedb59d318d4d762f3fc47f1be14f8244d560e29fbe6783b9f1a74";

    //人民医院
    private final static String RM_Receive_Source = "jxrmyy";
    private final static String RM_Receive_Source_Name = "金乡县人民医院";
    private final static String RM_AccessToken = "58606ef4cfaffd5d2c66d5ee4f3105163c7b3fb68aef4a1307d8d6988acbd98b";


    @Override
    public SseEmitter subscribe() {
        // 设置超时时间为30分钟
        long timeoutMs = 30 * 60 * 1000L;
        SseEmitter emitter = new SseEmitter(timeoutMs);
        String emitterId = UUID.randomUUID().toString();
        emitters.put(emitterId, emitter);

        // 清理逻辑
        emitter.onCompletion(() -> emitters.remove(emitterId));
        emitter.onTimeout(() -> {
            emitters.remove(emitterId);
            emitter.complete();
        });
        return emitter;
    }

    /**
     * 发送通知（入口方法）
     */
    @Override
    public void sendNotification(DecPrescriptionDetail detail) {
        try {
            // 2. 异步执行所有通知任务
            CompletableFuture.allOf(
                CompletableFuture.runAsync(() -> sendDingTalkMessageAsync(detail), asyncExecutor)
//                ,CompletableFuture.runAsync(() -> sendSseNotification(detail), asyncExecutor)
            ).exceptionally(e -> {
                log.error("通知发送失败: {}", e.getMessage());
                return null;
            });
        } catch (Exception e) {
            log.error("通知处理异常: {}", e.getMessage());
            throw new ServiceException("通知处理失败");
        }
    }

    /**
     * 准备处方详情数据
     */
    private DecPrescriptionDetail preparePrescriptionDetail(Map<String, Object> baseInfo) {
        DecPrescriptionDetail detail = new DecPrescriptionDetail();
        BeanUtil.fillBeanWithMap(baseInfo, detail, true);

        // 非人民医院重新计算代煎费
        if (!RM_Receive_Source.equals(detail.getHospitalCode())) {
            detail.setDecoctMoney(detail.getDecoctMoney().multiply(new BigDecimal(detail.getPairs())));
        }
        return detail;
    }
    /**
     * 异步发送钉钉通知
     */
    private void sendDingTalkMessageAsync(DecPrescriptionDetail detail) {
        try {
            String content = buildNotificationContent(detail);
            sendDingTalkMessage("金乡共享中药房处方提醒", content, detail.getHospitalCode());
            // 只更新 isSending 字段
            decPrescriptionDetailMapper.update(
                null,
                new UpdateWrapper<DecPrescriptionDetail>()
                    .set("is_sending", "1")
                    .eq("id", detail.getId())
            );
        } catch (Exception e) {
            log.error("钉钉通知失败: {}", e.getMessage());
        }
    }

    private void sendSseNotification(DecPrescriptionDetail detail) {
        if (emitters.isEmpty()) {
            return;
        }

        emitters.forEach((id, emitter) -> {
            CompletableFuture.runAsync(() -> {
                try {
                    Map<String, String> data = new HashMap<>();
                    data.put("prescriptionNo", detail.getPrescriptionNo());
                    emitter.send(SseEmitter.event()
                        .name("prescriptionReceived")
                        .data(data));
                } catch (Exception e) {
                    emitters.remove(id);
                    emitter.completeWithError(e);
                }
            });
        });
    }
//    @Override
//    public void sendNotification(Map<String, Object> baseInfo) {
//        DecPrescriptionDetail decPrescriptionDetail = new DecPrescriptionDetail();
//        BeanUtil.fillBeanWithMap(baseInfo, decPrescriptionDetail, true);
//        // 非人民医院重新计算代煎费
//        if(!decPrescriptionDetail.getHospitalCode().equals(RM_Receive_Source)){
//            decPrescriptionDetail.setDecoctMoney(decPrescriptionDetail.getDecoctMoney().multiply(new BigDecimal(decPrescriptionDetail.getPairs())));
//        }
//
//        try {
//            sendMessage(decPrescriptionDetail);
//        }catch (Exception e){
//            log.error("钉钉通知发送失败，失败原因[{}] ",e.getMessage());
//        }
//
//        if (emitters.isEmpty()) {
//            return;
//        }
//
//        emitters.forEach((id, emitter) -> {
//            CompletableFuture.runAsync(() -> {
//                try {
//                    Map<String, String> data = new HashMap<>();
//                    data.put("prescriptionNo", decPrescriptionDetail.getPrescriptionNo());
//                    emitter.send(SseEmitter.event()
//                        .name("prescriptionReceived")
//                        .data(data));
//                } catch (Exception e) {
//                    emitters.remove(id);
//                    emitter.completeWithError(e);
//                }
//            });
//        });
//
//    }

    public void sendMessage(DecPrescriptionDetail decPrescriptionDetail) {
        sendDingTalkMessage("金乡共享中药房处方提醒",buildNotificationContent(decPrescriptionDetail),decPrescriptionDetail.getHospitalCode());
    }

    public String buildNotificationContent(DecPrescriptionDetail detail1){
//        List<DecPrescriptionDetailVo> detailVoList = decPrescriptionDetailMapper.selectVoList(new LambdaQueryWrapper<DecPrescriptionDetail>()
//            .eq(DecPrescriptionDetail::getHospitalCode,detail1.getHospitalCode())
//            .likeRight(DecPrescriptionDetail::getPrescriptionTime, LocalDate.now().toString()));
        String dateTime = localDate(detail1.getPrescriptionTime());
        return "## 金乡共享中药房处方提醒  \n \n" +
            "## 今日第"+detail1.getTodayNum()+"单  \n \n" +
            "**开方时间**: " + dateTime + " \n \n" +
            "**处方编号**: " + detail1.getPrescriptionNo() + " \n \n" +
            "**患者信息**: " + detail1.getPatientName() +" _ "+ (StringUtils.equals(detail1.getPatientSex(),"0") ? "男" : "女" ) +" _ "+ detail1.getPatientAge() +" \n \n" +
            "**医院名称**: " + detail1.getHospitalName() + " \n \n" +
            "**科室名称**: " + detail1.getDeptName() + " \n \n" +
            "**医生名称**: " + detail1.getDoctorName() + " \n \n" +
            "**处方总金额**: " + detail1.getTotalAmount().setScale(2, RoundingMode.HALF_UP) + "元 \n \n" +
            "**处方付数**: " + detail1.getPairs() + " \n \n" +
            "**是否代煎**: " + (StringUtils.equals(detail1.getIsdaijian(),"1") ? "代煎" : "不代煎" ) + " \n \n" +
            (StringUtils.equals(detail1.getIsdaijian(),"1") ?
                "**代煎费**: " + detail1.getDecoctMoney() + "元 \n \n":"") +
            "\n"+
            "**有新的处方，请及时处理**  ";
    }

    private String localDate(Date date){
        LocalDateTime localDateTime = date.toInstant()
            .atZone(ZoneId.systemDefault())
            .toLocalDateTime();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String dateTime = localDateTime.format(formatter);
        return dateTime;
    }
    /**
     * 每日提醒
     * */
    @Scheduled(cron = "0 56 23 * * ?", zone = "GMT+8")
    @Override
    public void sendMessageCrudDay() {
        sendHospitalMessage("DAY",null);
//        sendHospitalMessage("DAY",RM_Receive_Source);
//        sendHospitalMessage("DAY",ZY_Receive_Source);
//        sendDoctorMessage("DAY");
    }

    /**
     * 每周提醒
     * */
    @Scheduled(cron = "0 57 23 ? * SUN", zone = "GMT+8")
    @Override
    public void sendMessageCrudWeek() {
        sendHospitalMessage("WEEK",null);
//        sendHospitalMessage("WEEK",RM_Receive_Source);
//        sendHospitalMessage("WEEK",ZY_Receive_Source);
//        sendDoctorMessage("WEEK");
    }

    /**
     * 每月提醒
     * */
    @Scheduled(cron = "0 58 23 L * ?", zone = "GMT+8")
    @Override
    public void sendMessageCrudMonth() {
        sendHospitalMessage("MONTH",null);
//        sendHospitalMessage("MONTH",RM_Receive_Source);
//        sendHospitalMessage("MONTH",ZY_Receive_Source);
//        sendDoctorMessage("MONTH");
    }

    /**
     * 每年提醒
     * */
    @Scheduled(cron = "0 59 23 31 12 ?", zone = "GMT+8")
    @Override
    public void sendMessageCrudYear() {
        sendHospitalMessage("YEAR",null);
//        sendHospitalMessage("YEAR",RM_Receive_Source);
//        sendHospitalMessage("YEAR",ZY_Receive_Source);
//        sendDoctorMessage("YEAR");
    }

//    @Scheduled(cron = "10 59 23 * * ?", zone = "GMT+8")
    @Override
    public void sendRefundMessageCrudDay() {
        sendRefundHospitalMessage("DAY",null);
    }

//    @Scheduled(cron = "10 59 23 ? * SUN", zone = "GMT+8")
    @Override
    public void sendRefundMessageCrudMonth() {
        sendRefundHospitalMessage("WEEK",null);
    }

//    @Scheduled(cron = "10 59 23 L * ?", zone = "GMT+8")
    @Override
    public void sendRefundMessageCrudWeek() {
        sendRefundHospitalMessage("MONTH",null);
    }

//    @Scheduled(cron = "10 59 23 31 12 ?", zone = "GMT+8")
    @Override
    public void sendRefundMessageCrudYear() {
        sendRefundHospitalMessage("YEAR",null);
    }

    public void sendHospitalMessage(String type,String hospitalCode) {
        List<Map> detailVoList = decPrescriptionDetailMapper.selectDetailVoList("hospital", type,hospitalCode,null);
        String title;
        switch (type) {
            case "DAY":
                title = "今日医院开单排名  \n \n";
                break;
            case "WEEK":
                title = "本周医院开单排名  \n \n";
                break;
            case "MONTH":
                title = "本月医院开单排名  \n \n";
                break;
            case "YEAR":
                title = "本年医院开单排名  \n \n";
                break;
            default:
                title = "今日医院开单排名";
                break;
        }

        String content = "## " + title + "  \n \n";
        content += buildContent(detailVoList, "hospital");

        sendDingTalkMessage(title, content,RM_Receive_Source);
    }

    public void sendRefundHospitalMessage(String type,String hospitalCode) {
        List<Map> detailVoList = decPrescriptionDetailMapper.selectDetailVoList("hospital", type,hospitalCode,"1");
        String title;
        switch (type) {
            case "DAY":
                title = "今日医院退费排名  \n \n";
                break;
            case "WEEK":
                title = "本周医院退费排名  \n \n";
                break;
            case "MONTH":
                title = "本月医院退费排名  \n \n";
                break;
            case "YEAR":
                title = "本年医院退费排名  \n \n";
                break;
            default:
                title = "今日医院退费排名";
                break;
        }

        String content = "## " + title + "  \n \n";
        content += buildContent(detailVoList, "hospital");

        sendDingTalkMessage(title, content,RM_Receive_Source);
    }

    @Override
    public void sendDrugRepercussion(DecPrescriptionDetail prescriptionDetail,String type) {

//        List<DecPrescriptionDetailVo> detailVoList = decPrescriptionDetailMapper.selectVoList(
//            new LambdaQueryWrapper<DecPrescriptionDetail>()
//                .eq(DecPrescriptionDetail::getHospitalCode, prescriptionDetail.getHospitalCode())
//                .notIn(DecPrescriptionDetail::getCurrentStatusName, "待审核", "已审核")
//                .apply("DATE(create_time) = {0}", LocalDate.now()) // 使用数据库DATE函数
//        );
        DecPrescriptionDetail detail = decPrescriptionDetailMapper.selectById(prescriptionDetail.getId());
        String title;
        switch (type) {
            case "zh":
                title = "金乡共享中药房药房退药提醒  \n \n";
                break;
            case "rmhis":
                title = "金乡共享中药房人民医院退药提醒  \n \n";
                break;
            case "zyhis":
                title = "金乡共享中药房中医医院退药提醒  \n \n";
                break;
            default:
                title = "金乡共享中药房退药提醒";
                break;
        }
        String dateTime = localDate(new Date());
        String content = "## " + title + "  \n \n"+
            "## 今日第"+detail.getTodayNum()+"单  \n \n" +
            "**退药时间**: " + dateTime + " \n \n" +
            "**处方编号**: " + detail.getPrescriptionNo() + " \n \n" +
            "**患者信息**: " + detail.getPatientName() +" _ "+ (StringUtils.equals(detail.getPatientSex(),"0") ? "男" : "女" ) +" _ "+ detail.getPatientAge() +" \n \n" +
            "**医院名称**: " + detail.getHospitalName() + " \n \n" +
            "**科室名称**: " + detail.getDeptName() + " \n \n" +
            "**医生名称**: " + detail.getDoctorName() + " \n \n" +
            "**处方总金额**: " + detail.getTotalAmount().setScale(2, RoundingMode.HALF_UP) + "元 \n \n" +
            "**处方付数**: " + detail.getPairs() + " \n \n" +
            "**是否代煎**: " + (StringUtils.equals(detail.getIsdaijian(),"1") ? "代煎" : "不代煎" ) + " \n \n" +
            (StringUtils.equals(detail.getIsdaijian(),"1") ?
                "**代煎费**: " + detail.getDecoctMoney() + "元 \n \n":"") +
            "\n"+
            "**有新的退药，请及时处理**  ";
        sendDingTalkMessage(title, content,detail.getHospitalCode());
    }

    @Override
    public void sendNotificationLater(DecPrescriptionDetail update) {
        sendDingTalkMessage("金乡共享中药房后补代煎费提醒",buildNotificationContentLater(update),update.getHospitalCode());

    }

    public String buildNotificationContentLater(DecPrescriptionDetail detail1){
//        List<DecPrescriptionDetailVo> detailVoList = decPrescriptionDetailMapper.selectVoList(
//            new LambdaQueryWrapper<DecPrescriptionDetail>()
//                .eq(DecPrescriptionDetail::getHospitalCode, detail1.getHospitalCode())
//                .between(DecPrescriptionDetail::getPrescriptionTime,
//                    LocalDate.now().atStartOfDay(),
//                    LocalDate.now().plusDays(1).atStartOfDay())
//                .orderByAsc(DecPrescriptionDetail::getPrescriptionTime)
//        );
        String prescriptionTime = localDate(detail1.getPrescriptionTime());
        String dateTime = localDate(new Date());
//        int count = 1; // 从第1单开始计数
//        for (int i = 0; i < detailVoList.size(); i++) {
//            count++;
//            if (detailVoList.get(i) != null &&
//                StringUtils.equals(detailVoList.get(i).getPrescriptionNo(), detail1.getPrescriptionNo())) {
//                break;
//            }
//
//        }
        return "## 金乡共享中药房后补代煎费  \n \n" +
            "## 今日第"+detail1.getTodayNum()+"单  \n \n" +
            "**开方时间**: " + prescriptionTime + " \n \n" +
            "**后补时间**: " + dateTime + " \n \n" +
            "**处方编号**: " + detail1.getPrescriptionNo() + " \n \n" +
            "**患者信息**: " + detail1.getPatientName() +" _ "+ (StringUtils.equals(detail1.getPatientSex(),"0") ? "男" : "女" ) +" _ "+ detail1.getPatientAge() +" \n \n" +
            "**医院名称**: " + detail1.getHospitalName() + " \n \n" +
            "**科室名称**: " + detail1.getDeptName() + " \n \n" +
            "**医生名称**: " + detail1.getDoctorName() + " \n \n" +
            "**处方总金额**: " + detail1.getTotalAmount().setScale(2, RoundingMode.HALF_UP) + "元 \n \n" +
            "**代煎付数**: " + detail1.getDaijianPairs() + " \n \n" +
//            "**是否代煎**: " + (StringUtils.equals(detail1.getIsdaijian(),"1") ? "代煎" : "不代煎" ) + " \n \n" +
            (StringUtils.equals(detail1.getIsdaijian(),"1") ?
                "**代煎费**: " + detail1.getDecoctMoney() + "元 \n \n":"") +
            "\n"+
            "**请及时处理**  ";
    }


    public void sendDoctorMessage(String type,String hospitalCode) {
        List<Map> detailVoList = decPrescriptionDetailMapper.selectDetailVoList("doctor",type,hospitalCode,null);
        String title;
        switch (type) {
            case "DAY":
                title = "今日医院开单排名  \n \n";
                break;
            case "WEEK":
                title = "本周医院开单排名  \n \n";
                break;
            case "MONTH":
                title = "本月医院开单排名  \n \n";
                break;
            case "YEAR":
                title = "本年医院开单排名  \n \n";
                break;
            default:
                title = "今日医院开单排名";
                break;
        }

        String content = "## " + title + "  \n \n";
        content += buildContent(detailVoList,"doctor");
        sendDingTalkMessage(title, content,hospitalCode);
    }

    private String buildContent(List<Map> detailVoList,String groupName) {
        StringBuilder detail = new StringBuilder();
        for (int i = 0; i < detailVoList.size(); i++) {
            Map<String, Object> item = detailVoList.get(i);
            detail.append(" - ").append(i + 1).append("：").append(StringUtils.equals(groupName,"hospital")? item.get("hospitalName"):item.get("doctorName")).append("  \n\n ");
            detail.append("处方：");
            detail.append(item.get("billingSum")).append(" _ ").append(item.get("pairs")).append("付 _ ").append(item.get("totalAmount"));
            detail.append("元  \n ");

            // todo 代煎付数 现在取的是处方付数  后续改为处方代煎付数
            detail.append("代煎：");
            detail.append(item.get("isdaijian")).append(" _ ").append(item.get("isdaijianSum")).append("付 _ ").append(item.get("decoctMoney"));
            detail.append("元  \n ");

            detail.append("调剂：");
            detail.append(item.get("adjust")).append(" _ ").append(item.get("adjustPairs")).append("付 _ ").append(item.get("adjustMoney"));
            detail.append("元  \n ");

            detail.append("药材售价：");
            detail.append(item.get("amount"));
            detail.append("元  \n ");

//            detail.append("服务费：");
//            detail.append(item.get("serviceCharge"));
//            detail.append("元  \n\n ");

            BigDecimal amount = (BigDecimal) item.get("amount");
            if (amount == null) {
                amount = BigDecimal.ZERO;
            }
            BigDecimal price = amount.divide(new BigDecimal("1.25")).setScale(2, RoundingMode.HALF_UP);
            detail.append("药材成本：");
            detail.append(price);
            detail.append("元  \n ");
            detail.append("退费：");
            detail.append(item.get("invalidPrescriptionCount")).append(" _ ").append(item.get("invalidPairs")).append("付 _ ").append(item.get("invalidAmount"));
            detail.append("元  \n\n");
        }
        detail.append("及时处理");
        return detail.toString();
    }

    private void sendDingTalkMessage(String title, String content,String hospitalCode) {
        JSONObject json = new JSONObject();
        json.set("title", title);
        json.set("content", content);
//        String accessToken ="3123df6a95ffccc95eb9d216d8b1ff2c929913320a9d731aa512edabaa278b26";
        String accessToken = hospitalCode.equals(RM_Receive_Source) ?RM_AccessToken : ZY_AccessToken;
//        json.set("dingUrl", "https://oapi.dingtalk.com/robot/send?access_token=58606ef4cfaffd5d2c66d5ee4f3105163c7b3fb68aef4a1307d8d6988acbd98b");
        json.set("dingUrl", "https://oapi.dingtalk.com/robot/send?access_token="+accessToken);

        HttpRequest post = HttpUtil.createPost(ddUrl);
        post.header("Content-Type", "application/json; charset=utf-8");
        post.body(json.toString());
//System .err.println("=========="+content+"--------"+hospitalCode+"-----------"+title);
//
//        System .err.println("=====json====="+json.toString());

        HttpResponse response = post.execute();
        JSONObject entries = new JSONObject(response.body());
        String code = entries.get("code").toString();
        if (!StringUtils.equals(code, "200")) {
            log.error("钉钉通知发送失败，失败原因[{}]，消息体:[{}] ",entries,json);
            throw new ServiceException("钉钉通知发送失败，状态码: " + code);
        }else{
            log.info("钉钉通知发送成功，消息体:[{}] ",json);
        }
    }
}
