package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.dec.domain.DecDrugInfo;
import com.ruoyi.dec.domain.vo.DecDrugInfoVo;
import com.ruoyi.dec.domain.vo.DecPurchaseInventoryVo;
import com.ruoyi.dec.mapper.DecDrugInfoMapper;
import com.ruoyi.system.domain.SysUserOnline;
import com.ruoyi.dec.domain.DecOutWarehouse;
import com.ruoyi.dec.domain.ExternalDrugDict;
import com.ruoyi.dec.mapper.DecOutWarehouseMapper;
import com.ruoyi.dec.mapper.ExternalDrugDictMapper;
import com.ruoyi.dec.service.IExternalDrugDictService;
import com.ruoyi.system.mapper.SysDictDataMapper;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecInventoryBo;
import com.ruoyi.dec.domain.vo.DecInventoryVo;
import com.ruoyi.dec.domain.DecInventory;
import com.ruoyi.dec.mapper.DecInventoryMapper;
import com.ruoyi.dec.service.IDecInventoryService;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 库存信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@RequiredArgsConstructor
@Service
public class DecInventoryServiceImpl implements IDecInventoryService {


    private final DecInventoryMapper baseMapper;
    private final DecOutWarehouseMapper outWarehouseMapper;
    private final ExternalDrugDictMapper externalDrugDictMapper;
    private final IExternalDrugDictService iexternalDrugDictService;
    private final DecDrugInfoMapper drugInfoMapper;
    @Resource
    private DecInventoryMapper inventoryMapper;

    private final SysDictDataMapper dictDataMapper;
    /**
     * 查询库存信息
     */
    @Override
    public DecInventoryVo queryById(Long id){
        DecInventoryVo decInventoryVo = baseMapper.selectVoById(id);
        if (decInventoryVo != null) {
            DecDrugInfoVo decDrugInfoVo = drugInfoMapper.selectVoById(decInventoryVo.getDrugInfoId());
            if (decDrugInfoVo != null) {
                decInventoryVo.setLimitedPrice(decDrugInfoVo.getLimitedPrice());
            }
        }
        return decInventoryVo;
    }

    @Override
    public TableDataInfo<DecInventoryVo> queryPageList(DecInventoryBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecInventory> lqw = buildQueryWrapper(bo);
        Page<DecInventoryVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);

        if (CollectionUtils.isEmpty(result.getRecords())) {
            return TableDataInfo.build(result);
        }

        Map<Long, DecDrugInfo> drugInfoMap = getDrugInfoMap(result.getRecords());

        // 根据仓库类型决定查询哪种额外库存
        Map<String, DecInventoryVo> extraInventoryMap = Collections.emptyMap();
        if (StringUtils.isNotEmpty(bo.getWarehouseType())) {
            extraInventoryMap = getPrimaryInventoryMap(result.getRecords(),bo.getWarehouseType());
        }

        fillInventoryData(result.getRecords(), drugInfoMap, extraInventoryMap);

        return TableDataInfo.build(result);
    }

    private Map<Long, DecDrugInfo> getDrugInfoMap(List<DecInventoryVo> inventoryList) {
        List<Long> drugIds = inventoryList.stream()
            .map(DecInventoryVo::getDrugInfoId)
            .filter(Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());

        if (CollectionUtils.isEmpty(drugIds)) {
            return Collections.emptyMap();
        }

        List<DecDrugInfo> drugInfos = drugInfoMapper.selectBatchIds(drugIds);
        return drugInfos.stream()
            .collect(Collectors.toMap(DecDrugInfo::getId, Function.identity(), (a, b) -> a));
    }

    // 查询二级仓库库存(保持原有方法不变)
    private Map<String, DecInventoryVo> getPrimaryInventoryMap(List<DecInventoryVo> inventoryList,String type) {
        List<String> drugCodes = inventoryList.stream()
            .map(DecInventoryVo::getDrugCode)
            .filter(Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());

        if (CollectionUtils.isEmpty(drugCodes)) {
            return Collections.emptyMap();
        }

        List<DecInventoryVo> primaryInventoryList = baseMapper.selectVoList(
            new LambdaQueryWrapper<DecInventory>()
                .in(DecInventory::getDrugCode, drugCodes)
                .eq(DecInventory::getWarehouseType, StringUtils.equals("1",type)?"2":"1")
        );

        return primaryInventoryList.stream()
            .collect(Collectors.toMap(DecInventoryVo::getDrugCode, Function.identity(), (a, b) -> a));
    }


    private void fillInventoryData(
        List<DecInventoryVo> inventoryList,
        Map<Long, DecDrugInfo> drugInfoMap,
        Map<String, DecInventoryVo> extraInventoryMap
    ) {
        inventoryList.forEach(item -> {
            // 设置药品信息
            DecDrugInfo drugInfo = drugInfoMap.get(item.getDrugInfoId());
            if (drugInfo != null) {
                item.setMinReplenish(drugInfo.getMinReplenish());
            }

            // 根据仓库类型设置对应的额外库存
            if (StringUtils.equals("1", item.getWarehouseType())) {
                // 主仓库需要显示二级仓库库存
                DecInventoryVo secondaryInventory = extraInventoryMap.get(item.getDrugCode());
                if (secondaryInventory != null) {
                    item.setDrugAmountTwo(secondaryInventory.getDrugAmount());
                }
            } else if (StringUtils.equals("2", item.getWarehouseType())) {
                // 二级仓库需要显示主仓库库存
                DecInventoryVo primaryInventory = extraInventoryMap.get(item.getDrugCode());
                if (primaryInventory != null) {
                    item.setPrimaryInventory(primaryInventory.getDrugAmount());
                }
            }
        });
    }

    /**
     * 查询库存信息列表
     */
    @Override
    public List<DecInventoryVo> queryList(DecInventoryBo bo) {
        LambdaQueryWrapper<DecInventory> lqw = buildQueryWrapper(bo);
        List<DecInventoryVo> decInventoryVos = baseMapper.selectVoList(lqw);

        // 需要设置补货数量时才处理
        if (StringUtils.isNotEmpty(bo.getSxxstatus()) && "1".equals(bo.getSxxstatus())) {
            setReplenishNumbers(decInventoryVos);
        }

        return decInventoryVos;
    }

    /**
     * 批量设置补货数量
     */
    private void setReplenishNumbers(List<DecInventoryVo> inventoryList) {
        if (CollectionUtils.isEmpty(inventoryList)) {
            return;
        }


        Set<Long> drugIds = inventoryList.stream()
            .map(DecInventoryVo::getDrugInfoId)
            .collect(Collectors.toSet());

        // 批量查询药品信息
        Map<Long, DecDrugInfo> drugInfoMap = drugInfoMapper.selectBatchIds(drugIds).stream()
            .collect(Collectors.toMap(DecDrugInfo::getId, Function.identity(), (a, b) -> a));

        //  设置补货数量
        inventoryList.forEach(inventory -> {
            DecDrugInfo drugInfo = drugInfoMap.get(inventory.getDrugInfoId());
            if (drugInfo != null) {
                // 计算补货量
                BigDecimal replenishAmount = calculateReplenishAmount(
                    inventory.getInventoryMinimal(),  // 库存下限
                    inventory.getDrugAmount(),   // 当前库存
                    drugInfo.getMinReplenish()       // 最低补货系数
                );
                inventory.setReplenishNum(replenishAmount);
            }
        });
    }

    private BigDecimal calculateReplenishAmount(BigDecimal inventoryMinimal,
                                                BigDecimal currentInventory,
                                                Long minReplenish) {
        // 参数校验
        if (inventoryMinimal == null || currentInventory == null || minReplenish == null) {

            return BigDecimal.ZERO;
        }
        if (inventoryMinimal.compareTo(BigDecimal.ZERO) < 0) {

            return BigDecimal.ZERO;
        }
        if (minReplenish <= 0) {

            return BigDecimal.ZERO;
        }

        BigDecimal minReplenishDecimal = BigDecimal.valueOf(minReplenish);

        // 如果当前库存已经 ≥ 最小库存，无需补货
        if (currentInventory.compareTo(inventoryMinimal) >= 0) {

            return BigDecimal.ZERO;
        }

        // 计算需要补货的量（补货到 最低库存）
        BigDecimal neededReplenish = inventoryMinimal.subtract(currentInventory);

        // 计算向上取整到 补货系数 的倍数
        BigDecimal[] divideAndRemainder = neededReplenish.divideAndRemainder(minReplenishDecimal);
        BigDecimal remainder = divideAndRemainder[1];
        BigDecimal replenishAmount;

        if (remainder.compareTo(BigDecimal.ZERO) == 0) {
            // 刚好是 补货系数 的倍数
            replenishAmount = neededReplenish;
        } else {
            // 向上取整
            replenishAmount = neededReplenish.add(minReplenishDecimal).subtract(remainder);
        }
        return replenishAmount;
    }

    private LambdaQueryWrapper<DecInventory> buildQueryWrapper(DecInventoryBo bo) {
        LambdaQueryWrapper<DecInventory> lqw = Wrappers.lambdaQuery();


        lqw.eq(StringUtils.isNotBlank(bo.getDrugPlace()), DecInventory::getDrugPlace, bo.getDrugPlace())
            .eq(StringUtils.isNotBlank(bo.getBatchNumber()), DecInventory::getBatchNumber, bo.getBatchNumber())
            .eq(StringUtils.isNotBlank(bo.getDrugSupplier()), DecInventory::getDrugSupplier, bo.getDrugSupplier())
            .eq(StringUtils.isNotBlank(bo.getDrugType()), DecInventory::getDrugType, bo.getDrugType())
            .eq(StringUtils.isNotBlank(bo.getDrugProducer()), DecInventory::getDrugProducer, bo.getDrugProducer())
            .eq(StringUtils.isNotBlank(bo.getDrugOrigin()), DecInventory::getDrugOrigin, bo.getDrugOrigin())
            .eq(StringUtils.isNotBlank(bo.getWarehouseType()), DecInventory::getWarehouseType, bo.getWarehouseType())
            .eq(StringUtils.isNotBlank(bo.getStatus()), DecInventory::getStatus, bo.getStatus())
            .eq(StringUtils.isNotBlank(bo.getDelFlag()), DecInventory::getDelFlag, bo.getDelFlag());


        lqw.like(StringUtils.isNotBlank(bo.getWarehouseName()), DecInventory::getWarehouseName, bo.getWarehouseName());


        if (StringUtils.isNotBlank(bo.getDrugName())) {
            lqw.and(wrapper -> wrapper
                .like(DecInventory::getDrugName, bo.getDrugName())
                .or()
                .like(DecInventory::getPinyin, bo.getDrugName())
            );
        }

        lqw.like(StringUtils.isNotBlank(bo.getPinyin()), DecInventory::getPinyin, bo.getPinyin());


        if (StringUtils.isNotBlank(bo.getDrugCode())) {
            String[] codes = bo.getDrugCode().split(",");
            if (codes.length > 0) {
                lqw.in(DecInventory::getDrugCode, Arrays.asList(codes));
            }
        }

        if (StringUtils.isNotBlank(bo.getSxxstatus())) {
            switch (bo.getSxxstatus()) {
                case "0": // 库存 > 最低限
                    lqw.apply("drug_amount > inventory_minimal");
                    break;
                case "1": // 库存 < 最低限
                    lqw.apply("drug_amount < inventory_minimal");
                    break;
                case "2": // 库存 = 最低限
                    lqw.apply("drug_amount = inventory_minimal");
                    break;
                case "3": // 库存 <= 最低限
                    lqw.apply("drug_amount <= inventory_minimal");
                    break;
                default:
                    break;
            }
            lqw.orderByAsc(DecInventory::getDrugAmount);
        }


        return lqw;
    }

    /**
     * 新增库存信息
     */
    @Override
    public Boolean insertByBo(DecInventoryBo bo) {
        DecInventory add = BeanUtil.toBean(bo, DecInventory.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改库存信息
     */
    @Override
    @DSTransactional
    public Boolean updateByBo(DecInventoryBo bo) {
        DecInventory currentInventory = baseMapper.selectById(bo.getId());

        if (bo.getFlag() != null && bo.getFlag()){
            //出库逻辑
            this.drugOutBound(bo,currentInventory);
            currentInventory.setDrugAmount( new BigDecimal(bo.getDrugAmount()));
            int affectedRows = inventoryMapper.updateByIdWithOptimisticLock(currentInventory);
            if (affectedRows == 0) {
                throw new ServiceException(currentInventory.getDrugName()+ "库存更新失败，可能已被其他操作修改，请重试");
            }

        } else {
            //非出库逻辑
            if (bo.getDrugSechengPrice() == null || bo.getDrugSellingPrice() == null){
                throw new ServiceException("成本单价或零售单价不能为空");
            }
            if (bo.getDrugSechengPrice().compareTo(new BigDecimal(0.00)) == 0 || bo.getDrugSellingPrice().compareTo(new BigDecimal(0.00)) == 0){
                throw new ServiceException("成本单价或零售单价不能为0");
            }
        }
        //修改库存数据
        DecInventory update = BeanUtil.toBean(bo, DecInventory.class);
        validEntityBeforeSave(update);
        boolean b = baseMapper.updateById(update) > 0;

        //记录减库存
        if (b && bo.getFlag() != null && bo.getFlag()){
            this.outWarehouseRecord(bo);
        }

        if ("1".equals(update.getWarehouseType())){
            DecInventory decInventoryNew = new DecInventory();
            DecInventory decInventory1 = baseMapper.selectOne(new LambdaQueryWrapper<DecInventory>()
                .eq(DecInventory::getDrugCode, update.getDrugCode())
                .eq(DecInventory::getWarehouseType, "2")
            );
            if (decInventory1 != null){
                decInventoryNew.setDrugSellingPrice(update.getDrugSellingPrice());
                decInventoryNew.setId(decInventory1.getId());
                baseMapper.updateById(decInventoryNew);
            }
//            try {
//                ExternalDrugDict externalDrugDict=new ExternalDrugDict();
//                externalDrugDict.setPrice(update.getDrugSellingPrice());
//                externalDrugDict.setCost(update.getDrugSechengPrice());
//                externalDrugDict.setStatus("0".equals(update.getStatus()) ? 1 : 0);
//                externalDrugDict.setDrugCode(update.getDrugCode());
//                externalDrugDict.setSpec(update.getDrugSpecifications());
//                externalDrugDict.setUnit(update.getDrugUnit());
//                iexternalDrugDictService.updateExternalDrugDict(externalDrugDict);
//            } catch (Exception e) {
//                throw new ServiceException("同步数据到开方平台失败，请联系管理员！");
//            }
        }
        return b;
    }

    private void outWarehouseRecord(DecInventoryBo bo) {
        DecOutWarehouse decOutWarehouse = new DecOutWarehouse();
        decOutWarehouse.setPinyin(bo.getPinyin());
        decOutWarehouse.setDrugName(bo.getDrugName());
        decOutWarehouse.setDrugCode(bo.getDrugCode());
        decOutWarehouse.setDrugSpecifications(bo.getDrugSpecifications());
        decOutWarehouse.setDrugUnit(bo.getDrugUnit());
        decOutWarehouse.setDrugSellingPrice(bo.getDrugSellingPrice());
        decOutWarehouse.setDrugSechengPrice(bo.getDrugSechengPrice());
        decOutWarehouse.setDrugAmount(new BigDecimal(bo.getDrugOutBoundAmount()));
        decOutWarehouse.setOutboundRemark(bo.getDrugOutBoundRemark());
        decOutWarehouse.setInventoryId(bo.getId());
        decOutWarehouse.setDrugInfoId(bo.getDrugInfoId());
        decOutWarehouse.setOutboundType("0");
        decOutWarehouse.setWarehouseType(bo.getWarehouseType());
        decOutWarehouse.setOutType(bo.getOutType());
        decOutWarehouse.setHospitalCode(bo.getHospitalCode());
        boolean b = outWarehouseMapper.insert(decOutWarehouse) > 0;
        if (!b) {
            throw new ServiceException("出库记录添加失败,请联系管理员");
        }
    }

    /**
     * 出库逻辑
     */
    private void drugOutBound(DecInventoryBo bo,DecInventory currentInventory) {
        String drugOutBoundAmount = bo.getDrugOutBoundAmount();
        if (StringUtils.isNotBlank(drugOutBoundAmount) && !"0".equals(drugOutBoundAmount) && drugOutBoundAmount != null){
            if (new BigDecimal(drugOutBoundAmount).compareTo(new BigDecimal(bo.getDrugAmount())) > 0){
                throw new ServiceException("出库数量不能大于库存数量");
            }
            bo.setDrugAmount(String.valueOf(currentInventory.getDrugAmount().subtract(new BigDecimal(drugOutBoundAmount))));
            bo.setVersion(currentInventory.getVersion()+1);
        }else{
            throw new ServiceException("请输入出库数量");
        }
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecInventory entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除库存信息
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
            ids.stream().forEach(id -> {
                DecInventory decInventory = baseMapper.selectById(id);
                if (decInventory.getDrugAmount().compareTo(new BigDecimal("0")) > 0){
                    throw new ServiceException("该药品有库存，无法删除,请先进行出库操作！");
                }
                if ("0".equals(decInventory.getStatus())){
                    throw new ServiceException("请先禁用该药品再进行删除操作!");
                }
            });
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public TableDataInfo<List<Map>> inventoryQueryPageList(DecInventoryBo bo, PageQuery pageQuery) {
        // 参数校验
        if (pageQuery == null || pageQuery.getPageSize() == null || pageQuery.getPageNum() == null) {
            throw new ServiceException("分页参数不能为空");
        }

        // 设置分页参数
        Map<String, Object> params = new HashMap<>();
        params.put("pageSize", pageQuery.getPageSize());
        params.put("pageNum", (pageQuery.getPageNum()-1)*pageQuery.getPageSize());
        params.put("orderByColumn", StringUtils.toUnderScoreCase(pageQuery.getOrderByColumn()));
        params.put("isAsc", pageQuery.getIsAsc());
        bo.setParams(params);
        processTimeFields(bo);
        try {
            // 获取分页数据
            List<Map> pageData = baseMapper.inventoryCount(bo);

            // 获取总数（重置分页参数为null）
            bo.setParams(null);
            List<Map> totalData = baseMapper.inventoryCount(bo);
            long totalCount = totalData.size();

            // 构建分页结果
            IPage page = new Page(pageQuery.getPageNum(), pageQuery.getPageSize(), totalCount);
            page.setRecords(pageData);

            return TableDataInfo.build(page);
        } finally {
            // 确保清理params参数，避免影响后续操作
            bo.setParams(null);
        }
    }

    public void processTimeFields(DecInventoryBo bo) {
        processTimeField(bo, bo::getEndTime, bo::setEndTime);
        processTimeField(bo, bo::getBeginTime, bo::setBeginTime);
    }

    private void processTimeField(DecInventoryBo bo,
                                  java.util.function.Supplier<String> getter,
                                  java.util.function.Consumer<String> setter) {
        String timeValue = getter.get();
        if (StringUtils.isNotEmpty(timeValue)) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                LocalDateTime targetDateTime = LocalDateTime.parse(timeValue, formatter);
                LocalDate today = LocalDate.now(ZoneId.systemDefault());

                if (targetDateTime.toLocalDate().isEqual(today) || targetDateTime.toLocalDate().isAfter(today)) {
                    setter.accept(null);
                }
            } catch (DateTimeParseException e) {
                throw new ServiceException("查询失败:"+e.getMessage());
            }
        }
    }

    @Override
    public List<Map> inventoryList(DecInventoryBo bo, HttpServletResponse response) {
        processTimeFields(bo);
        List<Map> totalData = baseMapper.inventoryCount(bo);
        for (Map<String, Object> item : totalData) {
            calculateInventory(item);
        }
        exportExcel(bo,totalData, "库存信息", response);
        return null;
    }

    @Override
    public void export(DecInventoryBo bo, List<DecInventoryVo> list, HttpServletResponse response) {
        try {
            //  创建 Workbook
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("库存");
            Map<Long, DecDrugInfo> drugInfoMap = getDrugInfoMap(list);

            // 根据仓库类型决定查询哪种额外库存
            Map<String, DecInventoryVo> extraInventoryMap = Collections.emptyMap();
            if (StringUtils.isNotEmpty(bo.getWarehouseType())) {
                extraInventoryMap = getPrimaryInventoryMap(list, bo.getWarehouseType());
            }

            fillInventoryData(list, drugInfoMap, extraInventoryMap);

            //  创建表头（根据图片样式修改）
            Row headerRow = sheet.createRow(0);
            String[] headers = {
                "id", "仓库名称", "货位号", "批号", "药品编码", "药品名称",
                "药品总数量","补货数量", "二级库存", "药品规格", "药品单位", "供货商",
                "生产厂商", "产地", "库存上限", "库存下限", "零售单价",
                "成本单价", "助记码", "状态", "药品id", "仓库类型"
            };

            // 设置表头样式（背景色、加粗、居中）
            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);

            // 填充表头
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }




            // 写入数据（从第二行开始）
            int rowNum = 1;
            for (DecInventoryVo vo : list) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(vo.getId().toString());
                row.createCell(1).setCellValue(vo.getWarehouseName());
                row.createCell(2).setCellValue(vo.getDrugPlace());
                row.createCell(3).setCellValue(vo.getBatchNumber());
                row.createCell(4).setCellValue(vo.getDrugCode());
                row.createCell(5).setCellValue(vo.getDrugName());
                row.createCell(6).setCellValue(vo.getDrugAmount() == null ? 0 :vo.getDrugAmount().doubleValue());
                row.createCell(7).setCellValue(vo.getReplenishNum() == null ? 0 :vo.getReplenishNum().doubleValue());
                row.createCell(8).setCellValue(vo.getDrugAmountTwo() == null ? 0 : vo.getDrugAmountTwo().doubleValue());
                row.createCell(9).setCellValue(vo.getDrugSpecifications());
                row.createCell(10).setCellValue(vo.getDrugUnit());
                row.createCell(11).setCellValue(vo.getDrugSupplier());
                row.createCell(12).setCellValue(vo.getDrugProducer());
                row.createCell(13).setCellValue(vo.getDrugOrigin());
                row.createCell(14).setCellValue(vo.getInventoryMaximum() == null ? 0 :vo.getInventoryMaximum().doubleValue());
                row.createCell(15).setCellValue(vo.getInventoryMinimal() == null ? 0 :vo.getInventoryMinimal().doubleValue());
                row.createCell(16).setCellValue(vo.getDrugSellingPrice() == null ? 0 :vo.getDrugSellingPrice().doubleValue());
                row.createCell(17).setCellValue(vo.getDrugSechengPrice() == null ? 0 :vo.getDrugSechengPrice().doubleValue());
                row.createCell(18).setCellValue(vo.getPinyin());
                row.createCell(19).setCellValue(StringUtils.equals("0", vo.getStatus()) ? "启用" : "禁用");
                row.createCell(20).setCellValue(vo.getDrugInfoId().toString());
                row.createCell(21).setCellValue(vo.getWarehouseType());
            }

            for (int i = 0; i < headers.length; i++) {
                try {
                    sheet.autoSizeColumn(i);
                    // 手动调整列宽（可选），防止内容过长
                    int width = sheet.getColumnWidth(i);
                    sheet.setColumnWidth(i, Math.min(width + 1024, 255 * 256)); // 限制最大宽度
                } catch (Exception e) {
                    // 忽略特定列的调整异常
                    sheet.setColumnWidth(i, 15 * 256); // 默认宽度
                }
            }
            // 输出到浏览器
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("库存", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-Disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public TableDataInfo<Map> hospitalInventoryCountQueryPageList(DecInventoryBo bo, PageQuery pageQuery) {
        // 参数校验
        if (pageQuery == null || pageQuery.getPageSize() == null || pageQuery.getPageNum() == null) {
            throw new ServiceException("分页参数不能为空");
        }

        // 确保pageSize和pageNum为正数
        if (pageQuery.getPageSize() <= 0 || pageQuery.getPageNum() <= 0) {
            throw new ServiceException("分页参数必须为正数");
        }

        // 先获取总数（使用优化后的计数查询）
        Long totalCount = baseMapper.hospitalInventoryCount(bo);
        totalCount = (totalCount == null) ? 0L : totalCount;

        // 如果没有数据，直接返回空分页
        if (totalCount == 0) {
            return TableDataInfo.build(new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize(), 0));
        }

        //  设置分页参数
        Map<String, Object> params = new HashMap<>();
        params.put("pageSize", pageQuery.getPageSize());
        params.put("pageNum", (pageQuery.getPageNum() - 1) * pageQuery.getPageSize());

        // 处理排序参数
        if (StringUtils.isNotBlank(pageQuery.getOrderByColumn())) {
            params.put("orderByColumn", StringUtils.toUnderScoreCase(pageQuery.getOrderByColumn()));
            params.put("isAsc", "asc".equalsIgnoreCase(pageQuery.getIsAsc()) ? "ASC" : "DESC");
        }

        bo.setParams(params);

        try {
            // 获取分页数据（使用优化后的明细查询）
            List<Map> pageData = baseMapper.hospitalInventoryMap(bo);

            // 构建分页结果
            IPage<Map> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize(), totalCount);
            page.setRecords(pageData);

            return TableDataInfo.build(page);
        } catch (Exception e) {
            throw new ServiceException("库存查询失败"+ e.getMessage());
        } finally {
            bo.setParams(null);
        }
    }

    @Override
    public List<Map> hospitalInventoryExport(DecInventoryBo bo, HttpServletResponse response) {
        processTimeFields(bo);
        List<Map> totalData = baseMapper.hospitalInventoryMap(bo);
        exportHospitalExcel(bo,totalData, "医院库存信息", response);
        return null;
    }

    public void exportHospitalExcel(DecInventoryBo bo,List<Map> data, String fileName, HttpServletResponse response) {
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException("数据列表不能为空");
        }

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Sheet1");

            // 定义表头
            String[] headers = {
                "医院名称","医院编码", "药品名称", "药品编码", "入库数量", "出库数量", "库存差值"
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


            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("医院库存");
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

            Set<String> hospitalCodes = new HashSet<>();
            for (Map<String, Object> rowData : data) {
                String hospitalCode = (String) rowData.getOrDefault(mapKeyHospitalToProp("医院编码"), "");
                if (StringUtils.isNotBlank(hospitalCode)) {
                    hospitalCodes.add(hospitalCode);
                }
            }


            Map<String, String> hospitalNameMap = queryHospitalNamesByCodes(hospitalCodes);

            // 填充数据
            for (int i = 0; i < data.size(); i++) {
                Row row = sheet.createRow(i + 2);
                Map<String, Object> rowData = data.get(i);
                String hospitalCode = (String) rowData.getOrDefault(mapKeyHospitalToProp("医院编码"), "");
                String hospitalName = hospitalNameMap.getOrDefault(hospitalCode, "未知医院");
                row.createCell(0).setCellValue(hospitalName);
                for (int j = 1; j < headers.length; j++) {
                    String key = mapKeyHospitalToProp(headers[j]);
                    Object value = rowData.getOrDefault(key, "");
                    row.createCell(j).setCellValue(value != null ? value.toString() : "");
                }
            }

            // 添加导出时间和导出人信息
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String exportTime = dateFormat.format(new Date());
            Row footerRow = sheet.createRow(data.size() + 4); // 在数据行之后添加两行空白
            footerRow.createCell(0).setCellValue("导出时间: " + exportTime);


            // 设置响应头
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf-8");
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + encodedFileName + ".xlsx");

            // 写入响应流
            workbook.write(response.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException("导出 Excel 失败", e);
        }
    }

    /**
     * 根据医院编码查询医院名称映射
     */
    private  Map<String, String> queryHospitalNamesByCodes(Set<String> hospitalCodes) {
        Map<String, String> result = new HashMap<>();
        if (hospitalCodes == null || hospitalCodes.isEmpty()) {
            return result;
        }

        try {

            List<SysDictData> hospitalDict = dictDataMapper.selectDictDataByType("hospital_dict");


            Map<String, String> dictMap = Optional.ofNullable(hospitalDict)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(
                    SysDictData::getDictValue,
                    SysDictData::getDictLabel,
                    (existing, replacement) -> existing
                ));


            hospitalCodes.forEach(code -> {
                result.put(code, dictMap.getOrDefault(code, code));
            });

        } catch (Exception e) {


            hospitalCodes.forEach(code -> result.put(code, code));
        }

        return result;
    }

    public static void exportExcel(DecInventoryBo bo,List<Map> data, String fileName, HttpServletResponse response) {
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException("数据列表不能为空");
        }

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Sheet1");

            // 定义表头
            String[] headers = {
                "药品编码", "药品名称", "规格", "单位", "货位号", "零售单价", "库存", "库存总价",
                "入库数量", "入库总价", "出库数量", "出库总价", "处方出库", "处方总价",
                "其他出库", "其他总价", "结余库存", "结余总价", "库存差值"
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

            // 添加一级库存盘点标题
            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("1".equals(bo.getWarehouseType()) ? "一级库存盘点" : "二级库存盘点");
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
                    String key = mapKeyToProp(headers[j]);
                    Object value = rowData.getOrDefault(key, "");
                    row.createCell(j).setCellValue(value != null ? value.toString() : "");
                }

                // 检查是否为库存差值列
                String discrepancyKey = "inventoryDiscrepancy";
                Object discrepancyValue = rowData.getOrDefault(discrepancyKey, "");
                if (discrepancyValue != null) {
                    try {
                        double discrepancy = Double.parseDouble(discrepancyValue.toString());
                        if (discrepancy < 0) {
                            for (int j = 0; j < headers.length; j++) {
                                row.getCell(j).setCellStyle(positiveStyle);
                            }
                        } else if (discrepancy > 0) {
                            for (int j = 0; j < headers.length; j++) {
                                row.getCell(j).setCellStyle(negativeStyle);
                            }
                        }
                    } catch (NumberFormatException e) {
                        // 如果值不是数字，保持默认样式
                    }
                }
            }

            // 添加导出时间和导出人信息
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String exportTime = dateFormat.format(new Date());
            Row footerRow = sheet.createRow(data.size() + 4); // 在数据行之后添加两行空白
            footerRow.createCell(0).setCellValue("导出时间: " + exportTime);


            // 设置响应头
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf-8");
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + encodedFileName + ".xlsx");

            // 写入响应流
            workbook.write(response.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException("导出 Excel 失败", e);
        }
    }

    public static Map<String, Object> calculateInventory(Map<String, Object> item) {
        double historicalInventory = convertToDouble(item.get("historicalInventory"));
        double currentInventory = convertToDouble(item.get("currentInventory"));
        double historicalOutbound = convertToDouble(item.get("historicalOutbound"));
        double currentOutbound = convertToDouble(item.get("currentOutbound"));
        double historicalPOutbound = convertToDouble(item.get("historicalPOutbound"));
        double currentPOutbound = convertToDouble(item.get("currentPOutbound"));
        double historicalNOutbound = convertToDouble(item.get("historicalNOutbound"));
        double currentNOutbound = convertToDouble(item.get("currentNOutbound"));
        double drugAmount = convertToDouble(item.get("drugAmount"));
        double drugSellingPrice = convertToDouble(item.get("drugSellingPrice"));
        double surplusInventory = convertToDouble(item.get("surplusInventory"));

        // 计算各种总计
        double totalInventory = historicalInventory + currentInventory;
        double totalOutbound = historicalOutbound + currentOutbound;
        double totalPOutbound = historicalPOutbound + currentPOutbound;
        double totalNOutbound = historicalNOutbound + currentNOutbound;

        // 计算各种总金额
        double totalAmount = drugAmount * drugSellingPrice;
        double totalInventoryPrice = totalInventory * drugSellingPrice;
        double totalOutboundPric = totalOutbound * drugSellingPrice;
        double totalPOutboundPrice = totalPOutbound * drugSellingPrice;
        double totalNOutboundPrice = totalNOutbound * drugSellingPrice;
        double surplusInventoryPrice = surplusInventory * drugSellingPrice;

        item.put("totalInventory", String.format("%.2f", totalInventory));
        item.put("totalOutbound", String.format("%.2f", totalOutbound));
        item.put("totalPOutbound", String.format("%.2f", totalPOutbound));
        item.put("totalNOutbound", String.format("%.2f", totalNOutbound));
        item.put("totalAmount", String.format("%.2f", totalAmount));
        item.put("totalInventoryPrice", String.format("%.2f", totalInventoryPrice));
        item.put("totalOutboundPric", String.format("%.2f", totalOutboundPric));
        item.put("totalPOutboundPrice", String.format("%.2f", totalPOutboundPrice));
        item.put("totalNOutboundPrice", String.format("%.2f", totalNOutboundPrice));
        item.put("surplusInventoryPrice", String.format("%.2f", surplusInventoryPrice));

        return item;
    }

    private static double convertToDouble(Object value) {
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        } else if (value instanceof String) {
            try {
                return Double.parseDouble((String) value);
            } catch (NumberFormatException e) {
                return 0.0;
            }
        }
        return 0.0;
    }

    private static String mapKeyToProp(String header) {
        switch (header) {
            case "药品编码": return "drugCode";
            case "药品名称": return "drugName";
            case "规格": return "drugSpecifications";
            case "单位": return "drugUnit";
            case "货位号": return "drugPlace";
            case "零售单价": return "drugSellingPrice";
            case "库存": return "drugAmount";
            case "库存总价": return "totalAmount";
            case "入库数量": return "totalInventory";
            case "入库总价": return "totalInventoryPrice";
            case "出库数量": return "totalOutbound";
            case "出库总价": return "totalOutboundPric";
            case "处方出库": return "totalPOutbound";
            case "处方总价": return "totalPOutboundPrice";
            case "其他出库": return "totalNOutbound";
            case "其他总价": return "totalNOutboundPrice";
            case "结余库存": return "surplusInventory";
            case "结余总价": return "surplusInventoryPrice";
            case "库存差值": return "inventoryDiscrepancy";
            default: return "";
        }
    }

    private static String mapKeyHospitalToProp(String header) {
        switch (header) {
            case "医院名称": return "hospitalName";
            case "医院编码": return "hospitalCode";
            case "药品名称": return "drugName";
            case "药品编码": return "drugCode";
            case "入库数量": return "totalInAmount";
            case "出库数量": return "totalOutAmount";
            case "库存差值": return "currentInventory";
            default: return "";
        }
    }

}
