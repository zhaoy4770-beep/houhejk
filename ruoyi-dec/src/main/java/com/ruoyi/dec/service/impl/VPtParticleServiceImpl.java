package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.DecPrescriptionDetail;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.VPtParticleBo;
import com.ruoyi.dec.domain.vo.VPtParticleVo;
import com.ruoyi.dec.domain.VPtParticle;
import com.ruoyi.dec.mapper.VPtParticleMapper;
import com.ruoyi.dec.service.IVPtParticleService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 颗粒处方Service业务层处理
 *
 * @author ruoyi
 * @date 2025-07-01
 */
@RequiredArgsConstructor
@Service
public class VPtParticleServiceImpl implements IVPtParticleService {

    private final VPtParticleMapper baseMapper;

    /**
     * 查询颗粒处方
     */
    @Override
    public VPtParticleVo queryById(Long PrescriptionId){
        return baseMapper.selectVoOne(new LambdaQueryWrapper<VPtParticle>().eq(VPtParticle::getPrescriptionId, PrescriptionId));
    }

    /**
     * 查询颗粒处方列表
     */
    @Override
    public TableDataInfo<VPtParticleVo> queryPageList(VPtParticleBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<VPtParticle> lqw = buildQueryWrapper(bo);
        Page<VPtParticleVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询颗粒处方列表
     */
    @Override
    public List<VPtParticleVo> queryList(VPtParticleBo bo) {
        LambdaQueryWrapper<VPtParticle> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<VPtParticle> buildQueryWrapper(VPtParticleBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<VPtParticle> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getCode()), VPtParticle::getCode, bo.getCode());
        lqw.eq(StringUtils.isNotBlank(bo.getPatient()), VPtParticle::getPatient, bo.getPatient());
//        lqw.eq(bo.getPrescribeTime() != null, VPtParticle::getPrescribeTime, bo.getPrescribeTime());
        lqw.like(StringUtils.isNotBlank(bo.getPhysicianName()), VPtParticle::getPhysicianName, bo.getPhysicianName());
        lqw.eq(StringUtils.isNotBlank(bo.getPhone()), VPtParticle::getPhone, bo.getPhone());
        if(StringUtils.isNotEmpty(bo.getBeginTime()) && StringUtils.isNotEmpty(bo.getEndTime())){
            lqw.between(bo.getBeginTime() != null && bo.getEndTime() != null,
                VPtParticle::getPrescribeTime, bo.getBeginTime(), bo.getEndTime() );
        }
        return lqw;
    }

    /**
     * 新增颗粒处方
     */
    @Override
    public Boolean insertByBo(VPtParticleBo bo) {
        VPtParticle add = BeanUtil.toBean(bo, VPtParticle.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPrescriptionId(add.getPrescriptionId());
        }
        return flag;
    }

    /**
     * 修改颗粒处方
     */
    @Override
    public Boolean updateByBo(VPtParticleBo bo) {
        VPtParticle update = BeanUtil.toBean(bo, VPtParticle.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(VPtParticle entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除颗粒处方
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
