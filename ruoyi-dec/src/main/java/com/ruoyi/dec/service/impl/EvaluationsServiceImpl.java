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
import com.ruoyi.dec.domain.bo.EvaluationsBo;
import com.ruoyi.dec.domain.vo.EvaluationsVo;
import com.ruoyi.dec.domain.Evaluations;
import com.ruoyi.dec.mapper.EvaluationsMapper;
import com.ruoyi.dec.service.IEvaluationsService;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 用户评价，包含物流、药房和疗效的评价信息Service业务层处理
 *
 * @author ruoyi
 * @date 2025-06-23
 */
@RequiredArgsConstructor
@Service
public class EvaluationsServiceImpl implements IEvaluationsService {

    private final EvaluationsMapper baseMapper;

    /**
     * 查询用户评价，包含物流、药房和疗效的评价信息
     */
    @Override
    public EvaluationsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询用户评价，包含物流、药房和疗效的评价信息列表
     */
    @Override
    public TableDataInfo<EvaluationsVo> queryPageList(EvaluationsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Evaluations> lqw = buildQueryWrapper(bo);
        Page<EvaluationsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询用户评价，包含物流、药房和疗效的评价信息列表
     */
    @Override
    public List<EvaluationsVo> queryList(EvaluationsBo bo) {
        LambdaQueryWrapper<Evaluations> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<Evaluations> buildQueryWrapper(EvaluationsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Evaluations> lqw = Wrappers.lambdaQuery();
        if (StringUtils.isNotBlank(bo.getLogisticsRating())) {
            List<String> logisticsRatings = Arrays.asList(bo.getLogisticsRating().split(","));
            lqw.in(Evaluations::getLogisticsRating, logisticsRatings);
        }

        if (StringUtils.isNotBlank(bo.getPharmacyRating())) {
            List<String> pharmacyRatings = Arrays.asList(bo.getPharmacyRating().split(","));
            lqw.or().in(Evaluations::getPharmacyRating, pharmacyRatings);
        }

        if (StringUtils.isNotBlank(bo.getEfficacyRating())) {
            List<String> efficacyRatings = Arrays.asList(bo.getEfficacyRating().split(","));
            lqw.or().in(Evaluations::getEfficacyRating, efficacyRatings);
        }
        lqw.eq(StringUtils.isNotBlank(bo.getLogisticsComment()), Evaluations::getLogisticsComment, bo.getLogisticsComment());
        lqw.eq(StringUtils.isNotBlank(bo.getPharmacyComment()), Evaluations::getPharmacyComment, bo.getPharmacyComment());
        lqw.eq(StringUtils.isNotBlank(bo.getEfficacyComment()), Evaluations::getEfficacyComment, bo.getEfficacyComment());
        lqw.eq(StringUtils.isNotBlank(bo.getPhonenumber()), Evaluations::getPhonenumber, bo.getPhonenumber());
        lqw.like(StringUtils.isNotBlank(bo.getName()), Evaluations::getName, bo.getName());
        lqw.like(StringUtils.isNotBlank(bo.getPrescriptionNo()), Evaluations::getPrescriptionNo, bo.getPrescriptionNo());
        return lqw;
    }

    /**
     * 新增用户评价，包含物流、药房和疗效的评价信息
     */
    @Override
    public Boolean insertByBo(EvaluationsBo bo) {
        Evaluations add = BeanUtil.toBean(bo, Evaluations.class);
        validEntityBeforeSave(add);

        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改用户评价，包含物流、药房和疗效的评价信息
     */
    @Override
    public Boolean updateByBo(EvaluationsBo bo) {
        Evaluations update = BeanUtil.toBean(bo, Evaluations.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(Evaluations entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除用户评价，包含物流、药房和疗效的评价信息
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
