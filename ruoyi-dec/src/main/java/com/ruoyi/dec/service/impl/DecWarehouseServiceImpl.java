package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.DecWarehouse;
import com.ruoyi.dec.domain.bo.DecWarehouseBo;
import com.ruoyi.dec.domain.vo.DecWarehouseVo;
import com.ruoyi.dec.mapper.DecWarehouseMapper;
import com.ruoyi.dec.service.IDecWarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 仓库管理Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-08
 */
@RequiredArgsConstructor
@Service
public class DecWarehouseServiceImpl implements IDecWarehouseService {

    @Resource
    private final DecWarehouseMapper baseMapper;

    /**
     * 查询仓库管理
     */
    @Override
    public DecWarehouseVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询仓库管理列表
     */
    @Override
    public TableDataInfo<DecWarehouseVo> queryPageList(DecWarehouseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecWarehouse> lqw = buildQueryWrapper(bo);
        Page<DecWarehouseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询仓库管理列表
     */
    @Override
    public List<DecWarehouseVo> queryList(DecWarehouseBo bo) {
        LambdaQueryWrapper<DecWarehouse> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecWarehouse> buildQueryWrapper(DecWarehouseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecWarehouse> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getWarehouseCode()), DecWarehouse::getWarehouseCode, bo.getWarehouseCode());
        lqw.like(StringUtils.isNotBlank(bo.getWarehouseName()), DecWarehouse::getWarehouseName, bo.getWarehouseName());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehouseType()), DecWarehouse::getWarehouseType, bo.getWarehouseType());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), DecWarehouse::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), DecWarehouse::getRemarks, bo.getRemarks());
        return lqw;
    }

    /**
     * 新增仓库管理
     */
    @Override
    public Boolean insertByBo(DecWarehouseBo bo) {
        DecWarehouse add = BeanUtil.toBean(bo, DecWarehouse.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改仓库管理
     */
    @Override
    public Boolean updateByBo(DecWarehouseBo bo) {
        DecWarehouse update = BeanUtil.toBean(bo, DecWarehouse.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecWarehouse entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除仓库管理
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
