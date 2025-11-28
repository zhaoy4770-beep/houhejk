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
import com.ruoyi.dec.domain.bo.VDetailParticleBo;
import com.ruoyi.dec.domain.vo.VDetailParticleVo;
import com.ruoyi.dec.domain.VDetailParticle;
import com.ruoyi.dec.mapper.VDetailParticleMapper;
import com.ruoyi.dec.service.IVDetailParticleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 颗粒药材Service业务层处理
 *
 * @author ruoyi
 * @date 2025-07-01
 */
@RequiredArgsConstructor
@Service
public class VDetailParticleServiceImpl implements IVDetailParticleService {

    private final VDetailParticleMapper baseMapper;

    /**
     * 查询颗粒药材
     */
    @Override
    public VDetailParticleVo queryById(Long PrescriptionId){
        return baseMapper.selectVoById(PrescriptionId);
    }

    /**
     * 查询颗粒药材列表
     */
    @Override
    public TableDataInfo<VDetailParticleVo> queryPageList(VDetailParticleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<VDetailParticle> lqw = buildQueryWrapper(bo);
        Page<VDetailParticleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询颗粒药材列表
     */
    @Override
    public List<VDetailParticleVo> queryList(VDetailParticleBo bo) {
        LambdaQueryWrapper<VDetailParticle> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<VDetailParticle> buildQueryWrapper(VDetailParticleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<VDetailParticle> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getHisCode()), VDetailParticle::getHisCode, bo.getHisCode());
        lqw.like(StringUtils.isNotBlank(bo.getName()), VDetailParticle::getName, bo.getName());
        return lqw;
    }

    /**
     * 新增颗粒药材
     */
    @Override
    public Boolean insertByBo(VDetailParticleBo bo) {
        VDetailParticle add = BeanUtil.toBean(bo, VDetailParticle.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPrescriptionId(add.getPrescriptionId());
        }
        return flag;
    }

    /**
     * 修改颗粒药材
     */
    @Override
    public Boolean updateByBo(VDetailParticleBo bo) {
        VDetailParticle update = BeanUtil.toBean(bo, VDetailParticle.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(VDetailParticle entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除颗粒药材
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
