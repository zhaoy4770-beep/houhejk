package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.DecDrugInfo;
import com.ruoyi.dec.domain.DecPurchaseInventoryRecord;
import com.ruoyi.dec.domain.bo.DecDrugInfoBo;
import com.ruoyi.dec.domain.bo.DecInventoryBo;
import com.ruoyi.dec.domain.vo.DecDrugInfoVo;
import com.ruoyi.dec.mapper.DecPurchaseInventoryRecordMapper;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecPurchaseInventoryBo;
import com.ruoyi.dec.domain.vo.DecPurchaseInventoryVo;
import com.ruoyi.dec.domain.DecPurchaseInventory;
import com.ruoyi.dec.mapper.DecPurchaseInventoryMapper;
import com.ruoyi.dec.service.IDecPurchaseInventoryService;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

import static com.ruoyi.dec.service.impl.DecInventoryServiceImpl.calculateInventory;

/**
 * 集采库存Service业务层处理
 *
 * @author ruoyi
 * @date 2025-07-10
 */
@RequiredArgsConstructor
@Service
public class DecPurchaseInventoryServiceImpl implements IDecPurchaseInventoryService {

    private final DecPurchaseInventoryMapper baseMapper;

    private final DecPurchaseInventoryRecordMapper inventoryRecordMapper;

    /**
     * 查询集采库存
     */
    @Override
    public DecPurchaseInventoryVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询集采库存列表
     */
    @Override
    public TableDataInfo<DecPurchaseInventoryVo> queryPageList(DecPurchaseInventoryBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecPurchaseInventory> lqw = buildQueryWrapper(bo);
        Page<DecPurchaseInventoryVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询集采库存列表
     */
    @Override
    public List<DecPurchaseInventoryVo> queryList(DecPurchaseInventoryBo bo) {
        LambdaQueryWrapper<DecPurchaseInventory> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecPurchaseInventory> buildQueryWrapper(DecPurchaseInventoryBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecPurchaseInventory> lqw = Wrappers.lambdaQuery();

        // 基础查询条件
        lqw.eq(StringUtils.isNotBlank(bo.getDrugCode()), DecPurchaseInventory::getDrugCode, bo.getDrugCode());
        lqw.like(StringUtils.isNotBlank(bo.getDrugName()), DecPurchaseInventory::getDrugName, bo.getDrugName());
        lqw.eq(StringUtils.isNotBlank(bo.getHospitalCode()), DecPurchaseInventory::getHospitalCode, bo.getHospitalCode());
        lqw.like(StringUtils.isNotBlank(bo.getHospitalName()), DecPurchaseInventory::getHospitalName, bo.getHospitalName());

        // 如果 addType = "1"，则添加日期范围冲突检查
        if (StringUtils.isNotEmpty(bo.getAddType()) && bo.getAddType().equals("1")) {
            lqw.and(wrapper -> wrapper
                // 新记录的开始日期在已有记录的有效期内
                .le(bo.getValidStartDate() != null, DecPurchaseInventory::getValidStartDate, bo.getValidStartDate())
                .ge(bo.getValidStartDate() != null, DecPurchaseInventory::getValidEndDate, bo.getValidStartDate())

                .or(wrapper2 -> wrapper2
                    // 新记录的结束日期在已有记录的有效期内
                    .le(bo.getValidEndDate() != null, DecPurchaseInventory::getValidStartDate, bo.getValidEndDate())
                    .ge(bo.getValidEndDate() != null, DecPurchaseInventory::getValidEndDate, bo.getValidEndDate())
                )

                .or(wrapper3 -> wrapper3
                    // 已有记录完全包含新记录的有效期
                    .le(bo.getValidStartDate() != null, DecPurchaseInventory::getValidStartDate, bo.getValidStartDate())
                    .ge(bo.getValidEndDate() != null, DecPurchaseInventory::getValidEndDate, bo.getValidEndDate())
                )
            );
        }

        return lqw;
    }

    /**
     * 新增集采库存
     */
    @Override
    public Boolean insertByBo(DecPurchaseInventoryBo bo) {

        DecPurchaseInventory add = BeanUtil.toBean(bo, DecPurchaseInventory.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
            DecPurchaseInventoryRecord inventoryRecord = new DecPurchaseInventoryRecord();
            inventoryRecord.setType("1");
            inventoryRecord.setInventoryId(add.getId());
            inventoryRecord.setDrugAmount(add.getDrugAmount());
            inventoryRecord.setDrugName(add.getDrugName());
            inventoryRecord.setDrugCode(add.getDrugCode());
            inventoryRecordMapper.insert(inventoryRecord);
        }
        return flag;
    }

    /**
     * 判断集采信息是否已存在
     */
    private boolean isDrugInfoExists(DecPurchaseInventoryBo bo) {
        LambdaQueryWrapper<DecPurchaseInventory> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(DecPurchaseInventory::getDrugName, bo.getDrugName())
            .eq(DecPurchaseInventory::getHospitalCode, bo.getHospitalCode());

        List<DecPurchaseInventoryVo> decDrugInfoVos = baseMapper.selectVoList(queryWrapper);
        return !decDrugInfoVos.isEmpty();
    }
    /**
     * 修改集采库存
     */
    @Override
    @Transactional
    public Boolean updateByBo(DecPurchaseInventoryBo bo) {
        try {
            //  参数校验
            if (bo == null || bo.getId() == null) {
                throw new IllegalArgumentException("参数不能为空，且ID必须提供");
            }

            DecPurchaseInventory update;

            //  判断操作类型（增加/扣减）
            if (bo.getAmount() != null) {

                //  查询当前库存记录
                update = baseMapper.selectById(bo.getId());
                if (update == null) {
                    throw new RuntimeException("未找到对应的集采库存记录，ID: " + bo.getId());
                }

                //  根据操作类型调整库存
                if (bo.getOperationType() != null) {
                    if (StringUtils.equals("1",bo.getOperationType())) {
                        // 增加库存
                        update.setDrugAmount(update.getDrugAmount().add(bo.getAmount()));
                    } else if (StringUtils.equals("2",bo.getOperationType())) {
                        // 扣减库存
                        if (update.getDrugAmount().compareTo(bo.getAmount()) < 0) {
                            throw new RuntimeException("库存不足，当前库存: " + update.getDrugAmount() + ", 需扣减: " + bo.getAmount());
                        }
                        update.setDrugAmount(update.getDrugAmount().subtract(bo.getAmount()));
                    } else {
                        throw new IllegalArgumentException("无效的操作类型: " + bo.getOperationType());
                    }
                } else {
                    // 如果没有指定操作类型，默认扣减
                    if (update.getDrugAmount().compareTo(bo.getAmount()) < 0) {
                        throw new RuntimeException("库存不足，当前库存: " + update.getDrugAmount() + ", 需扣减: " + bo.getAmount());
                    }
                    update.setDrugAmount(update.getDrugAmount().subtract(bo.getAmount()));
                }

                // 加/减 库存  添加入库记录
                DecPurchaseInventoryRecord inventoryRecord = new DecPurchaseInventoryRecord();
                inventoryRecord.setType(StringUtils.isEmpty(bo.getOperationType()) ? "2" : bo.getOperationType());
                inventoryRecord.setInventoryId(update.getId());
                inventoryRecord.setDrugAmount(bo.getAmount());
                inventoryRecord.setDrugName(bo.getDrugName());
                inventoryRecord.setDrugCode(bo.getDrugCode());
                inventoryRecordMapper.insert(inventoryRecord);

            } else {

                update = BeanUtil.toBean(bo, DecPurchaseInventory.class);
            }


            validEntityBeforeSave(update);

            return baseMapper.updateById(update) > 0;
        } catch (Exception e) {
            throw new RuntimeException("更新集采库存失败", e);
        }
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecPurchaseInventory entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除集采库存
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public void export(List<DecPurchaseInventoryVo> list, HttpServletResponse response) {
        try {
            // 1. 创建 Workbook
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("集采库存");

            // 2. 创建第一行（中文表头）
            Row row1 = sheet.createRow(0);
            row1.createCell(0).setCellValue("药品编码");
            row1.createCell(1).setCellValue("药品名称");
            row1.createCell(2).setCellValue("医院编码");
            row1.createCell(3).setCellValue("医院名称");
            row1.createCell(4).setCellValue("集采库存");
            row1.createCell(5).setCellValue("状态");
            row1.createCell(6).setCellValue("维护人");

            // 3. 创建第二行（数据库字段名）
            Row row2 = sheet.createRow(1);
            row2.createCell(0).setCellValue("drug_code");
            row2.createCell(1).setCellValue("drug_name");
            row2.createCell(2).setCellValue("hospital_code");
            row2.createCell(3).setCellValue("hospital_name");
            row2.createCell(4).setCellValue("drug_amount");
            row2.createCell(5).setCellValue("status");
            row2.createCell(6).setCellValue("add_people");

            // 4. 写入数据（从第三行开始）
            int rowNum = 2;
            for (DecPurchaseInventoryVo vo : list) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(vo.getDrugCode());
                row.createCell(1).setCellValue(vo.getDrugName());
                row.createCell(2).setCellValue(vo.getHospitalCode());
                row.createCell(3).setCellValue(vo.getHospitalName());
                row.createCell(4).setCellValue(vo.getDrugAmount().doubleValue());
                row.createCell(5).setCellValue(StringUtils.equals("0",vo.getStatus())?"启用":"禁用");
                row.createCell(6).setCellValue(vo.getAddPeople());
            }

            // 5. 输出到浏览器
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("集采库存", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public TableDataInfo<Map> getPurchaseComsume(DecPurchaseInventoryBo bo, PageQuery pageQuery) {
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
        try {
            // 获取分页数据
            List<Map> pageData = baseMapper.getPurchaseComsume(bo);

            // 获取总数（重置分页参数为null）
            bo.setParams(null);
            List<Map> totalData = baseMapper.getPurchaseComsume(bo);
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

    @Override
    public void purchaseConsumeExport(DecPurchaseInventoryBo bo, HttpServletResponse response) {
        List<Map> totalData = baseMapper.getPurchaseComsume(bo);
        exportExcel(bo, totalData, "集采消耗统计", response);
    }

    public static void exportExcel(DecPurchaseInventoryBo bo, List<Map> data, String fileName, HttpServletResponse response) {
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException("数据列表不能为空");
        }

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Sheet1");

            // 定义表头
            String[] headers = {
                "药品编码", "药品名称", "医院名称", "本期使用量", "本期剩余量",
                "本期总量", "有效期开始", "有效期结束"
            };

            // 表头样式
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // 标题样式
            CellStyle titleStyle = workbook.createCellStyle();
            Font titleFont = workbook.createFont();
            titleFont.setFontHeightInPoints((short) 16);
            titleFont.setBold(true);
            titleStyle.setFont(titleFont);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);
            titleStyle.setVerticalAlignment(VerticalAlignment.CENTER);

            // 数字样式
            CellStyle numberStyle = workbook.createCellStyle();
            numberStyle.setAlignment(HorizontalAlignment.RIGHT);
            DataFormat format = workbook.createDataFormat();
            numberStyle.setDataFormat(format.getFormat("#,##0.00"));

            // 日期样式
            CellStyle dateStyle = workbook.createCellStyle();
            dateStyle.setDataFormat(format.getFormat("yyyy-mm-dd"));

            // 负数样式
            CellStyle negativeStyle = workbook.createCellStyle();
            negativeStyle.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
            negativeStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            negativeStyle.setDataFormat(format.getFormat("#,##0.00"));


            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("集采库存消耗统计");
            titleCell.setCellStyle(titleStyle);
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, headers.length - 1));


            Row headerRow = sheet.createRow(1);
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }


            for (int i = 0; i < data.size(); i++) {
                Row row = sheet.createRow(i + 2);
                Map<String, Object> rowData = data.get(i);

                for (int j = 0; j < headers.length; j++) {
                    Cell cell = row.createCell(j);
                    String header = headers[j];
                    String key = mapKeyToProp(header);
                    Object value = rowData.getOrDefault(key, "");

                    // 处理不同类型的数据
                    if (value == null || value.toString().isEmpty()) {
                        cell.setCellValue("");
                    } else if (header.contains("量") || header.contains("本期总量")) {
                        // 数字类型
                        try {
                            double numValue = Double.parseDouble(value.toString());
                            cell.setCellValue(numValue);
                            cell.setCellStyle(numValue < 0 ? negativeStyle : numberStyle);
                        } catch (NumberFormatException e) {
                            cell.setCellValue(value.toString());
                        }
                    } else if (header.contains("日期")) {
                        // 日期类型
                        try {
                            Date dateValue = new SimpleDateFormat("yyyy-MM-dd").parse(value.toString());
                            cell.setCellValue(dateValue);
                            cell.setCellStyle(dateStyle);
                        } catch (Exception e) {
                            cell.setCellValue(value.toString());
                        }
                    } else {
                        // 普通文本
                        cell.setCellValue(value.toString());
                    }
                }
            }


            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
                // 设置最小列宽（避免过窄）
                if (sheet.getColumnWidth(i) < 3800) {
                    sheet.setColumnWidth(i, 3800);
                }
            }


            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String exportTime = dateFormat.format(new Date());
            Row footerRow = sheet.createRow(data.size() + 4);
            footerRow.createCell(0).setCellValue("导出时间: " + exportTime);


            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-Disposition", "attachment;filename*=utf-8''" + encodedFileName + ".xlsx");
            workbook.write(response.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException("导出 Excel 失败", e);
        }
    }

    private static String mapKeyToProp(String header) {
        switch (header) {
            case "药品编码": return "drug_code";
            case "药品名称": return "drug_name";
            case "医院名称": return "hospital_name";
            case "本期使用量": return "total_consumed";
            case "本期剩余量": return "current_inventory";
            case "本期总量": return "remaining_inventory";
            case "有效期开始": return "valid_start_date";
            case "有效期结束": return "valid_end_date";
            default: return "";
        }
    }

}
