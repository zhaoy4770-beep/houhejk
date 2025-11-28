package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.DecPrescription;
import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.dec.domain.bo.DecPrescriptionBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionVo;
import com.ruoyi.dec.mapper.DecPrescriptionMapper;
import com.ruoyi.dec.service.IDecPrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 处方列Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-08
 */
@RequiredArgsConstructor
@Service
public class DecPrescriptionServiceImpl implements IDecPrescriptionService {

    @Resource
    private final DecPrescriptionMapper baseMapper;

    /**
     * 查询处方列
     */
    @Override
    public DecPrescriptionVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询处方列列表
     */
    @Override
    public TableDataInfo<DecPrescriptionVo> queryPageList(DecPrescriptionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecPrescription> lqw = buildQueryWrapper(bo);
        Page<DecPrescriptionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询处方列列表
     */
    @Override
    public List<DecPrescriptionVo> queryList(DecPrescriptionBo bo) {
        LambdaQueryWrapper<DecPrescription> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecPrescription> buildQueryWrapper(DecPrescriptionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecPrescription> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getPrescriptionNo()), DecPrescription::getPrescriptionNo, bo.getPrescriptionNo());
        lqw.like(StringUtils.isNotBlank(bo.getReceiveHospital()), DecPrescription::getReceiveHospital, bo.getReceiveHospital());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiveSource()), DecPrescription::getReceiveSource, bo.getReceiveSource());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiveStatus()), DecPrescription::getReceiveStatus, bo.getReceiveStatus());
        lqw.orderByDesc(DecPrescription::getUpdateTime);
        setSelect(lqw);
        return lqw;
    }

    private void setSelect(LambdaQueryWrapper<DecPrescription> lqw){
        // 指定要查询的字段
        lqw.select(
            DecPrescription::getId,
            DecPrescription::getPrescriptionNo,
            DecPrescription::getReceiveHospital,
            DecPrescription::getReceiveSource,
            DecPrescription::getReceiveStatus,
            DecPrescription::getCreateTime,
            DecPrescription::getUpdateTime,
            DecPrescription::getUpdateBy
        );
    }
    /**
     * 新增处方列
     */
    @Override
    public Boolean insertByBo(DecPrescriptionBo bo) {
        DecPrescription add = BeanUtil.toBean(bo, DecPrescription.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改处方列
     */
    @Override
    public Boolean updateByBo(DecPrescriptionBo bo) {
        DecPrescription update = BeanUtil.toBean(bo, DecPrescription.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecPrescription entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除处方列
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
