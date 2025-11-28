package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.DecInventory;
import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.system.domain.SysOperLog;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecOutWarehouseBo;
import com.ruoyi.dec.domain.vo.DecOutWarehouseVo;
import com.ruoyi.dec.domain.DecOutWarehouse;
import com.ruoyi.dec.mapper.DecOutWarehouseMapper;
import com.ruoyi.dec.service.IDecOutWarehouseService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 出库信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-29
 */
@RequiredArgsConstructor
@Service
public class DecOutWarehouseServiceImpl implements IDecOutWarehouseService {

    private final DecOutWarehouseMapper baseMapper;

    /**
     * 查询出库信息
     */
    @Override
    public DecOutWarehouseVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询出库信息列表
     */
//    @Override
//    public TableDataInfo<DecOutWarehouseVo> queryPageList(DecOutWarehouseBo bo, PageQuery pageQuery) {
//        LambdaQueryWrapper<DecOutWarehouse> lqw = buildQueryWrapper(bo);
//
//        Page<DecOutWarehouseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
//        return TableDataInfo.build(result);
//    }

    /**
     * 查询出库信息列表
     */
    @Override
    public TableDataInfo<DecOutWarehouseVo> queryPageList(DecOutWarehouseBo bo, PageQuery pageQuery) {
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
            List<DecOutWarehouseVo> pageData = baseMapper.selectGroupedData(bo);

            // 获取总数（重置分页参数为null）
            bo.setParams(null);
            List<DecOutWarehouseVo> totalData = baseMapper.selectGroupedData(bo);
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

    /**
     * 查询出库信息列表
     */
    @Override
    public List<DecOutWarehouseVo> queryList(DecOutWarehouseBo bo) {
//        LambdaQueryWrapper<DecOutWarehouse> lqw = buildQueryWrapper(bo);
//
//        return baseMapper.selectVoList(lqw);
        // 获取总数（重置分页参数为null）
        bo.setParams(null);
        List<DecOutWarehouseVo> totalData = baseMapper.selectGroupedData(bo);
        return totalData;
    }

    private LambdaQueryWrapper<DecOutWarehouse> buildQueryWrapper(DecOutWarehouseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecOutWarehouse> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getDrugCode()), DecOutWarehouse::getDrugCode, bo.getDrugCode());
        lqw.like(StringUtils.isNotBlank(bo.getDrugName()), DecOutWarehouse::getDrugName, bo.getDrugName());
//        lqw.or().like(StringUtils.isNotBlank(bo.getDrugName()), DecOutWarehouse::getPinyin, bo.getDrugName());
        lqw.like(StringUtils.isNotBlank(bo.getPinyin()), DecOutWarehouse::getPinyin, bo.getPinyin());
        lqw.eq(StringUtils.isNotBlank(bo.getOutboundType()), DecOutWarehouse::getOutboundType, bo.getOutboundType());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehouseType()), DecOutWarehouse::getWarehouseType, bo.getWarehouseType());
        if(StringUtils.equals("药材",bo.getOrderType())){
            lqw.groupBy(DecOutWarehouse::getDrugCode);
        }

        if(StringUtils.isNotEmpty(bo.getBeginTime()) && StringUtils.isNotEmpty(bo.getEndTime())){
            lqw.between(bo.getBeginTime() != null && bo.getEndTime() != null,
                DecOutWarehouse::getCreateTime, bo.getBeginTime(), bo.getEndTime() );
        }
        lqw.orderByDesc(DecOutWarehouse::getCreateTime);
        return lqw;
    }

    /**
     * 新增出库信息
     */
    @Override
    public Boolean insertByBo(DecOutWarehouseBo bo) {
        DecOutWarehouse add = BeanUtil.toBean(bo, DecOutWarehouse.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改出库信息
     */
    @Override
    public Boolean updateByBo(DecOutWarehouseBo bo) {
        DecOutWarehouse update = BeanUtil.toBean(bo, DecOutWarehouse.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecOutWarehouse entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除出库信息
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
