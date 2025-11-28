package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.vo.DecPurchaseInventoryVo;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.ViewDecDrugInfoBo;
import com.ruoyi.dec.domain.vo.ViewDecDrugInfoVo;
import com.ruoyi.dec.domain.ViewDecDrugInfo;
import com.ruoyi.dec.mapper.ViewDecDrugInfoMapper;
import com.ruoyi.dec.service.IViewDecDrugInfoService;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 药材视图Service业务层处理
 *
 * @author ruoyi
 * @date 2025-07-11
 */
@RequiredArgsConstructor
@Service
public class ViewDecDrugInfoServiceImpl implements IViewDecDrugInfoService {

    private final ViewDecDrugInfoMapper baseMapper;

    /**
     * 查询药材视图
     */
    @Override
    public ViewDecDrugInfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询药材视图列表
     */
    @Override
    public TableDataInfo<ViewDecDrugInfoVo> queryPageList(ViewDecDrugInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ViewDecDrugInfo> lqw = buildQueryWrapper(bo);
        Page<ViewDecDrugInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询药材视图列表
     */
    @Override
    public List<ViewDecDrugInfoVo> queryList(ViewDecDrugInfoBo bo) {
        LambdaQueryWrapper<ViewDecDrugInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ViewDecDrugInfo> buildQueryWrapper(ViewDecDrugInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ViewDecDrugInfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getDrugType()), ViewDecDrugInfo::getDrugType, bo.getDrugType());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugCode()), ViewDecDrugInfo::getDrugCode, bo.getDrugCode());
        lqw.like(StringUtils.isNotBlank(bo.getDrugName()), ViewDecDrugInfo::getDrugName, bo.getDrugName());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugSpecifications()), ViewDecDrugInfo::getDrugSpecifications, bo.getDrugSpecifications());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugUnit()), ViewDecDrugInfo::getDrugUnit, bo.getDrugUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugSupplier()), ViewDecDrugInfo::getDrugSupplier, bo.getDrugSupplier());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugOrigin()), ViewDecDrugInfo::getDrugOrigin, bo.getDrugOrigin());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), ViewDecDrugInfo::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getPinyin()), ViewDecDrugInfo::getPinyin, bo.getPinyin());
        lqw.eq(bo.getDrugSellingPrice() != null, ViewDecDrugInfo::getDrugSellingPrice, bo.getDrugSellingPrice());
        lqw.eq(bo.getDrugSechengPrice() != null, ViewDecDrugInfo::getDrugSechengPrice, bo.getDrugSechengPrice());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehouseType()), ViewDecDrugInfo::getWarehouseType, bo.getWarehouseType());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugProducer()), ViewDecDrugInfo::getDrugProducer, bo.getDrugProducer());
        lqw.orderByDesc(ViewDecDrugInfo::getUpdateTime);
        return lqw;
    }

    /**
     * 新增药材视图
     */
    @Override
    public Boolean insertByBo(ViewDecDrugInfoBo bo) {
        ViewDecDrugInfo add = BeanUtil.toBean(bo, ViewDecDrugInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改药材视图
     */
    @Override
    public Boolean updateByBo(ViewDecDrugInfoBo bo) {
        ViewDecDrugInfo update = BeanUtil.toBean(bo, ViewDecDrugInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ViewDecDrugInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除药材视图
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public void export(List<ViewDecDrugInfoVo> list, HttpServletResponse response) {
        try {
            // 1. 创建 Workbook
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("药材视图");



























            // 2. 创建第一行（中文表头）
            Row row1 = sheet.createRow(0);
            row1.createCell(0).setCellValue("药品类型");
            row1.createCell(1).setCellValue("药品编码");
            row1.createCell(2).setCellValue("药品名称");
            row1.createCell(3).setCellValue("药品规格");
            row1.createCell(4).setCellValue("药品单位");
            row1.createCell(5).setCellValue("供货商");
            row1.createCell(6).setCellValue("生产厂商");
            row1.createCell(7).setCellValue("产地");
            row1.createCell(8).setCellValue("状态");
            row1.createCell(9).setCellValue("拼音助记码");
            row1.createCell(10).setCellValue("零售单价");
            row1.createCell(11).setCellValue("成本单价");
            row1.createCell(12).setCellValue("药品库存");
            row1.createCell(13).setCellValue("修改时间");

            // 3. 创建第二行（数据库字段名）
            Row row2 = sheet.createRow(1);
            row2.createCell(0).setCellValue("drug_type");
            row2.createCell(1).setCellValue("drug_code");
            row2.createCell(2).setCellValue("drug_name");
            row2.createCell(3).setCellValue("drug_specifications");
            row2.createCell(4).setCellValue("drug_unit");
            row2.createCell(5).setCellValue("drug_supplier");
            row2.createCell(6).setCellValue("drug_producer");
            row2.createCell(7).setCellValue("drug_origin");
            row2.createCell(8).setCellValue("status");
            row2.createCell(9).setCellValue("pinyin");
            row2.createCell(10).setCellValue("drug_selling_price");
            row2.createCell(11).setCellValue("drug_secheng_price");
            row2.createCell(12).setCellValue("drug_amount");
            row2.createCell(13).setCellValue("update_time");

            // 4. 写入数据（从第三行开始）
            int rowNum = 2;
            for (ViewDecDrugInfoVo vo : list) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(vo.getDrugType());
                row.createCell(1).setCellValue(vo.getDrugCode());
                row.createCell(2).setCellValue(vo.getDrugName());
                row.createCell(3).setCellValue(vo.getDrugSpecifications());
                row.createCell(4).setCellValue(vo.getDrugUnit());
                row.createCell(5).setCellValue(vo.getDrugSupplier());
                row.createCell(6).setCellValue(vo.getDrugProducer());
                row.createCell(7).setCellValue(vo.getDrugOrigin());
                row.createCell(8).setCellValue(StringUtils.equals("0",vo.getStatus())?"启用":"禁用");
                row.createCell(9).setCellValue(vo.getPinyin());
                Cell cell = row.createCell(10);
                if (vo.getDrugSellingPrice() != null) {
                    cell.setCellValue(vo.getDrugSellingPrice().doubleValue());
                } else {
                    cell.setCellValue("0");
                }
                Cell cell1 = row.createCell(11);
                if (vo.getDrugSechengPrice() != null) {
                    cell1.setCellValue(vo.getDrugSechengPrice().doubleValue());
                } else {
                    cell1.setCellValue("");
            }
                Cell cell2 = row.createCell(12);
                if (vo.getDrugAmount() != null) {
                    cell2.setCellValue(vo.getDrugAmount().doubleValue());
                } else {
                    cell2.setCellValue("");
                }
                // 创建单元格并设置 Date 值
                Cell cell3 = row.createCell(13);
                Date updateTime = vo.getUpdateTime();

                if (updateTime != null) {
                    cell3.setCellValue(updateTime);

                    // 可选：设置日期格式
                    CellStyle dateStyle = workbook.createCellStyle();
                    CreationHelper createHelper = workbook.getCreationHelper();
                    dateStyle.setDataFormat(createHelper.createDataFormat().getFormat("yyyy-MM-dd HH:mm:ss"));
                    cell3.setCellStyle(dateStyle);
                } else {
                    cell3.setCellValue("");
                }
            }

            // 5. 输出到浏览器
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("药材视图", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
