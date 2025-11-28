package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.ExternalDrugDictBo;
import com.ruoyi.dec.domain.vo.ExternalDrugDictVo;
import com.ruoyi.dec.domain.ExternalDrugDict;
import com.ruoyi.dec.mapper.ExternalDrugDictMapper;
import com.ruoyi.dec.service.IExternalDrugDictService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 外部系统药品字典Service业务层处理
 *
 * @author ruoyi
 * @date 2025-03-06
 */
@RequiredArgsConstructor
@Service
public class ExternalDrugDictServiceImpl implements IExternalDrugDictService {

    private final ExternalDrugDictMapper baseMapper;

    private final ExternalDrugDictMapper externalDrugDictMapper;
    /**
     * 查询外部系统药品字典
     */
    @Override
    public ExternalDrugDictVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询外部系统药品字典列表
     */
    @Override
    public TableDataInfo<ExternalDrugDictVo> queryPageList(ExternalDrugDictBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<ExternalDrugDict> lqw = buildQueryWrapper(bo);;
        Page<ExternalDrugDictVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询外部系统药品字典列表
     */
    @Override
    public List<ExternalDrugDictVo> queryList(ExternalDrugDictBo bo) {
        LambdaQueryWrapper<ExternalDrugDict> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<ExternalDrugDict> buildQueryWrapper(ExternalDrugDictBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<ExternalDrugDict> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getHospitalId() != null, ExternalDrugDict::getHospitalId, bo.getHospitalId());
        lqw.eq(StringUtils.isNotBlank(bo.getClassifyCode()), ExternalDrugDict::getClassifyCode, bo.getClassifyCode());
        lqw.eq(bo.getDrugType() != null, ExternalDrugDict::getDrugType, bo.getDrugType());
        lqw.like(StringUtils.isNotBlank(bo.getDrugName()), ExternalDrugDict::getDrugName, bo.getDrugName());
        lqw.eq(StringUtils.isNotBlank(bo.getPy()), ExternalDrugDict::getPy, bo.getPy());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugCode()), ExternalDrugDict::getDrugCode, bo.getDrugCode());
        lqw.eq(StringUtils.isNotBlank(bo.getNationalCode()), ExternalDrugDict::getNationalCode, bo.getNationalCode());
        lqw.eq(StringUtils.isNotBlank(bo.getSpec()), ExternalDrugDict::getSpec, bo.getSpec());
        lqw.eq(bo.getMinPackQuantity() != null, ExternalDrugDict::getMinPackQuantity, bo.getMinPackQuantity());
        lqw.eq(StringUtils.isNotBlank(bo.getMinPackUnit()), ExternalDrugDict::getMinPackUnit, bo.getMinPackUnit());
        lqw.eq(StringUtils.isNotBlank(bo.getManufacturer()), ExternalDrugDict::getManufacturer, bo.getManufacturer());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugUsage()), ExternalDrugDict::getDrugUsage, bo.getDrugUsage());
        lqw.eq(StringUtils.isNotBlank(bo.getDosage()), ExternalDrugDict::getDosage, bo.getDosage());
        lqw.eq(StringUtils.isNotBlank(bo.getMinDosage()), ExternalDrugDict::getMinDosage, bo.getMinDosage());
        lqw.eq(StringUtils.isNotBlank(bo.getMaxDosage()), ExternalDrugDict::getMaxDosage, bo.getMaxDosage());
        lqw.eq(StringUtils.isNotBlank(bo.getUnit()), ExternalDrugDict::getUnit, bo.getUnit());
        lqw.eq(bo.getPrice() != null, ExternalDrugDict::getPrice, bo.getPrice());
        lqw.eq(bo.getCost() != null, ExternalDrugDict::getCost, bo.getCost());
        lqw.eq(bo.getStock() != null, ExternalDrugDict::getStock, bo.getStock());
        lqw.eq(bo.getStockWarnValue() != null, ExternalDrugDict::getStockWarnValue, bo.getStockWarnValue());
        lqw.eq(bo.getStatus() != null, ExternalDrugDict::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getInsuranceInfo()), ExternalDrugDict::getInsuranceInfo, bo.getInsuranceInfo());
        return lqw;
    }

    /**
     * 新增外部系统药品字典
     */
    @Override
    public Boolean insertByBo(ExternalDrugDictBo bo) {
        ExternalDrugDict add = BeanUtil.toBean(bo, ExternalDrugDict.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改外部系统药品字典
     */
    @Override
    public Boolean updateByBo(ExternalDrugDictBo bo) {
        ExternalDrugDict update = BeanUtil.toBean(bo, ExternalDrugDict.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(ExternalDrugDict entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除外部系统药品字典
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 新增外部药品字典
     *
     * @param externalDrugDict 药品字典信息
     * @return 受影响的行数
     */

    public int insertExternalDrugDict(ExternalDrugDict externalDrugDict) {

        ExternalDrugDict externalDrugDict1= externalDrugDictMapper.selectExternalDrugDictByIdslave(externalDrugDict);
        // 这里可以添加业务逻辑校验
        int i;
        if (externalDrugDict1 == null ) {
           i= externalDrugDictMapper.insertExternalDrugDict(externalDrugDict);
        }else {
           i = externalDrugDictMapper.updateExternalDrugDict(externalDrugDict);
        }
        return i;
    }

    /**
     * 根据ID删除药品字典
     *
     * @param id 药品字典ID
     * @return 受影响的行数
     */

    public int deleteExternalDrugDictById(Long id) {
        // 这里可以添加业务逻辑校验

        return externalDrugDictMapper.deleteExternalDrugDictById(id);
    }

    /**
     * 更新药品字典信息
     *
     * @param externalDrugDict 药品字典信息
     * @return 受影响的行数
     */

    public int updateExternalDrugDict(ExternalDrugDict externalDrugDict) {
        // 这里可以添加业务逻辑校验

        return externalDrugDictMapper.updateExternalDrugDict(externalDrugDict);
    }

    /**
     * 根据ID查询药品字典
     *
     * @param id 药品字典ID
     * @return 药品字典信息
     */

    public ExternalDrugDict selectExternalDrugDictByIdslave(Long id) {
        // 这里可以添加业务逻辑校验
        if (id == null) {
            throw new IllegalArgumentException("药品字典ID不能为空");
        }

        return null;
    }

    /**
     * 动态查询药品字典列表
     *
     * @param externalDrugDict 查询条件
     * @return 药品字典列表
     */

    public List<ExternalDrugDict> selectExternalDrugDictList(ExternalDrugDict externalDrugDict) {
        // 这里可以添加业务逻辑校验
        return externalDrugDictMapper.selectExternalDrugDictList(externalDrugDict);
    }

}
