package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.dec.domain.vo.DecPrescriptionDetailVo;
import com.ruoyi.dec.mapper.DecPrescriptionDetailMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecPrescriptionDrugBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionDrugVo;
import com.ruoyi.dec.domain.DecPrescriptionDrug;
import com.ruoyi.dec.mapper.DecPrescriptionDrugMapper;
import com.ruoyi.dec.service.IDecPrescriptionDrugService;

import java.util.*;

/**
 * 处方药品信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-15
 */
@RequiredArgsConstructor
@Service
public class DecPrescriptionDrugServiceImpl implements IDecPrescriptionDrugService {

    private final DecPrescriptionDrugMapper baseMapper;

    private final DecPrescriptionDetailMapper detailMapper;

    /**
     * 查询处方药品信息
     */
    @Override
    public DecPrescriptionDrugVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询处方药品信息列表
     */
    @Override
    public TableDataInfo<DecPrescriptionDrugVo> queryPageList(DecPrescriptionDrugBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecPrescriptionDrug> lqw = buildQueryWrapper(bo);
        Page<DecPrescriptionDrugVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询处方药品信息列表
     */
    @Override
    public List<DecPrescriptionDrugVo> queryList(DecPrescriptionDrugBo bo) {
        LambdaQueryWrapper<DecPrescriptionDrug> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecPrescriptionDrug> buildQueryWrapper(DecPrescriptionDrugBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecPrescriptionDrug> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getDrugCode()), DecPrescriptionDrug::getDrugCode, bo.getDrugCode());
        lqw.like(StringUtils.isNotBlank(bo.getDrugName()), DecPrescriptionDrug::getDrugName, bo.getDrugName());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugSpecifications()), DecPrescriptionDrug::getDrugSpecifications, bo.getDrugSpecifications());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugUnit()), DecPrescriptionDrug::getDrugUnit, bo.getDrugUnit());
        lqw.eq(bo.getDrugAmount() != null, DecPrescriptionDrug::getDrugAmount, bo.getDrugAmount());
        lqw.eq(bo.getDrugMoney() != null, DecPrescriptionDrug::getDrugMoney, bo.getDrugMoney());
        lqw.eq(StringUtils.isNotBlank(bo.getRemarks()), DecPrescriptionDrug::getRemarks, bo.getRemarks());
        lqw.eq(bo.getPrescriptionDetailId() != null,DecPrescriptionDrug::getPrescriptionDetailId, bo.getPrescriptionDetailId());
        return lqw;
    }

    /**
     * 新增处方药品信息
     */
    @Override
    public Boolean insertByBo(DecPrescriptionDrugBo bo) {
        DecPrescriptionDrug add = BeanUtil.toBean(bo, DecPrescriptionDrug.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改处方药品信息
     */
    @Override
    public Boolean updateByBo(DecPrescriptionDrugBo bo) {
        DecPrescriptionDrug update = BeanUtil.toBean(bo, DecPrescriptionDrug.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecPrescriptionDrug entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除处方药品信息
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public List<Map> getCommonlyMedicinal() {
        return baseMapper.getCommonlyMedicinal();
    }

    @Override
    public Map<String, Object> getLargeScreen() {
        Map<String, Object> result = new HashMap<>();

        // 本月统计数据
        Map<String, Object> monthData = baseMapper.getMonth();
        result.put("month", monthData != null ? monthData : Collections.emptyMap());

        // 医疗机构环比数据
        List<Map> tongBiData = baseMapper.getTongBi();
        result.put("tongBi", tongBiData != null ? tongBiData : Collections.emptyList());

        Date startOfDay = DateUtil.beginOfDay(new Date());
        Date endOfDay = DateUtil.endOfDay(new Date());

        List<DecPrescriptionDetailVo> detailVoList = baseMapper.selectDecPrescriptionTody();
        result.put("today", detailVoList);

        return result;
    }
}
