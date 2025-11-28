package com.ruoyi.dec.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.ruoyi.common.exception.ServiceException;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.utils.redis.RedisUtils;
import com.ruoyi.dec.common.constants.ProcessStatus;
import com.ruoyi.dec.data.domain.PdaInfoBo;
import com.ruoyi.dec.data.service.IInteractiveDataService;
import com.ruoyi.dec.domain.*;
import com.ruoyi.dec.domain.bo.DeviceCommandsBo;
import com.ruoyi.dec.domain.vo.*;
import com.ruoyi.dec.mapper.*;
import com.ruoyi.dec.service.IDeviceCommandsService;
import com.ruoyi.dec.service.IDeviceDynamicDataService;
import com.ruoyi.dec.service.ISseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;
import com.ruoyi.dec.service.IDecPrescriptionDetailService;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import static com.ruoyi.dec.util.pinyin4j.getFirstLetter;

/**
 * 处方详情Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-15
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class DecPrescriptionDetailServiceImpl implements IDecPrescriptionDetailService {

    private final DecPrescriptionDetailMapper baseMapper;

    private final DecPrescriptionDrugMapper decPrescriptionDrugMapper;
    @Resource
    private  DecOutWarehouseMapper dutWarehouseMapper;
    @Resource
    private DecPrescriptionStatusMapper prescriptionStatusMapper;
    @Resource
    private DecInventoryMapper inventoryMapper;
    private final IInteractiveDataService iInteractiveDataService;

    private final IDeviceCommandsService iDeviceCommandsService;
    private final IDeviceDynamicDataService iDeviceDynamicDataService;
    @Resource
    private final DeviceDynamicDataMapper deviceDynamicDataMapper;

    private final DecPrintRecordMapper decPrintRecordMapper;

    private final ISseService sseService;

    private final DecPurchaseInventoryMapper decPurchaseInventoryMapper;
    //中医院
    private final static String ZY_Receive_Source = "49409956437082811A2101";
    private final static String ZY_Receive_Source_Name = "金乡县中医医院";

    // 定义禁止前台确认的状态集合
    private static final Set<String> FORBIDDEN_STATUSES = new HashSet<>(
        Arrays.asList(
            ProcessStatus.EXAMINE_PLAN[1],
            ProcessStatus.CANCEL[1],
            ProcessStatus.CANCEL_PHARMACY[1],
            ProcessStatus.EXPRESS_PLAN[1],
            ProcessStatus.EXPRESS_END[1],
            ProcessStatus.DELIVERY_PLAN[1],
            ProcessStatus.DELIVERY_END[1],
            ProcessStatus.SELF_PLAN[1],
            ProcessStatus.SELF_END[1]
        )
    );
    //获取配置文件数据
    @Value("${toOther.dispensing}")
    private Boolean dispensing;


    /**
     * 查询处方详情
     */
    @Override
    public DecPrescriptionDetailVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询处方详情列表
     */
    @Override
    public TableDataInfo<DecPrescriptionDetailVo> queryPageList(DecPrescriptionDetailBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecPrescriptionDetail> lqw = buildQueryWrapper(bo);
        Page<DecPrescriptionDetailVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);

        // 1. 批量获取所有处方编号
        Set<String> prescriptionNos = result.getRecords().stream()
            .map(DecPrescriptionDetailVo::getPrescriptionNo)
            .collect(Collectors.toSet());

        if (!prescriptionNos.isEmpty()) {
            // 2. 批量查询所有打印记录并转换为Map结构
            Map<String, Map<String, Long>> printCountMap = decPrintRecordMapper.selectBatchPrintCounts(prescriptionNos)
                .stream()
                .collect(Collectors.groupingBy(
                    record -> (String) record.get("prescription_no"),
                    Collectors.toMap(
                        record -> (String) record.get("code"),
                        record -> ((Number) record.get("count")).longValue()
                    )
                ));

            // 3. 设置打印次数到VO对象
            result.getRecords().forEach(vo -> {
                Map<String, Long> counts = printCountMap.getOrDefault(vo.getPrescriptionNo(), Collections.emptyMap());
                vo.setCaptured(String.valueOf(counts.getOrDefault("抓药单", 0L)));
                vo.setPrescription(String.valueOf(counts.getOrDefault("处方笺", 0L)));
                vo.setMedication(String.valueOf(counts.getOrDefault("服药单", 0L)));
                vo.setInternal(String.valueOf(counts.getOrDefault("服药单内包装", 0L)));
            });
        }

        // 获取分页数据中的设备 ID 列表
        List<String> deviceIds = result.getRecords().stream()
            .map(DecPrescriptionDetailVo::getDevice)
            .filter(device -> device != null)
            .distinct()
            .collect(Collectors.toList());
        // 查询设备的最新温度数据
        if (!deviceIds.isEmpty()) {
            List<DeviceDynamicData>latestTemps = deviceDynamicDataMapper.selectLatestTempByDevice(deviceIds);
            Map<String, DeviceDynamicData> deviceTempMap = latestTemps.stream()
                .filter(data -> data.getTemp() != null) // 过滤掉 temp 为 null 的记录
                .collect(Collectors.toMap(
                    DeviceDynamicData::getDevice, // 设备 ID
                    data -> new DeviceDynamicData(data.getId(),data.getDevice(),data.getTemp(), data.getStatus(),data.getMakeTime(),data.getRemark()) // 封装为 DeviceInfo
                ));

            //将温度数据填充到分页结果中
            result.getRecords().forEach(vo -> {
                // 检查处方实时状态是否为 "煎煮中"
                if (ProcessStatus.DECOCTION_IN[1].equals(vo.getRealtimeStatus())) {
                    // 获取设备 ID
                    String deviceId = vo.getDevice();
                    if (deviceTempMap.containsKey(deviceId)) {
                        DeviceDynamicData devicedynamicdata = deviceTempMap.get(deviceId);
                        vo.setDeviceDynamicData(devicedynamicdata); // 填充温度数据
                    }
                }
            });

        }
        return TableDataInfo.build(result);
    }

    /**
     * 查询处方详情列表
     */
    @Override
    public List<DecPrescriptionDetailVo> queryList(DecPrescriptionDetailBo bo) {
        LambdaQueryWrapper<DecPrescriptionDetail> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecPrescriptionDetail> buildQueryWrapper(DecPrescriptionDetailBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecPrescriptionDetail> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getPrescriptionNo()), DecPrescriptionDetail::getPrescriptionNo, bo.getPrescriptionNo());
        lqw.eq(StringUtils.isNotBlank(bo.getMedicalRecordNo()), DecPrescriptionDetail::getMedicalRecordNo, bo.getMedicalRecordNo());
        lqw.eq(StringUtils.isNotBlank(bo.getAddressId()), DecPrescriptionDetail::getAddressId, bo.getAddressId());
        lqw.like(StringUtils.isNotBlank(bo.getHospitalName()), DecPrescriptionDetail::getHospitalName, bo.getHospitalName());
        lqw.like(StringUtils.isNotBlank(bo.getPatientName()), DecPrescriptionDetail::getPatientName, bo.getPatientName());
        lqw.like(StringUtils.isNotBlank(bo.getDeptName()), DecPrescriptionDetail::getDeptName, bo.getDeptName());

        lqw.like(StringUtils.isNotBlank(bo.getDoctorName()), DecPrescriptionDetail::getDoctorName, bo.getDoctorName());
        if (StringUtils.isNotBlank(bo.getPatientPhone())) {
            lqw.and(wrapper -> wrapper
                .eq(DecPrescriptionDetail::getPatientPhone, bo.getPatientPhone())
                .or()
                .eq(DecPrescriptionDetail::getPatientCardId, bo.getPatientPhone())
                .or()
                .eq(DecPrescriptionDetail::getPrescriptionNo, bo.getPatientPhone())
            );
        }
        if (StringUtils.isNotEmpty(bo.getRealtimeStatusList())) {
            // 原始状态列表
            List<String> statusList = Arrays.asList(bo.getRealtimeStatusList().split(","));

            // 检查是否包含"已确认"
            if (statusList.contains("已确认")) {
                // 如果包含"已确认"，添加额外的状态
                List<String> additionalStatuses = Arrays.asList(
                    "待发货", "已发货", "待配送", "已配送", "待自提", "已自提"
                );

                // 合并原始状态和额外状态
                List<String> combinedStatuses = new ArrayList<>(statusList);
                combinedStatuses.addAll(additionalStatuses);

                // 使用合并后的状态列表构建查询条件
                lqw.in(DecPrescriptionDetail::getRealtimeStatus, combinedStatuses);
            } else {
                // 如果不包含"已确认"，只使用原始状态
                lqw.in(DecPrescriptionDetail::getRealtimeStatus, statusList);
            }
        }
        lqw.eq(StringUtils.isNotBlank(bo.getPrescriptionType()), DecPrescriptionDetail::getPrescriptionType, bo.getPrescriptionType());
        lqw.eq(StringUtils.isNotBlank(bo.getPatientCardId()), DecPrescriptionDetail::getPatientCardId, bo.getPatientCardId());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrentStatusName()), DecPrescriptionDetail::getCurrentStatusName, bo.getCurrentStatusName());
        lqw.eq(StringUtils.isNotBlank(bo.getDecoctionPlan()), DecPrescriptionDetail::getPatientSex, bo.getPatientSex());
        lqw.eq(StringUtils.isNotBlank(bo.getRealtimeStatus()), DecPrescriptionDetail::getRealtimeStatus, bo.getRealtimeStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getIsdaijian()), DecPrescriptionDetail::getIsdaijian, bo.getIsdaijian());
        if(StringUtils.isNotEmpty(bo.getAddressIds())){
            lqw.in(StringUtils.isNotEmpty(bo.getAddressIds()),DecPrescriptionDetail::getAddressId,Arrays.asList(bo.getAddressIds().split(",")));
        }

        // 开方时间
        if(StringUtils.isNotEmpty(bo.getBeginTime()) && StringUtils.isNotEmpty(bo.getEndTime())){
            lqw.between(bo.getBeginTime() != null && bo.getEndTime() != null,
                DecPrescriptionDetail::getPrescriptionTime, bo.getBeginTime(), bo.getEndTime() );
        }
        // 处理时间
        if(StringUtils.isNotEmpty(bo.getBeginUpdateTime()) && StringUtils.isNotEmpty(bo.getEndUpdateTime())){
            lqw.between(bo.getBeginUpdateTime() != null && bo.getEndUpdateTime() != null,
                DecPrescriptionDetail::getUpdateTime, bo.getBeginUpdateTime(), bo.getEndUpdateTime() );
        }

        if(StringUtils.isNotEmpty(bo.getPrescriptionStatus())){
            if(StringUtils.equals("1",bo.getPrescriptionStatus())){
                lqw.notIn(DecPrescriptionDetail::getCurrentStatusName,"药房作废","作废");
            }else if(StringUtils.equals("2",bo.getPrescriptionStatus())){
                lqw.in(DecPrescriptionDetail::getCurrentStatusName,"药房作废","作废");
            }
        }
        if(StringUtils.equals(bo.getCurrentStatusName(),"已审核")){
            lqw.orderByDesc(DecPrescriptionDetail::getUpdateTime);
        }else{
            lqw.orderByDesc(DecPrescriptionDetail::getPrescriptionTime);
        }
        setSelect(lqw);
        return lqw;
    }

    private void setSelect(LambdaQueryWrapper<DecPrescriptionDetail> lqw){
        // 指定要查询的字段
        lqw.select(
            DecPrescriptionDetail::getId,
            DecPrescriptionDetail::getPrescriptionNo,
            DecPrescriptionDetail::getHospitalName,
            DecPrescriptionDetail::getDeptName,
            DecPrescriptionDetail::getPatientName,
            DecPrescriptionDetail::getPatientSex,
            DecPrescriptionDetail::getPatientAge,
            DecPrescriptionDetail::getPatientPhone,
            DecPrescriptionDetail::getPrescriptionTime,
            DecPrescriptionDetail::getUpdateTime,
            DecPrescriptionDetail::getDoctorName,
            DecPrescriptionDetail::getIsdaijian,
            DecPrescriptionDetail::getDiagName,
            DecPrescriptionDetail::getWesDiagName,
            DecPrescriptionDetail::getDeliveryMode,
            DecPrescriptionDetail::getCurrentStatusName,
            DecPrescriptionDetail::getRealtimeStatus,
            DecPrescriptionDetail::getUpdateBy,
            DecPrescriptionDetail::getExamineFeedback,
            DecPrescriptionDetail::getTotalAmount,
            DecPrescriptionDetail::getDecoctMoney,
            DecPrescriptionDetail::getAdjustMoney,
            DecPrescriptionDetail::getIsdaijian,
            DecPrescriptionDetail::getPairs,
            DecPrescriptionDetail::getUsemethod,
            DecPrescriptionDetail::getTakeMode,
            DecPrescriptionDetail::getFrequency,
            DecPrescriptionDetail::getMedicalRecordNo,
            DecPrescriptionDetail::getProcessType,
            DecPrescriptionDetail::getDecoctionPlan,
            DecPrescriptionDetail::getAddressId,
            DecPrescriptionDetail::getRecordcode,
            DecPrescriptionDetail::getDevice,
            DecPrescriptionDetail::getWesDiagCode,
            DecPrescriptionDetail::getDiagCode,
            DecPrescriptionDetail::getInpatientNo,
            DecPrescriptionDetail::getPatientCardId,
            DecPrescriptionDetail::getPatientVisitNo,
            DecPrescriptionDetail::getUsequantity,
            DecPrescriptionDetail::getSoakWater,
            DecPrescriptionDetail::getSoakTime,
            DecPrescriptionDetail::getPrescriptionRemark,
            DecPrescriptionDetail::getWardName,
            DecPrescriptionDetail::getBedNo,
            DecPrescriptionDetail::getIsSending,
            DecPrescriptionDetail::getInvoiceNumber,
            DecPrescriptionDetail::getDaijianPairs
//            DecPrescriptionDetail::getVisDocsign
        );
    }
    /**
     * 新增处方详情
     */
    @Override
    public Boolean insertByBo(DecPrescriptionDetailBo bo) {
        DecPrescriptionDetail add = BeanUtil.toBean(bo, DecPrescriptionDetail.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    // 处方审核发药
    @Override
    @Transactional
    public Boolean updateByBo(DecPrescriptionDetailBo bo) {
        DecPrescriptionDetailBo detailBo = new DecPrescriptionDetailBo();
        detailBo.setId(bo.getId());
        LambdaQueryWrapper<DecPrescriptionDetail> lqw1 = buildQueryWrapper(detailBo);
        DecPrescriptionDetailVo listDeta = baseMapper.selectVoById(bo.getId());

        // 查询处方流程状态
        List<DecPrescriptionStatusVo> decPrescriptionStatusVos = prescriptionStatusMapper.selectVoList(
            new LambdaQueryWrapper<DecPrescriptionStatus>()
                .eq(DecPrescriptionStatus::getPrescriptionDetailId, bo.getId())
        );

        // 检查是否存在审核通过的状态
        boolean hasExaminePass = decPrescriptionStatusVos.stream()
            .filter(Objects::nonNull)
            .anyMatch(x -> ProcessStatus.EXAMINE_PASS[0].equals(x.getCurrentStatusCode()));

        boolean hasPharmacyTransition = decPrescriptionStatusVos.stream()
            .filter(Objects::nonNull)
            .anyMatch(x -> ProcessStatus.CANCEL_PHARMACY[0].equals(x.getCurrentStatusCode()));

        if(hasPharmacyTransition){
            return true;
        }
        log.info("【修改处方详情入参】：{}", bo);
        DecPrescriptionDetail update = BeanUtil.toBean(bo, DecPrescriptionDetail.class);
        DecPrescriptionDrug de1 = new DecPrescriptionDrug();
        de1.setPrescriptionDetailId(bo.getId());
        List<DecPrescriptionDrug> list = decPrescriptionDrugMapper.selectDecPrescriptionDrugBoList(de1); //查询处方药品

        // 审核通过
        boolean isExaminePassTransition = ProcessStatus.EXAMINE_PASS[1].equals(bo.getCurrentStatusName())
            && !ProcessStatus.EXAMINE_PASS[1].equals(listDeta.getCurrentStatusName());
        // 药房退药
        boolean isCancelPharmacyTransition = ProcessStatus.CANCEL_PHARMACY[1].equals(bo.getCurrentStatusName())
            && !ProcessStatus.CANCEL_PHARMACY[1].equals(listDeta.getCurrentStatusName());

        if (isExaminePassTransition) {
            if (hasExaminePass) {
                return true;
            }

            // 为每个药材ID创建锁
            Set<Long> drugInventoryIds = list.stream()
                .map(DecPrescriptionDrug::getInventoryId)
                .collect(Collectors.toSet());

            // 获取所有需要的锁
            Map<Long, String> lockKeys = new HashMap<>();
            try {
                // 尝试获取所有相关药材的锁
                for (Long inventoryId : drugInventoryIds) {
                    String lockKey = "drug:inventory:lock:" + inventoryId;
                    String requestId = UUID.randomUUID().toString();
                    lockKeys.put(inventoryId, requestId);

                    // 尝试获取锁
                    boolean locked = RedisUtils.setObjectIfAbsent(lockKey, requestId, Duration.ofSeconds(2));
                    if (!locked) {
                        throw new ServiceException("系统繁忙，请稍后再试");
                    }
                }

                // 审核通过需要添加的出库记录
                List<DecOutWarehouse> decOutWarehouseList = new ArrayList<>();
                // 审核通过需要修改库存的数据集
                Map<Long, DecInventory> inventoryMap = new HashMap<>();
                // 审核通过需要修改库存的集采数据集Amount
                Map<Long, DecPurchaseInventory> purchaseInventoryMap = new HashMap<>();

                for (DecPrescriptionDrug drug : list) {
                    // 处理库存
                    DecInventory inventory = handleKuCunWithOptimisticLock(drug, bo,"2");

                    if (inventoryMap.containsKey(drug.getInventoryId())) {
                        DecInventory existingInventory = inventoryMap.get(drug.getInventoryId());
                        existingInventory.setDrugAmount(existingInventory.getDrugAmount().subtract(drug.getDrugAmount()));
                    } else {
                        inventoryMap.put(drug.getInventoryId(), inventory);
                    }

                    if (inventory.getDrugType().equals("5") || inventory.getDrugType().equals("6")) {
                        DecPurchaseInventory decInventory = handlePurchaseWithOptimisticLock(drug, bo,"2");
                        if (purchaseInventoryMap.containsKey(drug.getInventoryId())) {
                            DecPurchaseInventory existingInventory = purchaseInventoryMap.get(drug.getInventoryId());
                            existingInventory.setDrugAmount(existingInventory.getDrugAmount().subtract(drug.getDrugAmount()));
                        } else {
                            purchaseInventoryMap.put(drug.getInventoryId(), decInventory);
                        }
                    }

                    // 增加出库记录
                    DecOutWarehouse outWarehouse = dutWarehouseinsert(drug, bo, inventory);
                    decOutWarehouseList.add(outWarehouse);
                }

                log.info("【审核通过修改库存的记录】：{}", inventoryMap.values());
                log.info("【审核通过的出库记录】：{}", decOutWarehouseList);

                // 批量更新库存
                for (DecInventory inventory : inventoryMap.values()) {
                    int affectedRows = inventoryMapper.updateByIdWithOptimisticLock(inventory);
                    if (affectedRows == 0) {
                        throw new ServiceException(inventory.getDrugName()+ "库存更新失败，可能已被其他操作修改，请重试");
                    }
                }

                dutWarehouseMapper.insertBatch(decOutWarehouseList);

                if (CollectionUtils.isNotEmpty(purchaseInventoryMap.values())) {
                    for (DecPurchaseInventory purchaseInventory : purchaseInventoryMap.values()) {
                        int affectedRows = decPurchaseInventoryMapper.updateByIdWithOptimisticLock(purchaseInventory);
                        if (affectedRows == 0) {
                            throw new ServiceException(purchaseInventory.getDrugName()+"集采库存更新失败，可能已被其他操作修改，请重试");
                        }
                    }
                }
                // == 关键：捕获重复审核 ==
                try {
                // 审核通过添加流程状态【已审核、待配药】
                    prescriptionStatusMapper.insert(handleStatus(bo, ProcessStatus.EXAMINE_PASS));
                    prescriptionStatusMapper.insert(handleStatus(bo, ProcessStatus.DISPENS_PLAN));

                } catch (DuplicateKeyException e) {
                    log.warn("处方 {} 已审核过（数据库唯一索引命中）", bo.getId());
                    return true;  // 已审核过，直接返回，不再继续执行发药流程
                }
                update.setCurrentStatusName(ProcessStatus.EXAMINE_PASS[1]);
                update.setRealtimeStatus(ProcessStatus.DISPENS_PLAN[1]);
             } finally {
                // 释放所有获取的锁
                for (Map.Entry<Long, String> entry : lockKeys.entrySet()) {
                    String lockKey = "drug:inventory:lock:" + entry.getKey();
                    String requestId = entry.getValue();
                    // 确保只有锁的持有者才能释放锁
                    if (requestId.equals(RedisUtils.getCacheObject(lockKey))) {
                        RedisUtils.deleteObject(lockKey);
                    }
                }
            }
        }

        update.setUpdateBy(LoginHelper.getUsername());
        update.setUpdateTime(new Date());
        validEntityBeforeSave(update);
        Boolean b = baseMapper.updateById(update) > 0;
        log.info("【是否开启发药通知开关】：{}", dispensing);

        if (isCancelPharmacyTransition) {
            // 作废添加流程状态
            prescriptionStatusMapper.insert(handleStatus(bo, ProcessStatus.CANCEL_PHARMACY));
            // 退药补库存把库存加上
            if(StringUtils.isNotEmpty(bo.getBackType()) && StringUtils.equals("1",bo.getBackType())){
                backOutWarehouse(bo,list);
            }
        }

        if (b && dispensing) {
            log.info("【处方详情】前端入参处方状态：{},数据库处方状态：{}", bo.getCurrentStatusName(), listDeta.getCurrentStatusName());
            if (b && (isExaminePassTransition || isCancelPharmacyTransition)) {
                try {
                    log.info("【处方详情】处方号：{}是审核发药开始通知HIS", bo.getPrescriptionNo());
                    iInteractiveDataService.writeStatusToHIS(bo);
                } catch (Exception e) {
                    throw new ServiceException(e.getMessage());
                }

                // his返回成功再执行发送钉钉
                if (isCancelPharmacyTransition) {
//                    // 作废添加流程状态
//                    prescriptionStatusMapper.insert(handleStatus(bo, ProcessStatus.CANCEL_PHARMACY));
//                    // 退药补库存把库存加上
//                    if(StringUtils.isNotEmpty(bo.getBackType()) && StringUtils.equals("1",bo.getBackType())){
//                        backOutWarehouse(bo,list);
//                    }
                    try {
                        // 退药发送钉钉
                        sseService.sendDrugRepercussion(update, "zh");
                    } catch (Exception e) {
                        // 不抛出异常，避免影响主流程
                        log.error("退药钉钉通知发送失败", e);
                    }
                }
            } else {
                log.info("【处方详情】处方号：{}不是审核发药不通知HIS", bo.getPrescriptionNo());
            }
        }
        return b;
    }



    private void backOutWarehouse(DecPrescriptionDetailBo bo,List<DecPrescriptionDrug> list) {

        // 审核通过需要修改库存的数据集
        Map<Long, DecInventory> inventoryMap = new HashMap<>();
        // 审核通过需要修改库存的集采数据集Amount
        Map<Long, DecPurchaseInventory> purchaseInventoryMap = new HashMap<>();

        for (DecPrescriptionDrug drug : list) {
            // 处理库存
            DecInventory inventory = handleKuCunWithOptimisticLock(drug, bo,"1");

            if (inventoryMap.containsKey(drug.getInventoryId())) {
                DecInventory existingInventory = inventoryMap.get(drug.getInventoryId());
                existingInventory.setDrugAmount(existingInventory.getDrugAmount().subtract(drug.getDrugAmount()));
            } else {
                inventoryMap.put(drug.getInventoryId(), inventory);
            }

            if (inventory.getDrugType().equals("5") || inventory.getDrugType().equals("6")) {
                DecPurchaseInventory decInventory = handlePurchaseWithOptimisticLock(drug, bo,"1");
                if (purchaseInventoryMap.containsKey(drug.getInventoryId())) {
                    DecPurchaseInventory existingInventory = purchaseInventoryMap.get(drug.getInventoryId());
                    existingInventory.setDrugAmount(existingInventory.getDrugAmount().subtract(drug.getDrugAmount()));
                } else {
                    purchaseInventoryMap.put(drug.getInventoryId(), decInventory);
                }
            }

        }

        log.info("【审核通过修改库存的记录】：{}", inventoryMap.values());


        // 批量更新库存
        for (DecInventory inventory : inventoryMap.values()) {
            int affectedRows = inventoryMapper.updateByIdWithOptimisticLock(inventory);
            if (affectedRows == 0) {
                throw new ServiceException(inventory.getDrugName()+ "库存更新失败，可能已被其他操作修改，请重试");
            }
        }

        if (CollectionUtils.isNotEmpty(purchaseInventoryMap.values())) {
            for (DecPurchaseInventory purchaseInventory : purchaseInventoryMap.values()) {
                int affectedRows = decPurchaseInventoryMapper.updateByIdWithOptimisticLock(purchaseInventory);
                if (affectedRows == 0) {
                    throw new ServiceException(purchaseInventory.getDrugName()+"集采库存更新失败，可能已被其他操作修改，请重试");
                }
            }
        }

        // 修改
        int updateResult = dutWarehouseMapper.update(
            null,
            new LambdaUpdateWrapper<DecOutWarehouse>()
                .eq(DecOutWarehouse::getPrescriptionDetailId, bo.getId())
                .set(DecOutWarehouse::getBackType, 1)
        );
    }

    /**
     * 处理集采库存（添加乐观锁）
     */
    private DecPurchaseInventory handlePurchaseWithOptimisticLock(DecPrescriptionDrug drug, DecPrescriptionDetailBo bo,String type) {
        // 获取当前日期（仅日期部分，不含时间）
        LocalDate today = LocalDate.now();

        LambdaQueryWrapper<DecPurchaseInventory> lqw = new LambdaQueryWrapper<>();
        lqw.eq(DecPurchaseInventory::getDrugCode, drug.getDrugCode())
            .eq(DecPurchaseInventory::getHospitalCode, bo.getHospitalCode())
            .eq(DecPurchaseInventory::getStatus, "0")
            .le(DecPurchaseInventory::getValidStartDate, today)
            .ge(DecPurchaseInventory::getValidEndDate, today);

        DecPurchaseInventory inventory = decPurchaseInventoryMapper.selectOne(lqw);
        if (inventory == null) {
            throw new ServiceException("药品名称:" + drug.getDrugName() + ",药品编码:" + drug.getDrugCode() + ",集采库存不足或未启用，请联系管理员。");
        }

        // 创建新对象用于更新，包含版本号/最后更新时间等乐观锁字段
        DecPurchaseInventory inventoryNew = new DecPurchaseInventory();
        inventoryNew.setId(inventory.getId());
        inventoryNew.setVersion(inventory.getVersion());
        // 计算新库存
        if(StringUtils.equals("2",type)){
            inventoryNew.setDrugAmount(inventory.getDrugAmount().subtract(
                drug.getDrugAmount().multiply(BigDecimal.valueOf(bo.getPairs()))
            ));
        }else{
            inventoryNew.setDrugAmount(inventory.getDrugAmount().add(
                drug.getDrugAmount().multiply(BigDecimal.valueOf(bo.getPairs()))
            ));
        }


        return inventoryNew;
    }

    /**
     * 审核通过修改库存
     */
    private DecInventory handleKuCunWithOptimisticLock(DecPrescriptionDrug drug, DecPrescriptionDetailBo bo,String type) {
        LambdaQueryWrapper<DecInventory> lqw = Wrappers.lambdaQuery();
        lqw.eq(DecInventory::getDrugCode, drug.getDrugCode())
            .eq(DecInventory::getStatus, "0")
            .eq(DecInventory::getWarehouseType, "2");

        DecInventory inventory = inventoryMapper.selectOne(lqw);
        if (inventory == null) {
            throw new ServiceException("药品名称:" + drug.getDrugName() + ",药品编码:" + drug.getDrugCode() + ",在二级药房中未找到或未启用，减库存出错，请联系管理员。");
        }


        DecInventory inventoryNew = new DecInventory();
        inventoryNew.setId(inventory.getId());
        inventoryNew.setVersion(inventory.getVersion());
        inventoryNew.setDrugInfoId(inventory.getDrugInfoId());
        inventoryNew.setDrugType(inventory.getDrugType());
        // 计算新库存
        if(StringUtils.equals("2",type)){
            inventoryNew.setDrugAmount(inventory.getDrugAmount().subtract(
                drug.getDrugAmount().multiply(BigDecimal.valueOf(bo.getPairs()))
            ));
        }else{
            inventoryNew.setDrugAmount(inventory.getDrugAmount().add(
                drug.getDrugAmount().multiply(BigDecimal.valueOf(bo.getPairs()))
            ));
        }


        // 修改处方药品详情表减库存的id
        DecPrescriptionDrug decPrescriptionDrug = new DecPrescriptionDrug();
        decPrescriptionDrug.setInventoryId(inventoryNew.getId());
        decPrescriptionDrug.setId(drug.getId());
        decPrescriptionDrugMapper.updateById(decPrescriptionDrug);

        return inventoryNew;
    }

    /**
     * 审核通过增加出库记录
     */
    private DecOutWarehouse dutWarehouseinsert(DecPrescriptionDrug ptionDrug, DecPrescriptionDetailBo detail, DecInventory inventory) {
        DecOutWarehouse outWarehouse = new DecOutWarehouse();
        outWarehouse.setPinyin(getFirstLetter(ptionDrug.getDrugName()));
        outWarehouse.setPrescriptionDetailId(ptionDrug.getPrescriptionDetailId());
        outWarehouse.setDrugCode(ptionDrug.getDrugCode());
        outWarehouse.setDrugName(ptionDrug.getDrugName());
        outWarehouse.setDrugSpecifications(ptionDrug.getDrugSpecifications());
        outWarehouse.setDrugUnit(ptionDrug.getDrugUnit());
        outWarehouse.setDrugSellingPrice(ptionDrug.getDrugSellingPrice());
        outWarehouse.setDrugSechengPrice(ptionDrug.getDrugSechengPrice());
        outWarehouse.setDrugAmount(ptionDrug.getDrugAmount().multiply(BigDecimal.valueOf(detail.getPairs())));
        outWarehouse.setOutboundType("1");
        outWarehouse.setCreateBy(ptionDrug.getCreateBy());
        outWarehouse.setCreateTime(new Date());
        outWarehouse.setDrugInfoId(inventory.getDrugInfoId());
        outWarehouse.setInventoryId(inventory.getId());
        outWarehouse.setWarehouseType("2");
        outWarehouse.setHospitalCode(detail.getHospitalCode());
        return outWarehouse;
    }

    /**
     * 添加流程状态
     */
    private DecPrescriptionStatus handleStatus(DecPrescriptionDetailBo bo, String[] examinePass) {
        DecPrescriptionStatus examinePrescriptionStatus = new DecPrescriptionStatus();
        examinePrescriptionStatus.setPrescriptionNo(bo.getPrescriptionNo());
        examinePrescriptionStatus.setHospitalName(bo.getHospitalName());
        examinePrescriptionStatus.setHospitalCode(bo.getHospitalCode());
        examinePrescriptionStatus.setCurrentStatusCode(examinePass[0]);
        examinePrescriptionStatus.setCurrentStatusName(examinePass[1]);
        examinePrescriptionStatus.setPrescriptionDetailId(bo.getId());
        examinePrescriptionStatus.setCreateBy(bo.getUpdateBy());
        examinePrescriptionStatus.setUpdateBy(bo.getUpdateBy());
        examinePrescriptionStatus.setImagePath(bo.getImagePath());
        return examinePrescriptionStatus;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecPrescriptionDetail entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除处方详情
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    @Transactional
    public Boolean dispensByBo(DecPrescriptionDetailBo bo) {
        PdaInfoBo pdaInfoBo = bo.getPdaInfoBo();
        DecPrescriptionDetail decPrescriptionDetail = new DecPrescriptionDetail();
        if (pdaInfoBo != null){
            String prescriptionNo = pdaInfoBo.getPrescriptionNo();
            String name = pdaInfoBo.getName();
            String code = pdaInfoBo.getCode();
            if (prescriptionNo.isEmpty()){
                throw new ServiceException("PDA入参处方号不能为空!");
            }
            log.info("【PDA执行配药】收到PDA数据：{}", pdaInfoBo);
            DecPrescriptionDetail decPrescriptionDetail2 = baseMapper.selectOne(new LambdaQueryWrapper<DecPrescriptionDetail>()
                .eq(DecPrescriptionDetail::getPrescriptionNo, prescriptionNo));
            bo = BeanUtil.toBean(decPrescriptionDetail2, DecPrescriptionDetailBo.class);
            bo.setUpdateBy(name);
            if(StringUtils.isNotEmpty(pdaInfoBo.getImagePath())){
                bo.setImagePath(pdaInfoBo.getImagePath());
            }
        }else {
            bo.setUpdateBy(LoginHelper.getUsername());
        }
        if(bo == null){
            throw new ServiceException("入参数据为空!不能执行配药逻辑!");
        }
        if (!bo.getRealtimeStatus().equals(ProcessStatus.DISPENS_PLAN[1])){
            throw new ServiceException("处方号："+bo.getPrescriptionNo()+",当前状态不是"+ProcessStatus.DISPENS_PLAN[1]+"，不能执行配药!");
        }
        Boolean flag = false;
        Long decPrescriptionDetailId = bo.getId();
        decPrescriptionDetail.setId(decPrescriptionDetailId);
        decPrescriptionDetail.setUpdateBy(bo.getUpdateBy());
        Boolean b2 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.DISPENS_END)) > 0;
        log.info("【执行配药】处方号：{}", bo.getPrescriptionNo());
        // 处方核对
        log.info("【执行处方核对】处方号：{}", bo.getPrescriptionNo());
        bo.setImagePath(null);
        Boolean b3 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.CHECK_PLAN)) > 0;
        decPrescriptionDetail.setRealtimeStatus(ProcessStatus.CHECK_PLAN[1]);
        Boolean b = baseMapper.updateById(decPrescriptionDetail) > 0;
        if (!b || !b2 || !b3){
            throw new ServiceException("处方号："+bo.getPrescriptionNo()+",配药执行失败，请联系管理员!");
        }
//        if(bo.getIsdaijian().equals("1")){ // 代煎 泡药
//            log.info("【代煎执行泡药】处方号：{}", bo.getPrescriptionNo());
//            Boolean b3 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.SOAK_PLAN)) > 0;
//            decPrescriptionDetail.setRealtimeStatus(ProcessStatus.SOAK_PLAN[1]);
//            Boolean b = baseMapper.updateById(decPrescriptionDetail) > 0;
//            if (!b || !b2 || !b3){
//                throw new ServiceException("处方号："+bo.getPrescriptionNo()+",配药执行失败，请联系管理员!");
//            }
//            flag = true;
//        } else if(bo.getIsdaijian().equals("0")){// 不代煎 待配送、待发货
//            //判断配送方式
//            flag = handleDeliveryMode(bo,decPrescriptionDetail);
//        }
        return b && b2 && b3;
    }


    @Override
    @Transactional
    public Boolean soakByBo(DecPrescriptionDetailBo bo) {
        PdaInfoBo pdaInfoBo = bo.getPdaInfoBo();
        DecPrescriptionDetail decPrescriptionDetail = new DecPrescriptionDetail();
        if (pdaInfoBo != null){
            String prescriptionNo = pdaInfoBo.getPrescriptionNo();
            String name = pdaInfoBo.getName();
            String code = pdaInfoBo.getCode();
            if (prescriptionNo.isEmpty()){
                throw new ServiceException("PDA入参处方号不能为空!");
            }
            log.info("【PDA执行泡药】收到PDA数据：{}", pdaInfoBo);
            DecPrescriptionDetail decPrescriptionDetail2 = baseMapper.selectOne(new LambdaQueryWrapper<DecPrescriptionDetail>()
                .eq(DecPrescriptionDetail::getPrescriptionNo, prescriptionNo));
            bo = BeanUtil.toBean(decPrescriptionDetail2, DecPrescriptionDetailBo.class);
            bo.setUpdateBy(name);
            if(StringUtils.isNotEmpty(pdaInfoBo.getImagePath())){
                bo.setImagePath(pdaInfoBo.getImagePath());
            }
        } else {
            bo.setUpdateBy(LoginHelper.getUsername());
        }
        if(bo == null){
            throw new ServiceException("入参数据为空!不能执行泡药逻辑!");
        }
        if (!bo.getRealtimeStatus().equals(ProcessStatus.SOAK_PLAN[1])){
            throw new ServiceException("处方号："+bo.getPrescriptionNo()+",当前状态不是"+ProcessStatus.SOAK_PLAN[1]+"，不能执行泡药!");
        }
        log.info("【执行泡药】处方号：{}", bo.getPrescriptionNo());
        Long decPrescriptionDetailId = bo.getId();
        decPrescriptionDetail.setUpdateBy(bo.getUpdateBy());
        decPrescriptionDetail.setId(decPrescriptionDetailId);
        Boolean b2 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.SOAK_IN)) > 0;
        decPrescriptionDetail.setRealtimeStatus(ProcessStatus.SOAK_IN[1]);
        Boolean b = baseMapper.updateById(decPrescriptionDetail) > 0;
        if (!b || !b2){
            throw new ServiceException("处方号："+bo.getPrescriptionNo()+",泡药执行失败，请联系管理员!");
        }
        return b && b2;
    }

    @Override
    @Transactional
    public Boolean decoctByBo(DecPrescriptionDetailBo bo) {
        PdaInfoBo pdaInfoBo = bo.getPdaInfoBo();
        DecPrescriptionDetail update = new DecPrescriptionDetail();
        if (pdaInfoBo != null){
            String prescriptionNo = pdaInfoBo.getPrescriptionNo();
            String name = pdaInfoBo.getName();
            String code = pdaInfoBo.getCode();
            DeviceCommandsBo pdaDeviceComm = bo.getDeviceCommandsBo();
            if (prescriptionNo.isEmpty() || pdaDeviceComm == null){
                throw new ServiceException("PDA入参处方号不能为空!或入参设备数据为空!");
            }
            log.info("【PDA执行煎煮】收到PDA数据：{}；设备数据：{}", pdaInfoBo, pdaDeviceComm);
            DecPrescriptionDetail decPrescriptionDetail2 = baseMapper.selectOne(new LambdaQueryWrapper<DecPrescriptionDetail>()
                .eq(DecPrescriptionDetail::getPrescriptionNo, prescriptionNo));
            bo = BeanUtil.toBean(decPrescriptionDetail2, DecPrescriptionDetailBo.class);
            bo.setDeviceCommandsBo(pdaDeviceComm);
            bo.setUpdateBy(name);
            if(StringUtils.isNotEmpty(pdaInfoBo.getImagePath())){
                bo.setImagePath(pdaInfoBo.getImagePath());
            }
        } else {
            bo.setUpdateBy(LoginHelper.getUsername());
        }
        if(bo == null){
            throw new ServiceException("入参数据为空!不能执行煎煮逻辑!");
        }
        update.setId(bo.getId());
        update.setUpdateBy(bo.getUpdateBy());
        if(bo.getRealtimeStatus().equals(ProcessStatus.SOAK_IN[1])){ //泡药中-执行煎煮
            log.info("【执行煎煮】处方号：{}", bo.getPrescriptionNo());
            bo.setImagePath(null);
            Boolean b = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.SOAK_END)) > 0;
            if(StringUtils.isNotEmpty(pdaInfoBo.getImagePath())){
                bo.setImagePath(pdaInfoBo.getImagePath());
            }
            Boolean b1 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.DECOCTION_IN)) > 0;
            if (!b || !b1){
                throw new ServiceException("处方号："+bo.getPrescriptionNo()+",煎煮执行失败，请联系管理员!");
            }
            Boolean b3 = iDeviceCommandsService.updateJYJCommand(bo.getDeviceCommandsBo());
            update.setDevice(String.valueOf(bo.getDeviceCommandsBo().getId()));
            update.setRealtimeStatus(ProcessStatus.DECOCTION_IN[1]);
            Boolean b2 = baseMapper.updateById(update) > 0;
            return b3 && b2;
        }else if(bo.getRealtimeStatus().equals(ProcessStatus.DECOCTION_IN[1])){ //煎煮中-执行煎煮完成、包装
            log.info("【执行包装】处方号：{}", bo.getPrescriptionNo());
            DeviceCommandsBo deviceCommandsBo = bo.getDeviceCommandsBo();
            if (deviceCommandsBo == null){
                throw new ServiceException("处方号："+bo.getPrescriptionNo()+",煎煮中，入参的设备数据为空!");
            }
            Boolean re = iDeviceDynamicDataService.validationPackage(bo.getPrescriptionNo(),deviceCommandsBo.getId());
            if (!re){
                throw new ServiceException("处方号："+bo.getPrescriptionNo()+",不允许执行包装指令!");
            }
            bo.setImagePath(null);
            Boolean b = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.DECOCTION_END)) > 0;
            if(StringUtils.isNotEmpty(pdaInfoBo.getImagePath())){
                bo.setImagePath(pdaInfoBo.getImagePath());
            }
            Boolean b2 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.PACKAGE_END)) > 0;
            if (!b || !b2){
                throw new ServiceException("处方号："+bo.getPrescriptionNo()+",包装执行失败，请联系管理员!");
            }
            Boolean b4 = iDeviceCommandsService.updateBZJCommand(bo.getDeviceCommandsBo());
            //该处方煎煮模块完成
            Boolean end  = iDeviceCommandsService.handleEnd(deviceCommandsBo.getId(),bo.getDevice());
            // 发货/配送前前台确认
            Boolean flag = frontDeskConfirmation(bo,update); // 待确认
//            Boolean flag = handleDeliveryMode(bo,update);//配送方式
            return flag && b4 && end;
        }else {
            throw new ServiceException("处方号："+bo.getPrescriptionNo()+",煎煮执行状态效验异常，请联系管理员!");
        }
    }

    @Override
    @Transactional
    public Boolean checkByBo(DecPrescriptionDetailBo bo) {
        PdaInfoBo pdaInfoBo = bo.getPdaInfoBo();
        DecPrescriptionDetail decPrescriptionDetail = new DecPrescriptionDetail();
        if (pdaInfoBo != null){
            String prescriptionNo = pdaInfoBo.getPrescriptionNo();
            String name = pdaInfoBo.getName();
            String code = pdaInfoBo.getCode();
            if (prescriptionNo.isEmpty()){
                throw new ServiceException("PDA入参处方号不能为空!");
            }
            log.info("【PDA执行处方核对】收到PDA数据：{}", pdaInfoBo);
            DecPrescriptionDetail decPrescriptionDetail2 = baseMapper.selectOne(new LambdaQueryWrapper<DecPrescriptionDetail>()
                .eq(DecPrescriptionDetail::getPrescriptionNo, prescriptionNo));
            bo = BeanUtil.toBean(decPrescriptionDetail2, DecPrescriptionDetailBo.class);
            bo.setUpdateBy(name);
            if(StringUtils.isNotEmpty(pdaInfoBo.getImagePath())){
                bo.setImagePath(pdaInfoBo.getImagePath());
            }
        }else {
            bo.setUpdateBy(LoginHelper.getUsername());
        }
        if(bo == null){
            throw new ServiceException("入参数据为空!不能执行处方核对逻辑!");
        }
        if (!bo.getRealtimeStatus().equals(ProcessStatus.CHECK_PLAN[1])){
            throw new ServiceException("处方号："+bo.getPrescriptionNo()+",当前状态不是"+ProcessStatus.CHECK_PLAN[1]+"，不能执行处方核对!");
        }
        Boolean flag = false;
        Long decPrescriptionDetailId = bo.getId();
        decPrescriptionDetail.setId(decPrescriptionDetailId);
        decPrescriptionDetail.setUpdateBy(bo.getUpdateBy());
        Boolean b2 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.CHECK_END)) > 0;
        log.info("【执行处方核对】处方号：{}", bo.getPrescriptionNo());
        bo.setImagePath(null);
        if(bo.getIsdaijian().equals("1")){ // 代煎 泡药
            log.info("【代煎执行泡药】处方号：{}", bo.getPrescriptionNo());
            Boolean b3 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.SOAK_PLAN)) > 0;
            decPrescriptionDetail.setRealtimeStatus(ProcessStatus.SOAK_PLAN[1]);
            Boolean b = baseMapper.updateById(decPrescriptionDetail) > 0;
            if (!b || !b2 || !b3){
                throw new ServiceException("处方号："+bo.getPrescriptionNo()+",处方核对执行失败，请联系管理员!");
            }
            flag = true;
        } else if(bo.getIsdaijian().equals("0")){// 不代煎 待配送、待发货
            //判断配送方式
            // 加一步骤前台确认
             flag = frontDeskConfirmation(bo,decPrescriptionDetail); // 待确认
//            flag = handleDeliveryMode(bo,decPrescriptionDetail);
        }

        return flag;
    }

    /**
     * 中医院退药
     * */
    @Override
    public Boolean drugRepercussion(DecPrescriptionDetailBo bo) {
        Boolean b = iInteractiveDataService.writeStatusToHIS(bo);
        return b;
    }

    @Override
    public Boolean dispensing(DecPrescriptionDetailBo bo) {
        List<DecPrescriptionDetailVo> details = baseMapper.selectVoList(new LambdaQueryWrapper<DecPrescriptionDetail>().eq(DecPrescriptionDetail::getPrescriptionNo, bo.getPrescriptionNo()));
        DecPrescriptionDetailVo decPrescriptionDetailVo = details.get(0);
        DecPrescriptionDetailBo add = BeanUtil.toBean(decPrescriptionDetailVo, DecPrescriptionDetailBo.class);

        return iInteractiveDataService.writeStatusToHIS(add);
    }

    @Override
    public Boolean confirmationByBo(DecPrescriptionDetailBo bo) {
        PdaInfoBo pdaInfoBo = bo.getPdaInfoBo();
        DecPrescriptionDetail decPrescriptionDetail = new DecPrescriptionDetail();
        if (pdaInfoBo != null){
            String prescriptionNo = pdaInfoBo.getPrescriptionNo();
            String name = pdaInfoBo.getName();
            String code = pdaInfoBo.getCode();
            if (prescriptionNo.isEmpty()){
                throw new ServiceException("PDA入参处方号不能为空!");
            }
            log.info("【PDA执行确认】收到PDA数据：{}", pdaInfoBo);
            DecPrescriptionDetail decPrescriptionDetail2 = baseMapper.selectOne(new LambdaQueryWrapper<DecPrescriptionDetail>()
                .eq(DecPrescriptionDetail::getPrescriptionNo, prescriptionNo));
            bo = BeanUtil.toBean(decPrescriptionDetail2, DecPrescriptionDetailBo.class);
            bo.setUpdateBy(name);
        } else {
            bo.setUpdateBy(LoginHelper.getUsername());
        }
        if(bo == null){
            throw new ServiceException("入参数据为空!不能执行泡药逻辑!");
        }
        if (FORBIDDEN_STATUSES.contains(bo.getRealtimeStatus())) {
            throw new ServiceException("处方号："+bo.getPrescriptionNo()+",当前状态是"+bo.getRealtimeStatus()+"，不能执行前台确认!");
        }
        log.info("【执行前台确认】处方号：{}", bo.getPrescriptionNo());
        Long decPrescriptionDetailId = bo.getId();
        decPrescriptionDetail.setUpdateBy(bo.getUpdateBy());
//        decPrescriptionDetail.setUpdateTime(new Date());
        decPrescriptionDetail.setId(decPrescriptionDetailId);
        Boolean b2 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.CONFIRMATION_END)) > 0;
        decPrescriptionDetail.setRealtimeStatus(ProcessStatus.CONFIRMATION_END[1]);
        Boolean b = baseMapper.updateById(decPrescriptionDetail) > 0;
        if (!b || !b2){
            throw new ServiceException("处方号："+bo.getPrescriptionNo()+",前台确认执行失败，请联系管理员!");
        }
        return handleDeliveryMode(bo,decPrescriptionDetail);
    }

    @Override
    public Boolean confirmationByBoList(List<DecPrescriptionDetailBo> boList) {
        if (boList == null || boList.isEmpty()) {
            throw new ServiceException("入参数据列表不能为空!");
        }

        boolean allSuccess = true;

        for (DecPrescriptionDetailBo bo : boList) {
            try {
                if (bo == null) {
                    throw new ServiceException("入参数据为空!不能执行确认逻辑!");
                }

                PdaInfoBo pdaInfoBo = bo.getPdaInfoBo();
                DecPrescriptionDetail decPrescriptionDetail = new DecPrescriptionDetail();

                // 处理PDA信息
                if (pdaInfoBo != null) {
                    String prescriptionNo = pdaInfoBo.getPrescriptionNo();
                    if (StringUtils.isEmpty(prescriptionNo)) {
                        throw new ServiceException("PDA入参处方号不能为空!");
                    }

                    log.info("【PDA执行确认】收到PDA数据：{}", pdaInfoBo);
                    DecPrescriptionDetail existingDetail = baseMapper.selectOne(
                        new LambdaQueryWrapper<DecPrescriptionDetail>()
                            .eq(DecPrescriptionDetail::getPrescriptionNo, prescriptionNo));

                    if (existingDetail == null) {
                        throw new ServiceException("未找到处方号对应的处方详情: " + prescriptionNo);
                    }

                    BeanUtil.copyProperties(existingDetail, bo);
                    bo.setUpdateBy(pdaInfoBo.getName());
                } else {
                    bo.setUpdateBy(LoginHelper.getUsername());
                }

                log.info("【执行前台确认】处方号：{}", bo.getPrescriptionNo());

                // 更新处方状态
                decPrescriptionDetail.setId(bo.getId());
                decPrescriptionDetail.setUpdateBy(bo.getUpdateBy());
                decPrescriptionDetail.setRealtimeStatus(ProcessStatus.CONFIRMATION_END[1]);

                boolean updateSuccess = baseMapper.updateById(decPrescriptionDetail) > 0;
                boolean statusInsertSuccess = prescriptionStatusMapper.insert(
                    handleStatus(bo, ProcessStatus.CONFIRMATION_END)) > 0;

                if (!updateSuccess || !statusInsertSuccess) {
                    throw new ServiceException("处方号：" + bo.getPrescriptionNo() + ",前台确认执行失败，请联系管理员!");
                }

                // 处理配送模式
                boolean deliveryHandled = handleDeliveryMode(bo, decPrescriptionDetail);
                if (!deliveryHandled) {
                    allSuccess = false;
                    log.warn("处方号：{} 配送模式处理失败", bo.getPrescriptionNo());
                }

            } catch (Exception e) {
                allSuccess = false;
                log.error("处理处方确认时出错，处方号：{}", bo != null ? bo.getPrescriptionNo() : "未知", e);
                // 可以根据需要决定是否继续处理下一个处方或直接抛出异常
            }
        }

        return allSuccess;
    }

    @Override
    public TableDataInfo<Map> financialReconciliation(DecPrescriptionDetailBo bo, PageQuery pageQuery) {
        // 参数校验
        if (pageQuery == null || pageQuery.getPageSize() == null || pageQuery.getPageNum() == null) {
            throw new ServiceException("分页参数不能为空");
        }

        // 确保pageSize和pageNum为正数
        if (pageQuery.getPageSize() <= 0 || pageQuery.getPageNum() <= 0) {
            throw new ServiceException("分页参数必须为正数");
        }

        // 构建查询参数
        Map<String, Object> params = new HashMap<>();
        params.put("pageSize", pageQuery.getPageSize());
        params.put("offset", (pageQuery.getPageNum() - 1) * pageQuery.getPageSize());

        // 处理排序参数（更安全的处理方式）
        if (StringUtils.isNotBlank(pageQuery.getOrderByColumn())) {
            params.put("orderByColumn", StringUtils.toUnderScoreCase(pageQuery.getOrderByColumn()));
            params.put("isAsc", "asc".equalsIgnoreCase(pageQuery.getIsAsc()) ? "ASC" : "DESC");
        }

        bo.setParams(params);

        try {
            // 使用COUNT查询获取总数（更高效的方式）
            Long totalCount = baseMapper.financialReconciliationCount(bo);
            if (totalCount == null) {
                totalCount = 0L;
            }

            // 获取分页数据
            List<Map> pageData = Collections.emptyList();
            if (totalCount > 0) {
                pageData = baseMapper.financialReconciliation(bo);
            }

            // 构建分页结果
            IPage<Map> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize(), totalCount);
            page.setRecords(pageData);

            return TableDataInfo.build(page);
        } catch (Exception e) {
            log.error("财务对账查询异常", e);
            throw new ServiceException("财务对账查询失败");
        } finally {
            bo.setParams(null);
        }
    }

    @Override
    public void financialReconciliationExport(DecPrescriptionDetailBo bo, HttpServletResponse response) {
        List<Map> totalData = baseMapper.financialReconciliation(bo);
        exportExcel(bo,totalData, "集采消耗统计", response);

    }

    private void exportExcel(DecPrescriptionDetailBo bo, List<Map> data, String fileName, HttpServletResponse response) {
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException("数据列表不能为空");
        }

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Sheet1");

            // 定义表头
            String[] headers = {
                "医院名称", "处方数量（付数）", "处方总金额", "代煎处方（付数）", "代煎费",
                "调配费", "药材费用", "集采金额","药材进价"
            };
            // 创建样式
            CellStyle titleStyle = workbook.createCellStyle();
            titleStyle.setAlignment(HorizontalAlignment.CENTER); // 居中
            titleStyle.setVerticalAlignment(VerticalAlignment.CENTER); // 垂直居中

            // 创建字体
            Font titleFont = workbook.createFont();
            titleFont.setFontHeightInPoints((short) 16); // 设置字体大小
            titleFont.setBold(true); // 设置粗体
            titleStyle.setFont(titleFont);

            // 添加标题
            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("集采库存消耗统计");
            titleCell.setCellStyle(titleStyle);

            // 合并单元格，使标题居中
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, headers.length - 1));
            // 创建表头
            Row headerRow = sheet.createRow(1);
            for (int i = 0; i < headers.length; i++) {
                headerRow.createCell(i).setCellValue(headers[i]);
            }

            // 创建样式
            CellStyle negativeStyle = workbook.createCellStyle();
            negativeStyle.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
            negativeStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            CellStyle positiveStyle = workbook.createCellStyle();
            positiveStyle.setFillForegroundColor(IndexedColors.ORANGE.getIndex());
            positiveStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // 填充数据
            for (int i = 0; i < data.size(); i++) {
                Row row = sheet.createRow(i + 2);
                Map<String, Object> rowData = data.get(i);
                for (int j = 0; j < headers.length; j++) {
                    String header = headers[j];
                    Cell cell = row.createCell(j);

                    // 处理组合字段（如 "处方数量（付数）"）
                    if ("处方数量（付数）".equals(header)) {
                        Object amount = rowData.get("totalAmount");
                        Object pairs = rowData.get("totalPairs");
                        cell.setCellValue((amount != null ? amount.toString() : "0") +
                            "（" + (pairs != null ? pairs.toString() : "0") + "）");
                    } else if ("代煎处方（付数）".equals(header)) {
                        Object amount = rowData.get("daijianAmount");
                        Object pairs = rowData.get("daijianPairs");
                        cell.setCellValue((amount != null ? amount.toString() : "0") +
                            "（" + (pairs != null ? pairs.toString() : "0") + "）");
                    } else {
                        // 普通字段
                        String key = mapKeyToProp(header);
                        Object value = rowData.getOrDefault(key, "");
                        cell.setCellValue(value != null ? value.toString() : "");
                    }
                }
            }

            CellStyle textStyle = workbook.createCellStyle(); // 文本样式（左对齐）
            textStyle.setAlignment(HorizontalAlignment.CENTER);

            CellStyle numberStyle = workbook.createCellStyle(); // 数字样式（右对齐，保留两位小数）
            numberStyle.setAlignment(HorizontalAlignment.RIGHT);
            DataFormat format = workbook.createDataFormat();
            numberStyle.setDataFormat(format.getFormat("#,##0.00")); // 数字格式

            CellStyle headerStyle = workbook.createCellStyle(); // 表头样式（加粗居中）
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);

            for (int j = 0; j < headers.length; j++) {
                sheet.autoSizeColumn(j);
                int width = sheet.getColumnWidth(j);
                sheet.setColumnWidth(j, Math.max(width, 4000)); // 设置最小列宽


                 headerRow = sheet.getRow(1);
                Cell headerCell = headerRow.getCell(j);
                headerCell.setCellStyle(headerStyle);


                String header = headers[j];
                boolean isNumericField = isNumericField(header);
                for (int i = 2; i <= data.size() + 1; i++) {
                    Row dataRow = sheet.getRow(i);
                    if (dataRow == null) {
                        continue;
                    }
                    Cell dataCell = dataRow.getCell(j);
                    if (dataCell == null) {
                        continue;
                    }

                    if (isNumericField) {

                        try {
                            String cellValue = dataCell.getStringCellValue();
                            double numericValue = Double.parseDouble(cellValue);
                            dataCell.setCellValue(numericValue);
                            dataCell.setCellStyle(numberStyle);
                        } catch (NumberFormatException e) {

                            dataCell.setCellStyle(textStyle);
                        }
                    } else {
                        dataCell.setCellStyle(textStyle);
                    }
                }
            }



            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String exportTime = dateFormat.format(new Date());
            Row footerRow = sheet.createRow(data.size() + 4);
            footerRow.createCell(0).setCellValue("导出时间: " + exportTime);



            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf-8");
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + encodedFileName + ".xlsx");


            workbook.write(response.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException("导出 Excel 失败", e);
        }
    }


    private boolean isNumericField(String header) {
        return Arrays.asList("处方总金额", "代煎费", "调配费", "药材费用", "集采金额", "药材进价")
            .contains(header);
    }
    private static String mapKeyToProp(String header) {

        switch (header) {
            case "医院名称": return "hospitalName";
            case "处方总金额": return "totalMoney";
            case "代煎费": return "decoctMoney";
            case "调配费": return "adjustMoney";
            case "药材费用": return "medicinalMoney";
            case "集采金额": return "jicaiMoney";
            case "药材进价": return "drugSechengPrice";
            default: return "";
        }
    }


    private Boolean handleDeliveryMode(DecPrescriptionDetailBo bo,DecPrescriptionDetail decPrescriptionDetail) {
        Boolean b = false;
        Boolean b1 = false;
        if (bo.getDeliveryMode().equals("0")){ // 快递 待发货
            log.info("【不代煎执行待发货】处方号：{}", bo.getPrescriptionNo());
            b1 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.EXPRESS_PLAN)) > 0;
            decPrescriptionDetail.setRealtimeStatus(ProcessStatus.EXPRESS_PLAN[1]);
            b = baseMapper.updateById(decPrescriptionDetail) > 0;
        }else if (bo.getDeliveryMode().equals("1")){ //自提 待配送
            log.info("【不代煎执行待配送】处方号：{}", bo.getPrescriptionNo());
            b1 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.DELIVERY_PLAN)) > 0;
            decPrescriptionDetail.setRealtimeStatus(ProcessStatus.DELIVERY_PLAN[1]);
            b = baseMapper.updateById(decPrescriptionDetail) > 0;
        }
        if (!b || !b1){
            throw new ServiceException("处方号："+bo.getPrescriptionNo()+",快递或自提状态执行失败，请联系管理员!");
        }
        return b && b1;
    }

    private Boolean frontDeskConfirmation(DecPrescriptionDetailBo bo,DecPrescriptionDetail decPrescriptionDetail) {
        Boolean b = false;
        Boolean b1 = false;
        log.info("【待确认】处方号：{}", bo.getPrescriptionNo());
        b1 = prescriptionStatusMapper.insert(handleStatus(bo,ProcessStatus.CONFIRMATION_PLAN)) > 0;
        decPrescriptionDetail.setRealtimeStatus(ProcessStatus.CONFIRMATION_PLAN[1]);
        b = baseMapper.updateById(decPrescriptionDetail) > 0;
        if (!b || !b1){
            throw new ServiceException("处方号："+bo.getPrescriptionNo()+",待确认执行失败，请联系管理员!");
        }
        return b && b1;
    }

}
