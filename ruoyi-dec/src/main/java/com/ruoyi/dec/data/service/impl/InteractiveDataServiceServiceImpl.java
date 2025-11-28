package com.ruoyi.dec.data.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dec.common.constants.ProcessStatus;
import com.ruoyi.dec.controller.SseController;
import com.ruoyi.dec.data.domain.InventoryInfoVo;
import com.ruoyi.dec.data.service.IInteractiveDataService;
import com.ruoyi.dec.data.service.PeopleHospitalHL7Service;
import com.ruoyi.dec.domain.*;
import com.ruoyi.dec.domain.bo.DecInventoryBo;
import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;
import com.ruoyi.dec.domain.vo.DecInventoryVo;
import com.ruoyi.dec.domain.vo.DecPrescriptionDetailVo;
import com.ruoyi.dec.domain.vo.DecPrescriptionVo;
import com.ruoyi.dec.mapper.*;
import com.ruoyi.dec.service.IDecInventoryService;
import com.ruoyi.dec.service.ISseService;
import com.ruoyi.dec.service.impl.SseServiceImpl;
import com.ruoyi.dec.util.AckXmlBuilder;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.w3c.dom.Document;

import javax.annotation.Resource;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class InteractiveDataServiceServiceImpl implements IInteractiveDataService {

    @Resource
    private final DecPrescriptionMapper decPrescriptionMapper;

    @Resource
    private final DecInventoryMapper decInventoryMapper;

    @Resource
    private final IDecInventoryService idecInventoryService;

    @Resource
    private final DecPrescriptionDetailMapper decPrescriptionDetailMapper;

    @Resource
    private final DecPrescriptionDrugMapper dcPrescriptionDrugMapper;

    @Resource
    private final DecPrescriptionStatusMapper decPrescriptionStatusMapper;

    private final PeopleHospitalHL7Service peopleHospitalHL7Service;

    private final AckXmlBuilder ackXmlBuilder;

    @Resource
    private final DecPrescriptionRecordMapper decPrescriptionRecordMapper;

    @Autowired
    private ISseService iSseService;

    //赋能平台
    private final static String PT_Receive_Source = "PT01";
    //人民医院HIS
    private final static String HIS_RM_Receive_Source = "HIS02";
    //中医院
    private final static String ZY_Receive_Source = "49409956437082811A2101";
    private final static String ZY_Receive_Source_Name = "金乡县中医医院";
    //人民医院
    private final static String RM_Receive_Source = "jxrmyy";
    private final static String RM_Receive_Source_Name = "金乡县人民医院";

    //妇幼保健院
    private final static String FY_Receive_Source = "jxfybjy";
    private final static String FY_Receive_Source_Name = "金乡县妇幼保健院";

    public static final int PENDING = 1;
    public static final int CANCELLED = 2;

    // 十八反
    private static final Map<String, List<String>> SHI_BA_FAN = new HashMap<>();
    // 十九畏
    private static final Map<String, List<String>> SHI_JIU_WEI = new HashMap<>();

    static {
        // 十八反
        SHI_BA_FAN.put("制草乌", Arrays.asList("姜半夏","法半夏","清半夏", "瓜蒌", "瓜蒌子", "瓜蒌皮", "天花粉", "浙贝母", "川贝母", "白及"));
        SHI_BA_FAN.put("制川乌", Arrays.asList("姜半夏","法半夏", "清半夏","瓜蒌", "瓜蒌子", "瓜蒌皮", "天花粉", "浙贝母", "川贝母", "白及"));
        SHI_BA_FAN.put("黑顺片", Arrays.asList("姜半夏","法半夏", "清半夏", "瓜蒌", "瓜蒌子", "瓜蒌皮", "天花粉", "浙贝母", "川贝母", "白及"));
        SHI_BA_FAN.put("海藻", Arrays.asList("甘草","炙甘草","甘草片"));

        // 十九畏
        SHI_JIU_WEI.put("丁香", Collections.singletonList("郁金"));
        SHI_JIU_WEI.put("人参片", Collections.singletonList("醋五灵脂"));
        SHI_JIU_WEI.put("红参片", Collections.singletonList("醋五灵脂"));
        SHI_JIU_WEI.put("肉桂", Collections.singletonList("赤石脂"));
    }

    /**
     * 接收原始数据
     * @param data
     * @return
     */
    @Override
    @Transactional
    public Boolean receiveData(Map<String, Object> data) {
        //处方号
        String prescriptionNo = MapUtil.getStr(data, "prescriptionNo");
        //数据来源
        String receiveSource = MapUtil.getStr(data, "receiveSource");
        //药品信息
        List<Map<String, Object>> drugInfo = MapUtil.get(data, "drugInfo", List.class);
        //处方基本信息
        Map<String, Object> baseInfo = new HashMap(data);
        baseInfo.remove("drugInfo");
        Boolean flag = false;
        if (StringUtils.isBlank(receiveSource) || !(PT_Receive_Source.equals(receiveSource) || HIS_RM_Receive_Source.equals(receiveSource))){
            throw new ServiceException("来源方不明确!【必填项】");
        }
        if (StringUtils.isBlank(prescriptionNo)){
            throw new ServiceException("处方号为空!【必填项】");
        }
        if (StringUtils.isBlank(MapUtil.getStr(baseInfo, "prescriptionType"))){
            throw new ServiceException("处方类型(门诊、住院)为空!【必填项】");
        }
        if (StringUtils.isBlank(MapUtil.getStr(baseInfo, "hospitalCode"))){
            throw new ServiceException("医院编码为空!【必填项】");
        }
        // 检查处方列是否重复
        List<DecPrescriptionVo> prescriptionVos = decPrescriptionMapper.selectVoList(
            new LambdaQueryWrapper<DecPrescription>()
                .eq(DecPrescription::getPrescriptionNo, prescriptionNo)
                .eq(DecPrescription::getReceiveHospital, MapUtil.getStr(data, "hospitalName")));

        if (CollectionUtils.isNotEmpty(prescriptionVos)) {
            if(StringUtils.isNotEmpty(MapUtil.getStr(data, "daijianPairs"))){
                flag = updateInfo(data);
            }else{
                log.error("处方{}已经存在,且不是后补代煎费,属于重复提交！",prescriptionNo);
                throw new ServiceException("处方【"+prescriptionNo+"】已经存在,且不是后补代煎费,属于重复提交！");
            }
        }else{
            boolean err = CollUtil.isEmpty(baseInfo) || CollUtil.isEmpty(drugInfo);
            if (err){
                throw new ServiceException("处方基本数据或处方药品数据为空!【必填项】");
            }

            DecPrescription decPrescription = new DecPrescription();
            decPrescription.setPrescriptionNo(prescriptionNo);
            decPrescription.setReceiveHospital(MapUtil.getStr(data, "hospitalName"));
            decPrescription.setReceiveSource(receiveSource);
            decPrescription.setReceiveData1(baseInfo);
            decPrescription.setReceiveData2(drugInfo);
            decPrescription.setReceiveData3(data);
            decPrescription.setReceiveStatus(err ? "异常数据" : "已接收");
            flag = decPrescriptionMapper.insert(decPrescription) > 0;
            try {
                this.handelData(baseInfo,drugInfo,receiveSource);
            }catch (Exception e){
                log.error("接收处方数据失败，原因{}",e.getMessage());
                throw new ServiceException(e.getMessage());
            }
        }

        return flag;
    }

    /**
     * 解析原始数据并存储
     *
     * @param baseInfo
     * @param drugInfo
     * @param receiveSource
     */
    private void handelData(Map<String, Object> baseInfo, List<Map<String, Object>> drugInfo, String receiveSource) {
        List<DecPrescriptionDetailVo> detailVoList = decPrescriptionDetailMapper.selectVoList(new LambdaQueryWrapper<DecPrescriptionDetail>()
            .eq(DecPrescriptionDetail::getHospitalCode,baseInfo.get("hospitalCode"))
            .likeRight(DecPrescriptionDetail::getPrescriptionTime, LocalDate.now().toString()));
        //存储处方详情数据
        DecPrescriptionDetail decPrescriptionDetail = new DecPrescriptionDetail();
        BeanUtil.fillBeanWithMap(baseInfo, decPrescriptionDetail, true);
        if (decPrescriptionDetail.getPairs() == null || decPrescriptionDetail.getPairs() <= 0) {
            throw new RuntimeException("处方付数需大于等于0");
        }
        decPrescriptionDetail.setUpdateBy(null);
        decPrescriptionDetail.setUpdateTime(null);
        decPrescriptionDetail.setCurrentStatusName(ProcessStatus.EXAMINE_PLAN[1]);
        decPrescriptionDetail.setRealtimeStatus(ProcessStatus.EXAMINE_PLAN[1]);
        decPrescriptionDetail.setDeliveryMode(decPrescriptionDetail.getDeliveryMode() == null ? "1" : decPrescriptionDetail.getDeliveryMode());
        decPrescriptionDetail.setTodayNum((long) (detailVoList.size()+1));
        // 处理代煎付数逻辑
        if ("1".equals(decPrescriptionDetail.getIsdaijian())) {
            // 如果为代煎且代煎付数为空或0，则设置为总付数
            decPrescriptionDetail.setDaijianPairs(
                Optional.ofNullable(decPrescriptionDetail.getDaijianPairs())
                    .filter(pairs -> pairs != 0)
                    .orElse(decPrescriptionDetail.getPairs())
            );
        } else {
            // 如果不代煎，代煎付数设置为0
            decPrescriptionDetail.setDaijianPairs((long) 0);
        }

        // 代煎费和调配费 除金乡县人民医院外都传的单付价格 需乘以代煎数量再录入数据库
        if (!StringUtils.equals(MapUtil.getStr(baseInfo, "hospitalCode"), RM_Receive_Source)) {
            // 获取实际数量（优先使用代煎付数，为null或0则用付数）
            Long daijianPairs = decPrescriptionDetail.getDaijianPairs();
            Long pairs = decPrescriptionDetail.getPairs();

            // 处理可能的null值，默认为0L
            Long quantity = (daijianPairs != null && daijianPairs != 0)
                ? daijianPairs
                : (pairs != null ? pairs : 0L);

            BigDecimal multiplier = new BigDecimal(quantity);

            // 安全处理null值
            if (decPrescriptionDetail.getDecoctMoney() != null) {
                decPrescriptionDetail.setDecoctMoney(
                    decPrescriptionDetail.getDecoctMoney().multiply(multiplier));
            }

            if (decPrescriptionDetail.getAdjustMoney() != null) {
                decPrescriptionDetail.setAdjustMoney(
                    decPrescriptionDetail.getAdjustMoney().multiply(multiplier));
            }
        }

        decPrescriptionDetailMapper.insert(decPrescriptionDetail);
        //存储处方药品数据
        List<DecPrescriptionDrug> decPrescriptionDrugs = new ArrayList<>();
        //特殊处理处方数据（药品信息数据库存id的问题）
        List<String> inventoryIds = drugInfo.stream().map(drug -> MapUtil.getStr(drug, "drugCode")).collect(Collectors.toList());
        List<DecInventory> decInventoriess = decInventoryMapper.selectList(new LambdaQueryWrapper<DecInventory>().in(DecInventory::getDrugCode, inventoryIds).eq(DecInventory::getWarehouseType, "2"));

        drugInfo.stream().forEach(drug -> {
            DecPrescriptionDrug decPrescriptionDrug = new DecPrescriptionDrug();
            BeanUtil.fillBeanWithMap(drug, decPrescriptionDrug, true);
            decPrescriptionDrug.setPrescriptionDetailId(decPrescriptionDetail.getId());
            //特殊处理数据 药品库存id
            DecInventory decInventory = decInventoriess.stream().filter(d -> d.getDrugCode().equals(decPrescriptionDrug.getDrugCode())).findFirst().orElse(null);
            decPrescriptionDrug.setInventoryId(decInventory != null ?  decInventory.getId() : null);

            if (!StringUtils.equals(MapUtil.getStr(baseInfo, "hospitalCode"), RM_Receive_Source)) {
                Long pairs = decPrescriptionDetail.getPairs();
                decPrescriptionDrug.setDrugMoney(decPrescriptionDrug.getDrugMoney().multiply(BigDecimal.valueOf(pairs)).setScale(2, RoundingMode.HALF_UP));
            }
            decPrescriptionDrugs.add(decPrescriptionDrug);
        });

        dcPrescriptionDrugMapper.insertBatch(decPrescriptionDrugs);
        //存储处方流程状态数据
        DecPrescriptionStatus decPrescriptionStatus = new DecPrescriptionStatus();
        decPrescriptionStatus.setPrescriptionNo(decPrescriptionDetail.getPrescriptionNo());
        decPrescriptionStatus.setHospitalName(decPrescriptionDetail.getHospitalName());
        decPrescriptionStatus.setHospitalCode(decPrescriptionDetail.getHospitalCode());
        decPrescriptionStatus.setCurrentStatusCode(ProcessStatus.EXAMINE_PLAN[0]);
        decPrescriptionStatus.setCurrentStatusName(ProcessStatus.EXAMINE_PLAN[1]);
        decPrescriptionStatus.setPrescriptionDetailId(decPrescriptionDetail.getId());
        decPrescriptionStatusMapper.insert(decPrescriptionStatus);

        log.info("接收处方数据成功,开始发送钉钉。");
        iSseService.sendNotification(decPrescriptionDetail);
    }




    /**
     * 获取药品信息
     * @return
     */
    @Override
    public List<InventoryInfoVo> getDrugInventory() {
        //库存信息
        LambdaQueryWrapper<DecInventory> inventoryWrapper = Wrappers.lambdaQuery();
        inventoryWrapper.eq(DecInventory::getStatus, "0");
        inventoryWrapper.eq(DecInventory::getWarehouseType, "1");
        List<DecInventory> decInventories = decInventoryMapper.selectList(inventoryWrapper);
        //组装数据
        List<InventoryInfoVo> mapList = new ArrayList<>();
        for (DecInventory decInventory : decInventories){
            mapList.add(BeanUtil.toBean(decInventory, InventoryInfoVo.class));
        }
        return mapList;
    }


    @Override
    public List<Map<String, Object>>  checkInventory(List<String>  codes){
        // 校验输入参数
        if (codes == null || codes.isEmpty()) {
            throw new IllegalArgumentException("查询药材编码列表不能为空");
        }

        // 过滤掉无效的编码（null 或空字符串）
        List<String> validCodes = codes.stream()
            .filter(code -> StringUtils.isNotBlank(code) && !"null".equalsIgnoreCase(code))
            .collect(Collectors.toList());

        if (validCodes.isEmpty()) {
            throw new IllegalArgumentException("查询药材编码列表不能全部为空或无效值");
        }
        DecInventoryBo bo = new DecInventoryBo();
        bo.setDrugCode(String.join(",", codes)); // 将 code 列表拼接为逗号分隔的字符串
         // 调用 queryList 方法查询
        bo.setWarehouseType("2"); // 1:一级库房;2:二级药房
//        bo.setStatus("0"); //状态（0：启用，1禁用）
//        bo.setDelFlag("0"); //删除标志（0代表存在 2代表删除）
        List<DecInventoryVo> inventoryList = idecInventoryService.queryList(bo);
        List<Map<String, Object>> result = inventoryList.stream()
            .collect(Collectors.groupingBy(
                DecInventoryVo::getDrugCode,
                Collectors.collectingAndThen(
                    Collectors.toList(),
                    list -> {
                        // 计算总库存
                        BigDecimal totalAmount = list.stream()
                            .map(DecInventoryVo::getDrugAmount)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                        // 获取第一个零售单价（可以根据需要修改为其他逻辑）
                        BigDecimal sellingPrice = list.isEmpty() ? BigDecimal.ZERO : list.get(0).getDrugSellingPrice();

                        // 返回包含总库存和零售单价的结果
                        Map<String, Object> resultMap = new HashMap<>();
                        resultMap.put("totalAmount", totalAmount);
                        resultMap.put("sellingPrice", sellingPrice);
                        return resultMap;
                    }
                )
            ))
            .entrySet().stream()
            .map(entry -> {
                Map<String, Object> map = new HashMap<>();
                map.put("code", entry.getKey());
                map.put("inventory", entry.getValue().get("totalAmount"));
                map.put("drugSellingPrice", entry.getValue().get("sellingPrice"));
                return map;
            })
            .collect(Collectors.toList());
        return result;
    }

    /**
     * 处方流程状态数据写HIS
     * @param bo
     */
    @Override
    public Boolean writeStatusToHIS(DecPrescriptionDetailBo bo) {
        boolean b = false;
        //根据医院编码区分医院HIS
        String hospitalCode = bo.getHospitalCode();
        switch (hospitalCode){
            //中医院
            case ZY_Receive_Source:
                log.info("【中医院处方状态回写入口】");
                writeStatusToZYHIS(bo,b);
                break;
            //人民医院
            case RM_Receive_Source:
                log.info("【人民医院处方状态回写入口】");
                peopleHospitalHL7Service.writeStatusToRMHIS(bo,b);
                break;
            //妇幼保健院
            case FY_Receive_Source:
                log.info("【妇幼保健院处方状态回写入口】");
                writeStatusToFYHIS(bo,b);
                break;
            default:
                throw new ServiceException("医院编码有误未查询到该医院！");
        }
        return b;
    }

    /**
     * 处方状态回写妇幼保健院HIS
     * @param bo
     * @param b
     */
    private Boolean writeStatusToFYHIS(DecPrescriptionDetailBo bo, boolean b) {
        //post 接口请求
        HttpRequest httpRequest = HttpUtil.createPost("http://172.22.11.6:82/His2SPD/ZhiHuiZhongYaoFang/ZhiHuiZhongYaoFangAdviceState.ashx");
        Map<Object, Object> hashMap = new HashMap<>();
        int patientType;
        String regCode = null;
        if (StringUtils.isBlank(bo.getPrescriptionType())) {
            throw new ServiceException("处方状态回写妇幼保健院HIS接口失败,处方类型为空！");
        }
        if ("0".equals(bo.getPrescriptionType())) {
            patientType = 2;
            regCode = bo.getInpatientNo();
        } else if ("1".equals(bo.getPrescriptionType())) {
            patientType = 1;
            regCode = bo.getPatientVisitNo();
        }else {
            throw new ServiceException("处方状态回写妇幼保健院HIS接口失败,处方类型有误！");
        }
        // 修改后的逻辑
        Integer state = PENDING;
        if (ProcessStatus.CANCEL_PHARMACY[1].equals(bo.getCurrentStatusName())) {
            state = CANCELLED;
        }
        hashMap.put("patientType", patientType);
        hashMap.put("regCode", regCode);
        hashMap.put("billCode", bo.getPrescriptionNo());
        hashMap.put("state", state);
        httpRequest.body(JSONUtil.toJsonStr(hashMap));
        log.info("【处方状态回写妇幼保健院HIS请求体】:{}", hashMap);
        HttpResponse response = httpRequest.execute();
        if (response.isOk()) {
            //转换为map
            Map<String, Object> responseMap = JSONUtil.toBean(response.body(), Map.class);
            log.info("【处方状态回写妇幼保健院HIS响应体】:{}", responseMap);
            if (MapUtil.getInt(responseMap, "code").equals(0)){
                b = true;
                log.info("处方状态回写妇幼保健院HIS成功,处方号{}", bo.getPrescriptionNo());
            }else {
                log.error("处方状态回写妇幼保健院HIS失败,处方号{}", bo.getPrescriptionNo());
                throw new ServiceException("处方状态回写妇幼保健院HIS接口失败,报错信息：" +MapUtil.getStr(responseMap, "message"));
            }
        } else {
            throw new ServiceException("处方状态回写妇幼保健院HIS接口失败:" + response.getStatus() + ",请联系管理员检查网络等问题！");
        }
        return b;
    }

    /**
     * 处方状态回写中医院HIS
     * @param bo
     * @param b
     */
    private Boolean writeStatusToZYHIS(DecPrescriptionDetailBo bo,Boolean b) {
        //post 接口请求
        HttpRequest httpRequest = HttpUtil.createPost("http://172.22.11.4:9003/ZhiHuiZhongYaoFang/ZhiHuiZhongYaoFangAdviceState.ashx");
        Map<Object, Object> hashMap = new HashMap<>();
        int patientType;
        String regCode = null;
        if (StringUtils.isBlank(bo.getPrescriptionType())) {
            throw new ServiceException("处方状态回写中医院HIS接口失败,处方类型为空！");
        }
        if ("0".equals(bo.getPrescriptionType())) {
            patientType = 2;
            regCode = bo.getInpatientNo();
        } else if ("1".equals(bo.getPrescriptionType())) {
            patientType = 1;
            regCode = bo.getPatientVisitNo();
        }else {
            throw new ServiceException("处方状态回写中医院HIS接口失败,处方类型有误！");
        }
        // 修改后的逻辑
        Integer state = PENDING;
        if (ProcessStatus.CANCEL_PHARMACY[1].equals(bo.getCurrentStatusName())) {
            state = CANCELLED;
        }
        hashMap.put("patientType", patientType);
        hashMap.put("regCode", regCode);
        hashMap.put("billCode", bo.getPrescriptionNo());
        hashMap.put("state", state);
        httpRequest.body(JSONUtil.toJsonStr(hashMap));
        log.info("【处方状态回写中医院HIS请求体】:{}", hashMap);
        HttpResponse response = httpRequest.execute();
        if (response.isOk()) {
            //转换为map
            Map<String, Object> responseMap = JSONUtil.toBean(response.body(), Map.class);
            log.info("【处方状态回写中医院HIS响应体】:{}", responseMap);
            if (MapUtil.getInt(responseMap, "code").equals(200)){
                b = true;
                log.info("处方状态回写中医院HIS成功,处方号{}", bo.getPrescriptionNo());
            }else {
                log.error("处方状态回写中医院HIS失败,处方号{}", bo.getPrescriptionNo());
                throw new ServiceException("处方状态回写中医院HIS接口失败,报错信息：" +MapUtil.getStr(responseMap, "message"));
            }
        } else {
            throw new ServiceException("处方状态回写中医院HIS接口失败:" + response.getStatus() + ",请联系管理员检查网络等问题！");
        }
        return b;
    }

    @Override
    @Transactional
    public Boolean refundFlag(Map<String, Object> data) {
        log.info("【药房收到中医院需要作废的处方】:{}",data);
        String prescriptionNo = MapUtil.getStr(data, "prescriptionNo");
        if(StringUtils.isBlank(prescriptionNo)){
            throw new ServiceException("处方号为空!【必填项】");
        }
        String hospitalCode = MapUtil.getStr(data, "hospitalCode");
        if(StringUtils.isBlank(hospitalCode)){
            throw new ServiceException("医院编码为空!【必填项】");
        }
        if (!ZY_Receive_Source.equals(hospitalCode)){
            throw new ServiceException("来源方不明确!【必填项】");

        }
        return handleRefundFlag(prescriptionNo, ZY_Receive_Source_Name,ZY_Receive_Source);
    }


    private Boolean handleRefundFlag(String prescriptionNo, String hospitalName, String hospitalCode) {
        Boolean b = false;
        LambdaQueryWrapper<DecPrescriptionDetail> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(DecPrescriptionDetail::getHospitalCode,hospitalCode);
        wrapper.eq(DecPrescriptionDetail::getPrescriptionNo,prescriptionNo);
        DecPrescriptionDetail decPrescriptionDetail = decPrescriptionDetailMapper.selectOne(wrapper);
        if (decPrescriptionDetail != null){
            if (!(decPrescriptionDetail.getCurrentStatusName().equals(ProcessStatus.EXAMINE_PLAN[1]) || decPrescriptionDetail.getCurrentStatusName().equals(ProcessStatus.CANCEL_PHARMACY[1]))){
                throw new ServiceException("该处方状态不是待审核状态不能退费,处方号【"+prescriptionNo+"】！");
            }
            DecPrescriptionStatus decPrescriptionStatus = new DecPrescriptionStatus();
            decPrescriptionStatus.setHospitalName(hospitalName);
            decPrescriptionStatus.setHospitalCode(hospitalCode);
            decPrescriptionStatus.setPrescriptionNo(prescriptionNo);
            decPrescriptionStatus.setCurrentStatusCode(ProcessStatus.CANCEL[0]);
            decPrescriptionStatus.setCurrentStatusName(ProcessStatus.CANCEL[1]);
            decPrescriptionStatus.setPrescriptionDetailId(decPrescriptionDetail.getId());
            boolean b1 = decPrescriptionStatusMapper.insert(decPrescriptionStatus) > 0;
            decPrescriptionDetail.setCurrentStatusName(ProcessStatus.CANCEL[1]);
            boolean b2 = decPrescriptionDetailMapper.updateById(decPrescriptionDetail) > 0;
            if (!b1 || !b2){
                throw new ServiceException("处方号【"+prescriptionNo+"】退费失败,请联系药房管理人员！");
            }
            b = true;
            // 退药发送钉钉
            iSseService.sendDrugRepercussion(decPrescriptionDetail,"zyhis");
            log.info("【处方申请作废成功】处方号:{}",prescriptionNo);
        } else {
            throw new ServiceException("根据医院编码以及处方号【"+prescriptionNo+"】未查询到该处方！");
        }
        return b;
    }


    @SneakyThrows
    @Override
    @Transactional
    public String refundFlagRM(String xmlBody) {
        try {
            log.info("【药房收到人民医院需要作废的处方】:{}",xmlBody);
            boolean hasDeclaration = xmlBody.trim().startsWith("<POOR_IN200901UV");
            if (!hasDeclaration){
                return ackXmlBuilder.buildAck("AE","","XML格式错误,请检查!");
            }
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new ByteArrayInputStream(xmlBody.getBytes(StandardCharsets.UTF_8)));
            XPath xpath = XPathFactory.newInstance().newXPath();
            String prescriptionNo = (String) xpath.compile("//*[local-name()='observationRequest']/*[local-name()='id']/*[local-name()='item']/@extension").evaluate(doc, XPathConstants.STRING);
            String payRefund = (String) xpath.compile("//*[local-name()='processStep']/*[local-name()='code']/@code").evaluate(doc, XPathConstants.STRING);
            String value = (String) xpath.compile("//*[local-name()='processStep']/*[local-name()='code']/*[local-name()='displayName']/@value").evaluate(doc, XPathConstants.STRING);
            if (StringUtils.isBlank(prescriptionNo) || StringUtils.isBlank(payRefund) || StringUtils.isBlank(value)){
                return ackXmlBuilder.buildAck("AE","","人民医院退费标识接口失败,参数有误！");
            }
            if (!"payRefund".equals(payRefund)){
                return ackXmlBuilder.buildAck("AE","","人民医院退费标识接口失败,退费标识有误！");
            }
            LambdaQueryWrapper<DecPrescriptionDetail> wrapper = Wrappers.lambdaQuery();
            wrapper.eq(DecPrescriptionDetail::getHospitalCode,RM_Receive_Source);
            wrapper.eq(DecPrescriptionDetail::getPrescriptionNo,prescriptionNo);
            DecPrescriptionDetail decPrescriptionDetail = decPrescriptionDetailMapper.selectOne(wrapper);
            if (decPrescriptionDetail != null){
                if (decPrescriptionDetail.getCurrentStatusName().equals(ProcessStatus.EXAMINE_PASS[1])){
                    return ackXmlBuilder.buildAck("AA","","该处方状态已审核不能退费,处方号【"+prescriptionNo+"】！");
                }
                DecPrescriptionStatus decPrescriptionStatus = new DecPrescriptionStatus();
                decPrescriptionStatus.setHospitalName(RM_Receive_Source_Name);
                decPrescriptionStatus.setHospitalCode(RM_Receive_Source);
                decPrescriptionStatus.setPrescriptionNo(prescriptionNo);
                decPrescriptionStatus.setCurrentStatusCode(ProcessStatus.CANCEL[0]);
                decPrescriptionStatus.setCurrentStatusName(ProcessStatus.CANCEL[1]);
                decPrescriptionStatus.setPrescriptionDetailId(decPrescriptionDetail.getId());
                boolean b1 = decPrescriptionStatusMapper.insert(decPrescriptionStatus) > 0;
                decPrescriptionDetail.setCurrentStatusName(ProcessStatus.CANCEL[1]);
                decPrescriptionDetail.setRealtimeStatus(ProcessStatus.CANCEL[1]);
                boolean b2 = decPrescriptionDetailMapper.updateById(decPrescriptionDetail) > 0;
                if (!b1 || !b2){
                    TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
                    return ackXmlBuilder.buildAck("AE","","处方号【"+prescriptionNo+"】处方作废失败,请务必联系药房管理人员！");
                }
                // 退药发送钉钉
                iSseService.sendDrugRepercussion(decPrescriptionDetail,"rmhis");
                log.info("【处方申请作废成功】处方号:{}",prescriptionNo);
                return ackXmlBuilder.buildAck("AA",String.valueOf(decPrescriptionDetail.getId()),"处方申请作废成功处方号:"+prescriptionNo);
            } else {
                return ackXmlBuilder.buildAck("AE","","根据医院编码以及处方号【"+prescriptionNo+"】未查询到该处方！");
            }
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return ackXmlBuilder.buildAck("AE","",e.getMessage());
        }
    }

    @Override
    @Transactional
    public Boolean updateInfo(Map<String, Object> data) {

        // 获取输入数据
        String prescriptionNo = MapUtil.getStr(data, "prescriptionNo");
        String receiveSource = MapUtil.getStr(data, "receiveSource");
        String hospitalName = MapUtil.getStr(data, "hospitalName");
        String hospitalCode = MapUtil.getStr(data, "hospitalCode");
        // 代煎付数  用来后补代煎费计算价格使用
        String daijianPairs = MapUtil.getStr(data, "daijianPairs");

        // 验证输入数据
        validateInputData(data, prescriptionNo, receiveSource, hospitalName, hospitalCode, daijianPairs);

        // 查询处方
        List<DecPrescription> prescriptions = decPrescriptionMapper.selectList(
            new LambdaQueryWrapper<DecPrescription>()
                .eq(DecPrescription::getPrescriptionNo, prescriptionNo)
                .eq(DecPrescription::getReceiveHospital, hospitalName));

        if (CollectionUtils.isEmpty(prescriptions)) {
            throw new ServiceException("没有找到处方 【" + prescriptionNo + "】");
        }

        // 更新处方状态
        DecPrescription decPrescription = prescriptions.get(0);
        try {
            List<DecPrescriptionDetail> details = decPrescriptionDetailMapper.selectList(
                new LambdaQueryWrapper<DecPrescriptionDetail>()
                    .eq(DecPrescriptionDetail::getPrescriptionNo, prescriptionNo)
                    .eq(DecPrescriptionDetail::getPrescriptionType,MapUtil.getStr(data, "prescriptionType"))
                    .eq(DecPrescriptionDetail::getHospitalCode, MapUtil.getStr(data, "hospitalCode")));


            if (!CollectionUtils.isEmpty(details)) {
                DecPrescriptionDetail update = details.get(0);
                DecPrescriptionDetail decPrescriptionDetail = new DecPrescriptionDetail();
                BeanUtil.fillBeanWithMap(data, decPrescriptionDetail, true);

                Boolean isZero = BigDecimal.ZERO.compareTo(decPrescriptionDetail.getDecoctMoney()) == 0;
//                String remark = new BigDecimal(daijianPairs).compareTo(BigDecimal.ZERO) == -1 ?  : "HIS不代煎转代煎";
//                String isdaijian = isZero ? "0" : "1";

                // 总代煎数量
                BigDecimal totaldaojian  = new BigDecimal(update.getDaijianPairs()).add(new BigDecimal(daijianPairs));
                // 更新代煎和不代煎状态以及代煎费
                Map<String, Object> receiveData1 = new HashMap<>(decPrescription.getReceiveData1());
                String isdaijian = totaldaojian.compareTo(BigDecimal.ZERO) == 1 ? "1" : "0";
                boolean min = totaldaojian.compareTo(BigDecimal.ZERO) != -1;
                boolean max = totaldaojian.compareTo(new BigDecimal(update.getPairs())) != 1;
                if (min && max) {
                    DecPrescriptionRecord decPrescriptionRecord = new DecPrescriptionRecord();
                    decPrescriptionRecord.setPrescriptionNo(prescriptionNo);
                    decPrescriptionRecord.setHospitalName(hospitalName);
                    decPrescriptionRecord.setHospitalCode(hospitalCode);
                    decPrescriptionRecord.setCreateTime(new Date());
                    decPrescriptionRecord.setHistoryDecoctMoney(update.getDecoctMoney());

                    decPrescriptionRecord.setHistoryIsdaijian(update.getIsdaijian());
                    decPrescriptionRecord.setNewIsdaijian(isdaijian);
                    decPrescriptionRecord.setHistoryTotalAmount(update.getTotalAmount());
                    decPrescriptionRecord.setRemark("HIS后补煎药费  付数："+daijianPairs);

                    receiveData1.put("isdaijian", isdaijian);

                    //
//                    boolean b = new BigDecimal(daijianPairs).compareTo(BigDecimal.ZERO) == -1;
                    BigDecimal totalAmount = update.getTotalAmount().add(new BigDecimal(daijianPairs).multiply(decPrescriptionDetail.getDecoctMoney()));
//                    BigDecimal totalAmount = b ?
//                        update.getTotalAmount().subtract(update.getDecoctMoney().multiply(new BigDecimal(update.getPairs()))):
//                        update.getTotalAmount().add(decPrescriptionDetail.getDecoctMoney().multiply(new BigDecimal(update.getPairs())));

                    // 总代煎价格
//                    BigDecimal multiply = totaldaojian.multiply(decPrescriptionDetail.getDecoctMoney());
                    BigDecimal decoctMoney = update.getDecoctMoney().add(new BigDecimal(daijianPairs).multiply(decPrescriptionDetail.getDecoctMoney()));
                    decPrescriptionRecord.setNewTotalAmount(totalAmount);
                    decPrescriptionRecord.setNewDecoctMoney(decoctMoney);
                    update.setTotalAmount(totalAmount);
                    receiveData1.put("totalAmount",totalAmount);
                    // 计算总价
                    receiveData1.put("decoctMoney", decoctMoney);
                    decPrescription.setReceiveData1(receiveData1);
                    update.setIsdaijian(isdaijian);
                    update.setDecoctMoney(decoctMoney);
                    update.setDaijianPairs(totaldaojian.longValue());
                    decPrescriptionRecordMapper.insert(decPrescriptionRecord);
                    decPrescriptionMapper.updateById(decPrescription);
                    decPrescriptionDetailMapper.updateById(update);
                    log.info("后补成功，处方号{}",prescriptionNo);
                    // 后补代煎费发送钉钉
                    iSseService.sendNotificationLater(update);
                }else {
                    log.error("后补失败，处方{}代煎付数传入有误,总代煎付数大于总付数/小于0",prescriptionNo);
                    throw new ServiceException("后补失败，处方【"+prescriptionNo+"】代煎付数传入有误,总代煎付数大于总付数/小于0");
                }
            }
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        return true;
    }



    @Override
    public List<Map<String, Object>> checkCompatibility(List<Map<String, String>> drugList) {
        List<Map<String, Object>> violations = new ArrayList<>();

        if (drugList == null || drugList.isEmpty()) {
            throw new IllegalArgumentException("药材列表不能为空");
        }

        // 提取有效药材，并建立名称到药材的映射
        List<Map<String, String>> validDrugs = drugList.stream()
            .filter(drug -> StringUtils.isNotBlank(drug.get("name")) && !"null".equalsIgnoreCase(drug.get("name")))
            .collect(Collectors.toList());

        if (validDrugs.isEmpty()) {
            throw new IllegalArgumentException("药材列表不能全部为空或无效值");
        }

        // 建立名称到药材的映射（方便快速查找）
        Map<String, Map<String, String>> nameToDrugMap = validDrugs.stream()
            .collect(Collectors.toMap(
                drug -> drug.get("name"),
                drug -> drug
            ));

        // 提取药材名称列表
        List<String> drugNames = new ArrayList<>(nameToDrugMap.keySet());

        // 检查十八反
        checkContradictions(nameToDrugMap, drugNames, SHI_BA_FAN, violations, "十八反");

        // 检查十九畏
        checkContradictions(nameToDrugMap, drugNames, SHI_JIU_WEI, violations, "十九畏");

        return violations;
    }

    private static void checkContradictions(Map<String, Map<String, String>> nameToDrugMap,
                                            List<String> drugNames,
                                            Map<String, List<String>> contradictionMap,
                                            List<Map<String, Object>> violations,
                                            String contradictionType) {
        // 用于去重，避免重复记录相同的冲突对（A-B 和 B-A 视为相同）
        Set<String> recordedPairs = new HashSet<>();

        for (String herb : drugNames) {
            if (contradictionMap.containsKey(herb)) {
                List<String> conflictingHerbs = contradictionMap.get(herb);
                for (String conflictingHerb : conflictingHerbs) {
                    if (drugNames.contains(conflictingHerb)) {
                        // 生成唯一键，用于去重
                        String pairKey = herb + "|" + conflictingHerb;
                        String reversePairKey = conflictingHerb + "|" + herb;

                        // 如果这对冲突还没有记录过
                        if (!recordedPairs.contains(pairKey) && !recordedPairs.contains(reversePairKey)) {
                            // 记录冲突对
                            Map<String, Object> violation = new HashMap<>();
                            violation.put("herb1", nameToDrugMap.get(herb));
                            violation.put("herb2", nameToDrugMap.get(conflictingHerb));
                            violation.put("contradiction", contradictionType);
                            violations.add(violation);

                            // 标记这对冲突已经记录
                            recordedPairs.add(pairKey);
                        }
                    }
                }
            }
        }
    }
    /**
     * 将违规信息格式化为字符串
     */
    private static String formatViolations(Map<String, List<String>> violations) {
        if (violations.isEmpty()) {
            return null;
        }

        StringBuilder result = new StringBuilder("发现以下配伍禁忌:");
        for (Map.Entry<String, List<String>> entry : violations.entrySet()) {
            String herbPair = entry.getKey();
            String contradictionType = entry.getValue().get(0);
            result.append("- ").append(herbPair).append(": ").append(contradictionType).append("\n");
        }
        return result.toString().trim();
    }


    private void validateInputData(Map<String, Object> data, String prescriptionNo, String receiveSource, String hospitalName, String hospitalCode,String daijianPairs) {
        Map<String, Object> baseInfo = new HashMap<>(data);
        baseInfo.remove("drugInfo");

        if (CollUtil.isEmpty(baseInfo)) {
            throw new ServiceException("处方基本数据为空!【必填项】");
        }

        if (StringUtils.isBlank(receiveSource) || !(PT_Receive_Source.equals(receiveSource) || HIS_RM_Receive_Source.equals(receiveSource))){
            throw new ServiceException("来源方不明确!【必填项】");
        }

        if (StringUtils.isBlank(prescriptionNo)) {
            throw new ServiceException("处方号为空!【必填项】");
        }

        if (StringUtils.isBlank(MapUtil.getStr(baseInfo, "prescriptionType"))) {
            throw new ServiceException("处方类型(门诊、住院)为空!【必填项】");
        }

        if (StringUtils.isBlank(hospitalCode)) {
            throw new ServiceException("医院编码为空!【必填项】");
        }
        if (StringUtils.isBlank(daijianPairs)) {
            throw new ServiceException("代煎付数为空!【必填项】");
        }


    }

}
