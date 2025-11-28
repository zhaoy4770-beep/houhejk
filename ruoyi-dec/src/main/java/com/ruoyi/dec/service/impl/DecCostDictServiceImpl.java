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
import com.ruoyi.dec.domain.bo.DecCostDictBo;
import com.ruoyi.dec.domain.vo.DecCostDictVo;
import com.ruoyi.dec.domain.DecCostDict;
import com.ruoyi.dec.mapper.DecCostDictMapper;
import com.ruoyi.dec.service.IDecCostDictService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 费用字典Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-21
 */
@RequiredArgsConstructor
@Service
public class DecCostDictServiceImpl implements IDecCostDictService {

    private final DecCostDictMapper baseMapper;

    /**
     * 查询费用字典
     */
    @Override
    public DecCostDictVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询费用字典列表
     */
    @Override
    public TableDataInfo<DecCostDictVo> queryPageList(DecCostDictBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecCostDict> lqw = buildQueryWrapper(bo);
        Page<DecCostDictVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询费用字典列表
     */
    @Override
    public List<DecCostDictVo> queryList(DecCostDictBo bo) {
        LambdaQueryWrapper<DecCostDict> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecCostDict> buildQueryWrapper(DecCostDictBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecCostDict> lqw = Wrappers.lambdaQuery();
        return lqw;
    }

    /**
     * 新增费用字典
     */
    @Override
    public Boolean insertByBo(DecCostDictBo bo) {
        DecCostDict add = BeanUtil.toBean(bo, DecCostDict.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改费用字典
     */
    @Override
    public Boolean updateByBo(DecCostDictBo bo) {
        DecCostDict update = BeanUtil.toBean(bo, DecCostDict.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecCostDict entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除费用字典
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
