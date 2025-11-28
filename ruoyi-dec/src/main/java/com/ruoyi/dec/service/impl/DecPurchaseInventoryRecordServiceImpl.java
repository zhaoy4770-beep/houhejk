package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecPurchaseInventoryRecordBo;
import com.ruoyi.dec.domain.vo.DecPurchaseInventoryRecordVo;
import com.ruoyi.dec.domain.DecPurchaseInventoryRecord;
import com.ruoyi.dec.mapper.DecPurchaseInventoryRecordMapper;
import com.ruoyi.dec.service.IDecPurchaseInventoryRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 集采记录Service业务层处理
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@RequiredArgsConstructor
@Service
public class DecPurchaseInventoryRecordServiceImpl implements IDecPurchaseInventoryRecordService {

    private final DecPurchaseInventoryRecordMapper baseMapper;

    /**
     * 查询集采记录
     */
    @Override
    public DecPurchaseInventoryRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询集采记录列表
     */
    @Override
    public TableDataInfo<DecPurchaseInventoryRecordVo> queryPageList(DecPurchaseInventoryRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecPurchaseInventoryRecord> lqw = buildQueryWrapper(bo);
        Page<DecPurchaseInventoryRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询集采记录列表
     */
    @Override
    public List<DecPurchaseInventoryRecordVo> queryList(DecPurchaseInventoryRecordBo bo) {
        LambdaQueryWrapper<DecPurchaseInventoryRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecPurchaseInventoryRecord> buildQueryWrapper(DecPurchaseInventoryRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecPurchaseInventoryRecord> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getInventoryId() != null, DecPurchaseInventoryRecord::getInventoryId, bo.getInventoryId());
        lqw.eq(bo.getDrugAmount() != null, DecPurchaseInventoryRecord::getDrugAmount, bo.getDrugAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getType()), DecPurchaseInventoryRecord::getType, bo.getType());
        return lqw;
    }

    /**
     * 新增集采记录
     */
    @Override
    public Boolean insertByBo(DecPurchaseInventoryRecordBo bo) {
        DecPurchaseInventoryRecord add = BeanUtil.toBean(bo, DecPurchaseInventoryRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改集采记录
     */
    @Override
    public Boolean updateByBo(DecPurchaseInventoryRecordBo bo) {
        DecPurchaseInventoryRecord update = BeanUtil.toBean(bo, DecPurchaseInventoryRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecPurchaseInventoryRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除集采记录
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
