package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.DecPrescriptionRecord;
import com.ruoyi.dec.domain.bo.DecPrescriptionRecordBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionRecordVo;
import com.ruoyi.dec.mapper.DecPrescriptionRecordMapper;
import com.ruoyi.dec.service.IDecPrescriptionRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 处方记录Service业务层处理
 *
 * @author ruoyi
 * @date 2025-06-11
 */
@RequiredArgsConstructor
@Service
public class DecPrescriptionRecordServiceImpl implements IDecPrescriptionRecordService {

    private final DecPrescriptionRecordMapper baseMapper;

    /**
     * 查询处方记录
     */
    @Override
    public DecPrescriptionRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询处方记录列表
     */
    @Override
    public TableDataInfo<DecPrescriptionRecordVo> queryPageList(DecPrescriptionRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecPrescriptionRecord> lqw = buildQueryWrapper(bo);
        Page<DecPrescriptionRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询处方记录列表
     */
    @Override
    public List<DecPrescriptionRecordVo> queryList(DecPrescriptionRecordBo bo) {
        LambdaQueryWrapper<DecPrescriptionRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecPrescriptionRecord> buildQueryWrapper(DecPrescriptionRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecPrescriptionRecord> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getPrescriptionNo()), DecPrescriptionRecord::getPrescriptionNo, bo.getPrescriptionNo());
        lqw.eq(StringUtils.isNotBlank(bo.getHospitalCode()), DecPrescriptionRecord::getHospitalCode, bo.getHospitalCode());
        lqw.like(StringUtils.isNotBlank(bo.getHospitalName()), DecPrescriptionRecord::getHospitalName, bo.getHospitalName());
        lqw.eq(StringUtils.isNotBlank(bo.getHistoryIsdaijian()), DecPrescriptionRecord::getHistoryIsdaijian, bo.getHistoryIsdaijian());
        lqw.eq(StringUtils.isNotBlank(bo.getNewIsdaijian()), DecPrescriptionRecord::getNewIsdaijian, bo.getNewIsdaijian());
        lqw.eq(bo.getHistoryDecoctMoney() != null, DecPrescriptionRecord::getHistoryDecoctMoney, bo.getHistoryDecoctMoney());
        lqw.eq(bo.getNewDecoctMoney() != null, DecPrescriptionRecord::getNewDecoctMoney, bo.getNewDecoctMoney());
        lqw.eq(bo.getHistoryTotalAmount() != null, DecPrescriptionRecord::getHistoryTotalAmount, bo.getHistoryTotalAmount());
        lqw.eq(bo.getNewTotalAmount() != null, DecPrescriptionRecord::getNewTotalAmount, bo.getNewTotalAmount());
        lqw.orderByDesc( DecPrescriptionRecord::getCreateTime);
        return lqw;
    }

    /**
     * 新增处方记录
     */
    @Override
    public Boolean insertByBo(DecPrescriptionRecordBo bo) {
        DecPrescriptionRecord add = BeanUtil.toBean(bo, DecPrescriptionRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改处方记录
     */
    @Override
    public Boolean updateByBo(DecPrescriptionRecordBo bo) {
        DecPrescriptionRecord update = BeanUtil.toBean(bo, DecPrescriptionRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecPrescriptionRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除处方记录
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
