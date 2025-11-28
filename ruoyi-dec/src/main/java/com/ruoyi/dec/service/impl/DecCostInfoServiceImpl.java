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
import com.ruoyi.dec.domain.bo.DecCostInfoBo;
import com.ruoyi.dec.domain.vo.DecCostInfoVo;
import com.ruoyi.dec.domain.DecCostInfo;
import com.ruoyi.dec.mapper.DecCostInfoMapper;
import com.ruoyi.dec.service.IDecCostInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 费用明细Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-21
 */
@RequiredArgsConstructor
@Service
public class DecCostInfoServiceImpl implements IDecCostInfoService {

    private final DecCostInfoMapper baseMapper;

    /**
     * 查询费用明细
     */
    @Override
    public DecCostInfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询费用明细列表
     */
    @Override
    public TableDataInfo<DecCostInfoVo> queryPageList(DecCostInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecCostInfo> lqw = buildQueryWrapper(bo);
        Page<DecCostInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询费用明细列表
     */
    @Override
    public List<DecCostInfoVo> queryList(DecCostInfoBo bo) {
        LambdaQueryWrapper<DecCostInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecCostInfo> buildQueryWrapper(DecCostInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecCostInfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getPrescriptionNo()), DecCostInfo::getPrescriptionNo, bo.getPrescriptionNo());
        lqw.eq(StringUtils.isNotBlank(bo.getHospitalCode()), DecCostInfo::getHospitalCode, bo.getHospitalCode());
        lqw.like(StringUtils.isNotBlank(bo.getHospitalName()), DecCostInfo::getHospitalName, bo.getHospitalName());
        lqw.eq(StringUtils.isNotBlank(bo.getPatientCardId()), DecCostInfo::getPatientCardId, bo.getPatientCardId());
        lqw.like(StringUtils.isNotBlank(bo.getPatientName()), DecCostInfo::getPatientName, bo.getPatientName());
        lqw.eq(StringUtils.isNotBlank(bo.getRegion()), DecCostInfo::getRegion, bo.getRegion());
        return lqw;
    }

    /**
     * 新增费用明细
     */
    @Override
    public Boolean insertByBo(DecCostInfoBo bo) {
        DecCostInfo add = BeanUtil.toBean(bo, DecCostInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改费用明细
     */
    @Override
    public Boolean updateByBo(DecCostInfoBo bo) {
        DecCostInfo update = BeanUtil.toBean(bo, DecCostInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecCostInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除费用明细
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
