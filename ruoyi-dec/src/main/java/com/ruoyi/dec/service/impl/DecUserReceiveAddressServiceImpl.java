package com.ruoyi.dec.service.impl;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.common.constants.ProcessStatus;
import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.dec.domain.DecPrescriptionStatus;
import com.ruoyi.dec.domain.DevResponseData;
import com.ruoyi.dec.mapper.DecPrescriptionDetailMapper;
import com.ruoyi.dec.mapper.DecPrescriptionStatusMapper;
import com.ruoyi.dec.mapper.DevResponseDataMapper;
import com.ruoyi.dec.util.Keloop;
import com.ruoyi.dec.util.LogisticsInterfaceBuilderKuaidsm;
import com.ruoyi.dec.util.MrdsSdkV2Demo;
import com.ruoyi.dec.util.OrderApiUtils;
import com.ruoyi.dec.util.sf.domain.Resp;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.function.TriFunction;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecUserReceiveAddressBo;
import com.ruoyi.dec.domain.vo.DecUserReceiveAddressVo;
import com.ruoyi.dec.domain.DecUserReceiveAddress;
import com.ruoyi.dec.mapper.DecUserReceiveAddressMapper;
import com.ruoyi.dec.service.IDecUserReceiveAddressService;
import org.json.JSONObject;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

/**
 * 用户收货地址Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-08
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class DecUserReceiveAddressServiceImpl implements IDecUserReceiveAddressService {

    private final DecUserReceiveAddressMapper baseMapper;

    private final DecPrescriptionDetailMapper decPrescriptionDetailMapper;

    private final DevResponseDataMapper devResponseDataMapper;
    private final DecPrescriptionStatusMapper decPrescriptionStatusMapper;

    /**
     * 查询用户收货地址
     */
    @Override
    public DecUserReceiveAddressVo queryById(Long id){
        DecUserReceiveAddressVo vo= baseMapper.selectVoById(id);

        Map<String, Object> logisticsInterface = new HashMap<>();
        logisticsInterface.put("waybillNo",vo.getWaybillNo());
        logisticsInterface.put("direction","0");
        if(StringUtils.isNotEmpty(vo.getDeliveryMethod())){
            try {
//             查询订单状态
                if(StringUtils.equals("tc",vo.getDeliveryMethod())){
                    // 同城
                    JsonNode orderLog = Keloop.getOrderLog(vo.getWaybillNo());
                    vo.setHuicanbw(orderLog.toString());
                    String orderInfo = Keloop.getOrderInfo(vo.getWaybillNo());
                    vo.setVoucher(orderInfo);
                }else if (StringUtils.equals("sf",vo.getDeliveryMethod())){
                    // 顺丰
                    Resp resp = MrdsSdkV2Demo.queryRoutes(vo);
                    vo.setHuicanbw(com.alibaba.fastjson.JSONObject.toJSONString(resp));
                }else{
                    // 邮政
                    ObjectMapper mapper = new ObjectMapper();
                    String logisticsInterfaceJson = mapper.writeValueAsString(logisticsInterface);
                    // 发送请求
                    String response = OrderApiUtils.sendTestOrderRequest(logisticsInterfaceJson,"040001");
                    vo.setHuicanbw(response);
                }

            }catch (Exception e){
                e.printStackTrace();
            }
        }

        return vo;
    }

    /**
     * 查询用户收货地址列表
     */
    @Override
    public TableDataInfo<DecUserReceiveAddressVo> queryPageList(DecUserReceiveAddressBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecUserReceiveAddress> lqw = buildQueryWrapper(bo);

        Page<DecUserReceiveAddressVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询用户收货地址列表
     */
    @Override
    public List<DecUserReceiveAddressVo> queryList(DecUserReceiveAddressBo bo) {
        LambdaQueryWrapper<DecUserReceiveAddress> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecUserReceiveAddress> buildQueryWrapper(DecUserReceiveAddressBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecUserReceiveAddress> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, DecUserReceiveAddress::getUserId, bo.getUserId());
        lqw.like(StringUtils.isNotBlank(bo.getName()), DecUserReceiveAddress::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getPhoneNumber()), DecUserReceiveAddress::getPhoneNumber, bo.getPhoneNumber());
        lqw.eq(bo.getDefaultStatus() != null, DecUserReceiveAddress::getDefaultStatus, bo.getDefaultStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getPostCode()), DecUserReceiveAddress::getPostCode, bo.getPostCode());
        lqw.eq(StringUtils.isNotBlank(bo.getProvince()), DecUserReceiveAddress::getProvince, bo.getProvince());
        lqw.eq(StringUtils.isNotBlank(bo.getCity()), DecUserReceiveAddress::getCity, bo.getCity());
        lqw.eq(StringUtils.isNotBlank(bo.getRegion()), DecUserReceiveAddress::getRegion, bo.getRegion());
        lqw.eq(StringUtils.isNotBlank(bo.getDetailAddress()), DecUserReceiveAddress::getDetailAddress, bo.getDetailAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), DecUserReceiveAddress::getRemarks, bo.getRemarks());
        lqw.eq(StringUtils.isNotBlank(bo.getPrescriptionNo()), DecUserReceiveAddress::getPrescriptionNo, bo.getPrescriptionNo());
        lqw.eq(StringUtils.isNotBlank(bo.getShippingstatus()), DecUserReceiveAddress::getShippingstatus, bo.getShippingstatus());
        lqw.eq(StringUtils.isNotBlank(bo.getDeliveryMethod()), DecUserReceiveAddress::getDeliveryMethod, bo.getDeliveryMethod());
        lqw.between(bo.getBeginDeliveryTime() != null && bo.getEndDeliveryTime() != null,
            DecUserReceiveAddress::getDeliveryTime, bo.getBeginDeliveryTime(), bo.getEndDeliveryTime() );
        return lqw;
    }

    /**
     * 新增用户收货地址
     */
    @Override
    @Transactional
    public Boolean insertByBo(DecUserReceiveAddressBo bo) {
        DecUserReceiveAddress add = BeanUtil.toBean(bo, DecUserReceiveAddress.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            for (int i = 0; i < bo.getIds().size(); i++) {
                Long id = bo.getIds().get(i);
                DecPrescriptionDetail de = decPrescriptionDetailMapper.selectById(id);
                de.setAddressId(add.getId().toString());
                de.setDeliveryMode("0");
//                de.setCurrentStatusName(ProcessStatus.EXPRESS_PLAN[1]);
//                de.setRealtimeStatus(ProcessStatus.EXPRESS_PLAN[1]);
                DecPrescriptionStatus addStatus=new DecPrescriptionStatus();
                addStatus.setPrescriptionNo(de.getPrescriptionNo());
                addStatus.setHospitalCode(de.getHospitalCode());
                addStatus.setHospitalName(de.getHospitalName());
                addStatus.setPrescriptionDetailId(id);
                addStatus.setCurrentStatusCode(ProcessStatus.EXPRESS_PLAN[0]);
                addStatus.setCurrentStatusName(ProcessStatus.EXPRESS_PLAN[1]);
                decPrescriptionStatusMapper.insert(addStatus); // 处方状态接口
                decPrescriptionDetailMapper.updateById(de);
            }
        }
        return flag;
    }

    /**
     * 修改用户收货地址
     */
    @Override
    @Transactional
    public Boolean updateByBo(DecUserReceiveAddressBo bo) {
        DecUserReceiveAddress update = BeanUtil.toBean(bo, DecUserReceiveAddress.class);
        validEntityBeforeSave(update);
        if(StringUtils.equals("待发货",bo.getShippingstatus())){
            try {
                switch (bo.getDeliveryMethod()) {
                    case "tc":
                        return tcSend(bo, update);
                    case "sf":
                        return sfSend(bo, update);
                    default:
                        return emsSend(bo, update);
                }
            } catch (Exception e) {
                log.error("发件失败，deliveryMethod={}", bo.getDeliveryMethod(), e);
                throw new RuntimeException("发件失败: " + e.getMessage(), e);
            }
        }else{
            return baseMapper.updateById(update) > 0;

        }
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecUserReceiveAddress entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 邮政发件
     * */
    public Boolean emsSend(DecUserReceiveAddressBo bo, DecUserReceiveAddress update) {
        try {
            Map<String, Object> logisticsInterface = LogisticsInterfaceBuilderKuaidsm.buildLogisticsInterface(bo);
            ObjectMapper mapper = new ObjectMapper();
            String logisticsInterfaceJson = mapper.writeValueAsString(logisticsInterface);
            log.info("接口传参：{}", logisticsInterfaceJson);

            String response = OrderApiUtils.sendTestOrderRequest(logisticsInterfaceJson, "030001");
            log.info("接口回参：{}", response);

            JSONObject jsonObject = new JSONObject(response);
            JSONObject retBodyObject = new JSONObject(jsonObject.getString("retBody"));
            String waybillNo = retBodyObject.getString("waybillNo");
            String innerOrderNo = retBodyObject.getString("innerOrderNo");
            String serialNo = jsonObject.getString("serialNo");
            String retMsg = jsonObject.getString("retMsg");
            buildDevResponseData(bo, jsonObject, innerOrderNo, waybillNo,serialNo,retMsg);

            for (Long id : bo.getIds()) {
                updatePrescriptionStatus(id, waybillNo);
            }

            update.setShippingstatus(ProcessStatus.EXPRESS_END[1]);
            update.setSerialno(jsonObject.getString("serialNo"));
            update.setWaybillNo(waybillNo);
            update.setDeliveryTime(new Date());
            return baseMapper.updateById(update) > 0;
        } catch (Exception e) {
            log.error("邮政发件失败：{}", e.getMessage(), e);
            throw new RuntimeException("邮政发件失败", e);
        }
    }

    /**
     * 顺丰发件
     * */
    public Boolean sfSend(DecUserReceiveAddressBo bo,DecUserReceiveAddress update){
        Resp resp = MrdsSdkV2Demo.createOrder(bo);
        JSONObject jsonObject = new JSONObject(resp);
        if(!StringUtils.equals("SUCCESS",jsonObject.getString("code"))){
            throw new RuntimeException(resp.getMessage());
        }
        String message = !StringUtils.equals("SUCCESS",jsonObject.getString("code")) ? jsonObject.getString("message") :"成功";
        JSONObject result = jsonObject.optJSONObject("result");
        //	运单号
        String waybillNo = result.getString("mailNo");
        //客户订单号
        String merchantOrderNo = result.getString("merchantOrderNo");
        //	签回单号
        String returnTrackingNo = result.getString("returnTrackingNo");


        buildDevResponseData(bo,jsonObject,returnTrackingNo,waybillNo,merchantOrderNo,message);
//        DevResponseData devResponseData=new DevResponseData();
//        devResponseData.setSerialNo(merchantOrderNo);
//        devResponseData.setAddressId(bo.getId());
//        devResponseData.setInnerOrderNo(returnTrackingNo);
//        devResponseData.setWaybillNo(waybillNo);
//        devResponseData.setRetMsg(jsonObject.toString());
//        devResponseData.setRetCode(jsonObject.getString("code"));
//        devResponseData.setRetBody(body);
//        devResponseData.setRetDate(new Date());
//        devResponseData.setOrdercode(bo.getOrdercode());
//        devResponseData.setShippingstatus(ProcessStatus.EXPRESS_END[1]);
//
//        devResponseDataMapper.insert(devResponseData); // 邮政回参存储

        for (Long id : bo.getIds()) {
            updatePrescriptionStatus(id, waybillNo);
        }

        update.setShippingstatus(ProcessStatus.EXPRESS_END[1]);
        update.setSerialno(merchantOrderNo);
        update.setWaybillNo(waybillNo);
        update.setDeliveryTime(new Date());
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 同城发件
     * */
    private Boolean tcSend(DecUserReceiveAddressBo bo, DecUserReceiveAddress update) throws JsonProcessingException {
        JsonNode response = Keloop.createOrder(bo);

        JsonNode data = response.get("data");
        // 单号
        String tradeNo = data.get("trade_no").asText();
        // 配送费
        JsonNode pay_fee = data.get("pay_fee");
        String message = response.get("message").asText();

        // 使用 ObjectMapper 将 JsonNode 转换为字符串
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonString = objectMapper.writeValueAsString(response);

        // 将字符串转换为 JSONObject
        JSONObject jsonObject = new JSONObject(jsonString);
        buildDevResponseData(bo,jsonObject,"",tradeNo,"",message);

        for (Long id : bo.getIds()) {
            updatePrescriptionStatus(id, tradeNo);
        }

        update.setShippingstatus(ProcessStatus.EXPRESS_END[1]);
        update.setSerialno("");
        update.setWaybillNo(tradeNo);
        update.setDeliveryTime(new Date());
        return baseMapper.updateById(update) > 0;
    }

    private void updatePrescriptionStatus(Long id, String waybillNo) {
        DecPrescriptionDetail de = decPrescriptionDetailMapper.selectById(id);
//        de.setCurrentStatusName(ProcessStatus.EXPRESS_END[1]);
        de.setRealtimeStatus(ProcessStatus.EXPRESS_END[1]);
        de.setRecordcode(waybillNo);
        decPrescriptionDetailMapper.updateById(de);

        DecPrescriptionStatus addStatus = new DecPrescriptionStatus();
        addStatus.setPrescriptionNo(de.getPrescriptionNo());
        addStatus.setHospitalCode(de.getHospitalCode());
        addStatus.setHospitalName(de.getHospitalName());
        addStatus.setPrescriptionDetailId(id);
        addStatus.setCurrentStatusCode(ProcessStatus.EXPRESS_END[0]);
        addStatus.setCurrentStatusName(ProcessStatus.EXPRESS_END[1]);
        decPrescriptionStatusMapper.insert(addStatus);
    }

    /**
     * 保存配送接口返回参数对象
     * */
    private void buildDevResponseData(DecUserReceiveAddressBo bo,
                                      JSONObject jsonObject,
                                      String innerOrderNo,
                                      String waybillNo,
                                      String serialNo,
                                      String retMsg) {
        DevResponseData devResponseData = new DevResponseData();
        devResponseData.setSerialNo(serialNo);
        devResponseData.setAddressId(bo.getId());
        devResponseData.setInnerOrderNo(innerOrderNo);
        devResponseData.setWaybillNo(waybillNo);
        devResponseData.setRetMsg(retMsg);
        devResponseData.setRetCode(jsonObject.get("code").toString());
        devResponseData.setRetBody(jsonObject.toString());
        devResponseData.setRetDate(new Date());
        devResponseData.setOrdercode(bo.getOrdercode());
        devResponseData.setShippingstatus(ProcessStatus.EXPRESS_END[1]);
        devResponseDataMapper.insert(devResponseData);
    }


    /**
     * 批量删除用户收货地址
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 批量发货
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean updateByListBo(List<DecUserReceiveAddressBo> boList, String deliveryMethod,String shipper) {
        if (CollectionUtils.isEmpty(boList)) {
            return true;
        }

        try {
            switch (deliveryMethod) {
                case "tc":
                    return processDelivery(boList, deliveryMethod,shipper, this::processTcDelivery);
                case "sf":
                    return processDelivery(boList, deliveryMethod,shipper, this::processSfDelivery);
                case "ems":
                    return processDelivery(boList, deliveryMethod,shipper, this::processEmsDelivery);
                default:
                    return processDelivery(boList, deliveryMethod,shipper, this::processTcDelivery);
            }
        } catch (Exception e) {
            log.error("批量发货失败: {}", e.getMessage(), e);
            throw new RuntimeException("批量发货失败: " + e.getMessage(), e);
        }
    }

    private boolean processDelivery(List<DecUserReceiveAddressBo> boList,
                                    String deliveryMethod,
                                    String shipper,
                                    TriFunction<DecUserReceiveAddressBo, Map<Long, String>, Map<Long, String>, Map<Long, String>> processor) {
        Map<Long, String> idToWaybillNoMap = new ConcurrentHashMap<>();
        Map<Long, String> idToSerialNoMap = new ConcurrentHashMap<>();

        // 并行处理每个订单
        List<CompletableFuture<Void>> futures = boList.stream()
            .map(bo -> CompletableFuture.runAsync(() -> {
                try {
                    validatePrescriptionDetails(bo);
                    Map<Long, String> result = processor.apply(bo, idToWaybillNoMap,idToSerialNoMap);
                    if (result != null) {
                        idToWaybillNoMap.put(bo.getId(), result.get(bo.getId()));
                        idToSerialNoMap.put(bo.getId(), result.get(bo.getId()));
                    }
                } catch (Exception e) {
                    log.error("处理订单[{}]失败: {}", bo.getId(), e.getMessage(), e);
                    throw new RuntimeException(e.getMessage(), e);
                }
            }))
            .collect(Collectors.toList());

        // 等待所有请求完成
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        // 统一处理数据库更新
        updateDatabaseAfterDelivery(boList, idToWaybillNoMap, idToSerialNoMap, deliveryMethod,shipper);

        return true;
    }

    private Map<Long, String> processEmsDelivery(DecUserReceiveAddressBo bo, Map<Long, String> idToWaybillNoMap, Map<Long, String> idToSerialNoMap) {
        try {
            Map<String, Object> logisticsInterface = LogisticsInterfaceBuilderKuaidsm.buildLogisticsInterface(bo);
            ObjectMapper mapper = new ObjectMapper();
            String logisticsInterfaceJson = mapper.writeValueAsString(logisticsInterface);
            log.info("接口传参：{}", logisticsInterfaceJson);

            String response = OrderApiUtils.sendTestOrderRequest(logisticsInterfaceJson, "030001");
            log.info("接口回参：{}", response);

            // 假设这里需要解析response获取运单号
            // String waybillNo = parseWaybillNoFromResponse(response);
            // idToWaybillNoMap.put(bo.getId(), waybillNo);
            // 保存物流信息
            JSONObject jsonObject = new JSONObject(response);
            JSONObject retBodyObject = new JSONObject(jsonObject.getString("retBody"));
            String waybillNo = retBodyObject.getString("waybillNo");
            String innerOrderNo = retBodyObject.getString("innerOrderNo");
            String serialNo = jsonObject.getString("serialNo");
            String retMsg = jsonObject.getString("retMsg");
            buildDevResponseData(bo, jsonObject, innerOrderNo, waybillNo,serialNo,retMsg);
        } catch (Exception e) {
            log.error("处理EMS订单[{}]失败: {}", bo.getId(), e.getMessage(), e);
            throw new RuntimeException(e.getMessage(), e);
        }
        return idToWaybillNoMap;
    }

    private Map<Long, String> processTcDelivery(DecUserReceiveAddressBo bo, Map<Long, String> idToWaybillNoMap, Map<Long, String> idToSerialNoMap) {
        try {
            JsonNode response = Keloop.createOrder(bo);
            JsonNode data = response.get("data");
            String tradeNo = data.get("trade_no").asText();
            JsonNode pay_fee = data.get("pay_fee");
            String message = response.get("message").asText();

            // 使用 ObjectMapper 将 JsonNode 转换为字符串
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonString = objectMapper.writeValueAsString(response);

            // 将字符串转换为 JSONObject
            JSONObject jsonObject = new JSONObject(jsonString);

            // 保存物流信息
            buildDevResponseData(bo, jsonObject, "", tradeNo, "", message);

            idToWaybillNoMap.put(bo.getId(), tradeNo);
            log.info("TC订单[{}]处理完成，运单号: {}", bo.getId(), tradeNo);
        } catch (Exception e) {
            log.error("处理TC订单[{}]失败: {}", bo.getId(), e.getMessage(), e);
            throw new RuntimeException(e.getMessage(), e);
        }
        return idToWaybillNoMap;
    }

    private Map<Long, String> processSfDelivery(DecUserReceiveAddressBo bo, Map<Long, String> idToWaybillNoMap, Map<Long, String> idToSerialNoMap) {
        try {
            Resp logisticsInterface = MrdsSdkV2Demo.createOrder(bo);
            processLogisticsResponse(bo, logisticsInterface, idToWaybillNoMap, idToSerialNoMap);
            log.info("SF订单[{}]处理完成", bo.getId());
        } catch (Exception e) {
            log.error("处理SF订单[{}]失败: {}", bo.getId(), e.getMessage(), e);
            throw new RuntimeException(e.getMessage(), e);
        }
        return idToWaybillNoMap;
    }

    private void updateDatabaseAfterDelivery(List<DecUserReceiveAddressBo> boList,
                                             Map<Long, String> idToWaybillNoMap,
                                             Map<Long, String> idToSerialNoMap,
                                             String deliveryMethod,
                                             String shipper) {
        // 收集所有需要更新的数据
        List<DecUserReceiveAddress> addressesToUpdate = new ArrayList<>();
        List<DevResponseData> devResponseDataList = new ArrayList<>();
        List<DecPrescriptionDetail> prescriptionDetailsToUpdate = new ArrayList<>();
        List<DecPrescriptionStatus> prescriptionStatusesToInsert = new ArrayList<>();

        for (DecUserReceiveAddressBo bo : boList) {
            // 准备收货地址更新数据
            DecUserReceiveAddress address = prepareAddressUpdate(bo, idToWaybillNoMap, idToSerialNoMap, deliveryMethod,shipper);
            addressesToUpdate.add(address);

            // 准备响应数据
//            DevResponseData devResponseData = prepareResponseData(
//                bo,
//                idToWaybillNoMap.get(bo.getId()),
//                idToSerialNoMap.get(bo.getId())
//            );
//            devResponseDataList.add(devResponseData);

            // 准备处方详情更新数据
            List<DecPrescriptionDetail> details = decPrescriptionDetailMapper.selectList(
                new LambdaQueryWrapper<DecPrescriptionDetail>()
                    .eq(DecPrescriptionDetail::getAddressId, bo.getId())
            );

            for (DecPrescriptionDetail detail : details) {
                preparePrescriptionDetailUpdate(
                    detail,
                    idToWaybillNoMap.get(bo.getId()),
                    prescriptionDetailsToUpdate
                );

                // 准备处方状态数据
                preparePrescriptionStatus(
                    detail,
                    idToWaybillNoMap.get(bo.getId()),
                    prescriptionStatusesToInsert
                );
            }
        }

        // 批量更新数据库
        batchUpdateAddresses(addressesToUpdate);

//        if (!devResponseDataList.isEmpty()) {
//            devResponseDataMapper.insertBatch(devResponseDataList);
//        }

        if (!prescriptionDetailsToUpdate.isEmpty()) {
            decPrescriptionDetailMapper.insertOrUpdateBatch(prescriptionDetailsToUpdate);
        }

        if (!prescriptionStatusesToInsert.isEmpty()) {
            decPrescriptionStatusMapper.insertBatch(prescriptionStatusesToInsert);
        }
    }
    /**
     * 验证处方明细
     */
    private void validatePrescriptionDetails(DecUserReceiveAddressBo bo) {
        List<DecPrescriptionDetail> details = decPrescriptionDetailMapper.selectList(
            new LambdaQueryWrapper<DecPrescriptionDetail>()
                .eq(DecPrescriptionDetail::getAddressId, bo.getId()));

        if (CollectionUtils.isEmpty(details)) {
            throw new IllegalStateException("物流订单 " + bo.getPrescriptionNo() + " 没有对应的处方");
        }

        // 计算总和
        Long totalPairs = details.stream()
            .mapToLong(DecPrescriptionDetail::getPairs)
            .sum();
        BigDecimal totalAmount = details.stream()
            .map(DecPrescriptionDetail::getTotalAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        bo.setPairs(totalPairs);
        bo.setTotalAmount(totalAmount);

        // 验证医院名称一致性
        Optional<String> hospitalNameOpt = details.stream()
            .map(DecPrescriptionDetail::getHospitalName)
            .filter(Objects::nonNull)
            .findFirst();

        if (hospitalNameOpt.isPresent()) {
            boolean allSame = details.stream()
                .map(DecPrescriptionDetail::getHospitalName)
                .allMatch(name -> name.equals(hospitalNameOpt.get()));

            if (!allSame) {
                throw new IllegalStateException("处方明细中的医院名称不一致");
            }
            bo.setHospitalName(hospitalNameOpt.get());
        } else {
            bo.setHospitalName(null);
        }
    }

    /**
     * 处理物流响应 sf
     */
    private void processLogisticsResponse(DecUserReceiveAddressBo bo, Resp resp,Map idToWaybillNoMap,Map idToSerialNoMap) {
        try {
            JSONObject jsonObject = new JSONObject(resp);
            if(!StringUtils.equals("SUCCESS",jsonObject.getString("code"))){
                throw new RuntimeException(resp.getMessage());
            }

            JSONObject result = jsonObject.optJSONObject("result");
            //	运单号
            String waybillNo = result.getString("mailNo");
            //客户订单号
            String merchantOrderNo = result.getString("merchantOrderNo");
            //	签回单号
            String returnTrackingNo = result.getString("returnTrackingNo");
            String message = !StringUtils.equals("SUCCESS",jsonObject.getString("code")) ?jsonObject.getString("message") :"成功";
            buildDevResponseData(bo,jsonObject,returnTrackingNo,waybillNo,merchantOrderNo,message);
            // 存储运单号等信息
            idToWaybillNoMap.put(bo.getId(), waybillNo);
            idToSerialNoMap.put(bo.getId(), waybillNo);
        } catch (Exception e) {
            throw new RuntimeException("解析物流响应失败: " + resp, e);
        }
    }

    /**
     * 准备收货地址更新数据
     */
    private DecUserReceiveAddress prepareAddressUpdate(DecUserReceiveAddressBo bo,
                                                       Map idToWaybillNoMap,
                                                       Map idToSerialNoMap,
                                                       String deliveryMethod,
                                                       String shipper) {
        DecUserReceiveAddress address = BeanUtil.toBean(bo, DecUserReceiveAddress.class);
        address.setShippingstatus(ProcessStatus.EXPRESS_END[1]);
        address.setDeliveryMethod(deliveryMethod);
        address.setShipper(shipper);
        address.setSerialno(idToSerialNoMap.get(bo.getId()).toString());
        address.setWaybillNo(idToWaybillNoMap.get(bo.getId()).toString());
        address.setDeliveryTime(new Date());
        return address;
    }

    /**
     * 准备响应数据 todo 参数未传递完全
     */
    private DevResponseData prepareResponseData(DecUserReceiveAddressBo bo,
                                                String waybillNo, String serialNo) {
        DevResponseData devResponseData = new DevResponseData();
        devResponseData.setSerialNo(serialNo);
        devResponseData.setAddressId(bo.getId());
        devResponseData.setWaybillNo(waybillNo);
        devResponseData.setRetMsg("SUCCESS");
        devResponseData.setRetCode("SUCCESS");
        devResponseData.setRetBody("");
        devResponseData.setRetDate(new Date());
        devResponseData.setOrdercode(bo.getOrdercode());
        devResponseData.setShippingstatus(ProcessStatus.EXPRESS_END[1]);
        return devResponseData;
    }

    /**
     * 准备处方详情更新数据
     */
    private void preparePrescriptionDetailUpdate(DecPrescriptionDetail detail,
                                                 String waybillNo,
                                                 List<DecPrescriptionDetail> prescriptionDetailsToUpdate) {
        detail.setRealtimeStatus(ProcessStatus.EXPRESS_END[1]);
//        detail.setCurrentStatusName(ProcessStatus.EXPRESS_END[1]);
        detail.setRecordcode(waybillNo);
        prescriptionDetailsToUpdate.add(detail);
    }

    /**
     * 准备处方状态数据
     */
    private void preparePrescriptionStatus(DecPrescriptionDetail detail,
                                           String waybillNo,
                                           List<DecPrescriptionStatus> prescriptionStatusesToInsert) {
        DecPrescriptionStatus status = new DecPrescriptionStatus();
        status.setPrescriptionNo(detail.getPrescriptionNo());
        status.setHospitalCode(detail.getHospitalCode());
        status.setHospitalName(detail.getHospitalName());
        status.setPrescriptionDetailId(detail.getId());
        status.setCurrentStatusCode(ProcessStatus.EXPRESS_END[0]);
        status.setCurrentStatusName(ProcessStatus.EXPRESS_END[1]);
        prescriptionStatusesToInsert.add(status);
    }

    /**
     * Java 8 风格的批量更新收货地址
     */
    private void batchUpdateAddresses(List<DecUserReceiveAddress> addresses) {
        if (CollectionUtils.isEmpty(addresses)) {
            return;
        }
        // 使用Java 8的并行流处理批量更新
        addresses.parallelStream()
            .forEach(address -> {
                try {
                    baseMapper.updateById(address);
                } catch (Exception e) {
                    log.error("更新收货地址失败: {}", address.getId(), e);
                    throw new RuntimeException("更新收货地址失败", e);
                }
            });
    }

}
