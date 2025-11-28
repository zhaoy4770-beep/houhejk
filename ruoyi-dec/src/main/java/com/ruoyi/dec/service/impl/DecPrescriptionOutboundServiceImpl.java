package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.sql.SqlUtils;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.DecDrugInfo;
import com.ruoyi.dec.domain.DecInventory;
import com.ruoyi.dec.domain.bo.DecInventoryBo;
import com.ruoyi.dec.domain.vo.DecDrugInfoVo;
import com.ruoyi.dec.domain.vo.DecInventoryVo;
import com.ruoyi.dec.mapper.DecDrugInfoMapper;
import com.ruoyi.dec.mapper.DecInventoryMapper;
import io.reactivex.rxjava3.internal.functions.Functions;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecPrescriptionOutboundBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionOutboundVo;
import com.ruoyi.dec.domain.DecPrescriptionOutbound;
import com.ruoyi.dec.mapper.DecPrescriptionOutboundMapper;
import com.ruoyi.dec.service.IDecPrescriptionOutboundService;

import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 处方出库管理Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-29
 */
@RequiredArgsConstructor
@Service
public class DecPrescriptionOutboundServiceImpl implements IDecPrescriptionOutboundService {

    private final DecPrescriptionOutboundMapper baseMapper;
    private final DecInventoryMapper decInventoryMapper;

    /**
     * 查询处方出库管理
     */
    @Override
    public DecPrescriptionOutboundVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询处方出库管理列表
     */
    @Override
    public TableDataInfo<DecPrescriptionOutboundVo> queryPageList(DecPrescriptionOutboundBo bo, PageQuery pageQuery) {
       return getDecPrescriptionVoList(bo,pageQuery);
    }
    public TableDataInfo<DecPrescriptionOutboundVo> tab2(DecPrescriptionOutboundBo bo, PageQuery pageQuery){
        QueryWrapper<DecPrescriptionOutbound> lqw = buildQueryWrapper(bo);
        return TableDataInfo.build(baseMapper.selectVoList(lqw));
    }

    public TableDataInfo<DecPrescriptionOutboundVo> getDecPrescriptionVoList(DecPrescriptionOutboundBo bo, PageQuery pageQuery) {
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

        if(StringUtils.isNotEmpty(bo.getSearchType())){
            switch (bo.getSearchType()) {
                case "医院":
                    params.put("groupName", "hospital_code");
                    break;
                case "药材":
                    params.put("groupName", "drug_code");
                    break;
            }
        }
        bo.setParams(params);

        try {
            // 获取分页数据
            List<DecPrescriptionOutboundVo> pageData = baseMapper.selectGroupedData(bo);

            // 总数查询
            params.put("pageSize", null);
            params.put("pageNum", null);
            Long totalCount = baseMapper.selectGroupedDataCount(bo);

            // 构建分页结果
            IPage page = new Page(pageQuery.getPageNum(), pageQuery.getPageSize(), totalCount != null ? totalCount : 0);
            page.setRecords(pageData);

            return TableDataInfo.build(page);
        } finally {
            // 确保清理params参数，避免影响后续操作
            bo.setParams(null);
        }
    }

    /**
     * 查询处方出库管理列表
     */
    @Override
    public List<DecPrescriptionOutboundVo> queryList(DecPrescriptionOutboundBo bo) {
//        QueryWrapper<DecPrescriptionOutbound> lqw = buildQueryWrapper(bo);
//        return baseMapper.selectVoList(lqw);
        Map<String, Object> params = new HashMap<>();
        if(StringUtils.isNotEmpty(bo.getSearchType())){
            switch (bo.getSearchType()) {
                case "医院":
                    params.put("groupName", "hospital_code");
                    break;
                case "药材":
                    params.put("groupName", "drug_code");
                    break;
            }
        }
        bo.setParams(params);
        List<DecPrescriptionOutboundVo> pageData = baseMapper.selectGroupedData(bo);
        return pageData;
    }

    private QueryWrapper<DecPrescriptionOutbound> buildQueryWrapper(DecPrescriptionOutboundBo bo) {
        Map<String, Object> params = bo.getParams();
        QueryWrapper<DecPrescriptionOutbound> lqw = new QueryWrapper<>();
        lqw.eq(StringUtils.isNotBlank(bo.getPrescriptionNo()), "prescription_no", bo.getPrescriptionNo());
        lqw.like(StringUtils.isNotBlank(bo.getHospitalName()), "hospital_name", bo.getHospitalName());
        lqw.eq(StringUtils.isNotBlank(bo.getHospitalCode()), "hospital_code", bo.getHospitalCode());
        lqw.like(StringUtils.isNotBlank(bo.getPatientName()), "patient_name", bo.getPatientName());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugCode()), "drug_code", bo.getDrugCode());
        lqw.like(StringUtils.isNotBlank(bo.getDrugName()), "drug_name", bo.getDrugName());
        lqw.like(StringUtils.isNotBlank(bo.getPinyin()), "pinyin", bo.getPinyin());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehouseType()), "warehouse_type", bo.getWarehouseType());
        lqw.between(bo.getBeginTime() != null && bo.getEndTime() != null,
            "create_time", bo.getBeginTime(), bo.getEndTime() );
        if(StringUtils.isNotEmpty(bo.getSearchType()) ) {
            buildQueryWrapperGroup(lqw,bo);
        } else {
            lqw.select("id", "prescription_no", "hospital_name", "hospital_code",
                "patient_name", "drug_code", "drug_name", "pinyin","pairs","drug_secheng_price",
                "drug_selling_price","drug_amount","drug_specifications","drug_unit",
                "warehouse_type", "create_time");
        }
        return lqw;
    }

    private void buildQueryWrapperGroup(QueryWrapper<DecPrescriptionOutbound> lqw, DecPrescriptionOutboundBo bo) {
        String groupName = "drug_code"; // 默认值
        switch (bo.getSearchType()) {
            case "医院":
                groupName = "hospital_code";
                break;
            case "药材":
                groupName = "drug_code";
                break;
        }

        lqw.groupBy(groupName);
        // 动态生成 select 字段
        List<String> selectFields = new ArrayList<>();
        selectFields.add(groupName); // 添加分组字段

        // 根据分组字段添加其他字段
        if (StringUtils.equals("drug_code",groupName)) {
            selectFields.add("MAX(hospital_code) as hospital_code");
        } else {
            selectFields.add("MAX(drug_code) as drug_code");
            selectFields.add("count(prescription_no) as prescription_sum");
        }

        // 添加其他字段
        selectFields.add("MAX(drug_name) as drug_name");
        selectFields.add("MAX(hospital_name) as hospital_name");
        selectFields.add("MAX(patient_name) as patient_name");
        selectFields.add("MAX(pinyin) as pinyin");
        selectFields.add("MAX(drug_specifications) as drug_specifications");
        selectFields.add("MAX(drug_unit) as drug_unit");
        selectFields.add("MAX(drug_secheng_price) as drug_secheng_price");
        selectFields.add("SUM(drug_amount) as drug_amount");
        selectFields.add("SUM(pairs) as pairs");
        selectFields.add("MAX(drug_selling_price) as drug_selling_price");
        selectFields.add("SUM(drug_selling_price * drug_amount) as drug_price");
        lqw.select(selectFields.toArray(new String[0]));
    }

    /**
     * 新增处方出库管理
     */
    @Override
    public Boolean insertByBo(DecPrescriptionOutboundBo bo) {
        DecPrescriptionOutbound add = BeanUtil.toBean(bo, DecPrescriptionOutbound.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改处方出库管理
     */
    @Override
    public Boolean updateByBo(DecPrescriptionOutboundBo bo) {
        DecPrescriptionOutbound update = BeanUtil.toBean(bo, DecPrescriptionOutbound.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecPrescriptionOutbound entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除处方出库管理
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public void export(List<DecPrescriptionOutboundVo> list, DecPrescriptionOutboundBo bo, HttpServletResponse response) {

        Map<String, String> headers = new LinkedHashMap<>();
        Map<String, Integer> columnWidths = new LinkedHashMap<>();

        if (StringUtils.isNotEmpty(bo.getSearchType())) {
            if ("医院".equals(bo.getSearchType())) {

                headers.put("hospitalName", "医院名称");
                headers.put("hospitalCode", "医院编码");
                headers.put("prescriptionSum", "处方数量");
                headers.put("pairs", "总副数");
                headers.put("drugAmount", "出库总量");
                headers.put("totalSechengPrice", "进货总价");
                headers.put("drugMoney", "集采金额");
                headers.put("drugPrice", "销售总价");


                columnWidths.put("hospitalName", 25);
                columnWidths.put("hospitalCode", 15);
                columnWidths.put("prescriptionSum", 12);
                columnWidths.put("pairs", 10);
                columnWidths.put("drugAmount", 12);
                columnWidths.put("totalSechengPrice", 15);
                columnWidths.put("drugMoney", 15);
                columnWidths.put("drugPrice", 15);

            } else if ("药材".equals(bo.getSearchType())) {

                headers.put("drugCode", "药品编码");
                headers.put("pinyin", "助记码");
                headers.put("drugName", "药品名称");
                headers.put("drugSpecifications", "规格");
                headers.put("drugUnit", "单位");
                headers.put("drugSechengPrice", "成本单价");
                headers.put("drugSellingPrice", "零售单价");
                headers.put("drugAmount", "出库总量");
                headers.put("totalSechengPrice", "成本总价");
                headers.put("drugPrice", "销售总价");


                columnWidths.put("drugCode", 15);
                columnWidths.put("pinyin", 12);
                columnWidths.put("drugName", 25);
                columnWidths.put("drugSpecifications", 20);
                columnWidths.put("drugUnit", 10);
                columnWidths.put("drugSechengPrice", 12);
                columnWidths.put("drugSellingPrice", 12);
                columnWidths.put("drugAmount", 12);
                columnWidths.put("totalSechengPrice", 15);
                columnWidths.put("drugPrice", 15);
            }
        } else {

            headers.put("prescriptionNo", "处方号");
            headers.put("hospitalName", "医院名称");
            headers.put("patientName", "患者姓名");
            headers.put("drugCode", "药品编码");
            headers.put("drugName", "药品名称");
            headers.put("drugSpecifications", "规格");
            headers.put("drugUnit", "单位");
            headers.put("drugSechengPrice", "成本价");
            headers.put("drugSellingPrice", "零售价");
            headers.put("pairs", "副数");
            headers.put("drugAmount", "数量");
//            headers.put("totalPrice", "总价");
            headers.put("createBy", "操作人");


            columnWidths.put("prescriptionNo", 18);
            columnWidths.put("hospitalName", 25);
            columnWidths.put("patientName", 15);
            columnWidths.put("drugCode", 15);
            columnWidths.put("drugName", 25);
            columnWidths.put("drugSpecifications", 20);
            columnWidths.put("drugUnit", 10);
            columnWidths.put("drugSechengPrice", 12);
            columnWidths.put("drugSellingPrice", 12);
            columnWidths.put("pairs", 8);
            columnWidths.put("drugAmount", 10);
//            columnWidths.put("totalPrice", 12);
            columnWidths.put("createBy", 12);
        }


        try {
            // 创建工作簿
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("处方出库管理");

            // 创建标题行
            Row headerRow = sheet.createRow(0);
            int colNum = 0;
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                Cell cell = headerRow.createCell(colNum++);
                cell.setCellValue(entry.getValue());
                // 设置标题样式
                CellStyle headerStyle = workbook.createCellStyle();
                Font headerFont = workbook.createFont();
                headerFont.setBold(true);
                headerStyle.setFont(headerFont);
                cell.setCellStyle(headerStyle);
            }

            // 填充数据行
            int rowNum = 1;
            for (DecPrescriptionOutboundVo vo : list) {
                Row row = sheet.createRow(rowNum++);
                colNum = 0;
                for (String field : headers.keySet()) {
                    Cell cell = row.createCell(colNum++);
                    Object value = getFieldValue(vo, field);
                    if (value != null) {
                        if (value instanceof Number) {
                            cell.setCellValue(((Number) value).doubleValue());
                            CellStyle style = workbook.createCellStyle();
                            style.setAlignment(HorizontalAlignment.RIGHT);
                            cell.setCellStyle(style);
                        } else {
                            cell.setCellValue(value.toString());
                        }
                    }
                }
            }


            Row summaryRow = sheet.createRow(rowNum++);
            Cell summaryCell = summaryRow.createCell(0);
            summaryCell.setCellValue("汇总");

            // 设置汇总行样式
            CellStyle summaryStyle = workbook.createCellStyle();
            Font summaryFont = workbook.createFont();
            summaryFont.setBold(true);
            summaryStyle.setFont(summaryFont);
            summaryCell.setCellStyle(summaryStyle);

            // 根据不同的搜索类型计算汇总值
            if (StringUtils.isNotEmpty(bo.getSearchType())) {
                if ("医院".equals(bo.getSearchType())) {


                    double totalPairs = list.stream()
                        .mapToDouble(vo -> getFieldValue(vo, "pairs") == null ? 0 : ((Number) getFieldValue(vo, "pairs")).doubleValue())
                        .sum();
                    double drugAmount = list.stream()
                        .mapToDouble(vo -> getFieldValue(vo, "drugAmount") == null ? 0 : ((Number) getFieldValue(vo, "drugAmount")).doubleValue())
                        .sum();
                    double totalSechengPrice = list.stream()
                        .mapToDouble(vo -> getFieldValue(vo, "totalSechengPrice") == null ? 0 : ((Number) getFieldValue(vo, "totalSechengPrice")).doubleValue())
                        .sum();
                    double drugMoney = list.stream()
                        .mapToDouble(vo -> getFieldValue(vo, "drugMoney") == null ? 0 : ((Number) getFieldValue(vo, "drugMoney")).doubleValue())
                        .sum();
                    double drugPrice = list.stream()
                        .mapToDouble(vo -> getFieldValue(vo, "drugPrice") == null ? 0 : ((Number) getFieldValue(vo, "drugPrice")).doubleValue())
                        .sum();

//                    summaryRow.createCell(2).setCellValue(totalPrescriptionSum);
                    summaryRow.createCell(3).setCellValue(totalPairs);
                    summaryRow.createCell(4).setCellValue(drugAmount);
                    summaryRow.createCell(5).setCellValue(totalSechengPrice);
                    summaryRow.createCell(6).setCellValue(drugMoney);
                    summaryRow.createCell(7).setCellValue(drugPrice);

                } else if ("药材".equals(bo.getSearchType())) {

                    double totalDrugAmount = list.stream()
                        .mapToDouble(vo -> getFieldValue(vo, "drugAmount") == null ? 0 : ((Number) getFieldValue(vo, "drugAmount")).doubleValue())
                        .sum();
                    double totalSechengPrice = list.stream()
                        .mapToDouble(vo -> getFieldValue(vo, "totalSechengPrice") == null ? 0 : ((Number) getFieldValue(vo, "totalSechengPrice")).doubleValue())
                        .sum();
                    double drugPrice = list.stream()
                        .mapToDouble(vo -> getFieldValue(vo, "drugPrice") == null ? 0 : ((Number) getFieldValue(vo, "drugPrice")).doubleValue())
                        .sum();


                    summaryRow.createCell(7).setCellValue(totalDrugAmount);
                    summaryRow.createCell(8).setCellValue(totalSechengPrice);
                    summaryRow.createCell(9).setCellValue(drugPrice);
                }
            } else {

                double totalPairs = list.stream()
                    .mapToDouble(vo -> getFieldValue(vo, "pairs") == null ? 0 : ((Number) getFieldValue(vo, "pairs")).doubleValue())
                    .sum();
                double totalAmount = list.stream()
                    .mapToDouble(vo -> getFieldValue(vo, "drugAmount") == null ? 0 : ((Number) getFieldValue(vo, "drugAmount")).doubleValue())
                    .sum();
                double totalPrice = list.stream()
                    .mapToDouble(vo -> getFieldValue(vo, "totalPrice") == null ? 0 : ((Number) getFieldValue(vo, "totalPrice")).doubleValue())
                    .sum();

                summaryRow.createCell(9).setCellValue(totalPairs); // 副数
                summaryRow.createCell(10).setCellValue(totalAmount); // 数量
//                summaryRow.createCell(11).setCellValue(totalPrice); // 总价
            }


            Row infoRow = sheet.createRow(rowNum + 1); // 留一行空行
            infoRow.createCell(0).setCellValue("导出时间:");
            infoRow.createCell(1).setCellValue(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));

            Row operatorRow = sheet.createRow(rowNum + 2);
            operatorRow.createCell(0).setCellValue("操作人:");
             operatorRow.createCell(1).setCellValue(LoginHelper.getUsername());

            Row conditionRow = sheet.createRow(rowNum + 3);
            conditionRow.createCell(0).setCellValue("查询条件:");
            StringBuilder conditionText = new StringBuilder();
//            if (StringUtils.isNotEmpty(bo.getSearchType())) {
//                conditionText.append("搜索类型: ").append(bo.getSearchType());
//                conditionRow.createCell(1).setCellValue(conditionText.toString());
//            }


            conditionText = new StringBuilder();
            if (StringUtils.isNotEmpty(bo.getHospitalName())) {
                conditionText.append("医院名称: ").append(bo.getHospitalName());
                conditionRow.createCell(1).setCellValue(conditionText.toString());
            }


            conditionText = new StringBuilder();
            if (StringUtils.isNotEmpty(bo.getBeginTime())) {
                conditionText.append("出库时间: ").append(bo.getBeginTime()+"  -  ").append(bo.getEndTime());
                conditionRow.createCell(2).setCellValue(conditionText.toString());
            }

            conditionText = new StringBuilder();
            if (StringUtils.isNotEmpty(bo.getBeginPrescriptionTime())) {
                conditionText.append("开方时间: ").append(bo.getBeginPrescriptionTime()+"  -  ").append(bo.getEndPrescriptionTime());
                conditionRow.createCell(3).setCellValue(conditionText.toString());
            }
            // 设置列宽
            colNum = 0;
            for (Map.Entry<String, Integer> entry : columnWidths.entrySet()) {
                sheet.setColumnWidth(colNum++, entry.getValue() * 256);
            }

            // 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("处方出库", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-Disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (Exception e) {
            throw new RuntimeException("导出Excel失败", e);
        }
    }

    // 辅助方法：通过反射获取对象属性值
    private Object getFieldValue(Object obj, String fieldName) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            return field.get(obj);
        } catch (Exception e) {
            try {
                String getterName = "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
                Method method = obj.getClass().getMethod(getterName);
                return method.invoke(obj);
            } catch (Exception ex) {
                return null;
            }
        }
    }
}
