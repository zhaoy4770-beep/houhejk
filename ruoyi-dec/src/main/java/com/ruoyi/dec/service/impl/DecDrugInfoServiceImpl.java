package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.ListUtil;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.DecInWarehouse;
import com.ruoyi.dec.domain.DecInventory;
import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.dec.domain.vo.DecInWarehouseVo;
import com.ruoyi.dec.domain.vo.DecInventoryVo;
import com.ruoyi.dec.mapper.DecInWarehouseMapper;
import com.ruoyi.dec.mapper.DecInventoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecDrugInfoBo;
import com.ruoyi.dec.domain.vo.DecDrugInfoVo;
import com.ruoyi.dec.domain.DecDrugInfo;
import com.ruoyi.dec.mapper.DecDrugInfoMapper;
import com.ruoyi.dec.service.IDecDrugInfoService;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import static com.ruoyi.dec.util.pinyin4j.getFirstLetter;

/**
 * 药品信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@RequiredArgsConstructor
@Service
public class DecDrugInfoServiceImpl implements IDecDrugInfoService {

    private final DecDrugInfoMapper baseMapper;

    @Resource
    private final DecInventoryMapper decInventoryMapper;

    @Resource
    private final DecInWarehouseMapper decInWarehouseMapper;

    /**
     * 查询药品信息
     */
    @Override
    public DecDrugInfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询药品信息列表
     */
    @Override
    public TableDataInfo<DecDrugInfoVo> queryPageList(DecDrugInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecDrugInfo> lqw = buildQueryWrapper(bo);
        Page<DecDrugInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public TableDataInfo<DecDrugInfoVo> getDrugList(DecDrugInfoBo bo, PageQuery pageQuery) {
        // 1. 查询药品基本信息分页
        LambdaQueryWrapper<DecDrugInfo> lqw = buildQueryWrapper(bo);
        Page<DecDrugInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);

        // 2. 批量查询采购价格货位号
        Set<String> drugCodes = result.getRecords().stream()
            .map(DecDrugInfoVo::getDrugCode)
            .filter(StringUtils::isNotBlank)
            .collect(Collectors.toSet());

        if (!drugCodes.isEmpty()) {
            List<DecInventoryVo> warehouses = decInventoryMapper.selectVoList(
                new LambdaQueryWrapper<DecInventory>()
                    .in(DecInventory::getDrugCode, drugCodes)
                    .eq(DecInventory::getWarehouseType, "1")
            );

            if (warehouses != null) {
                // 存储价格和货位号
                Map<String, Map.Entry<BigDecimal, String>> priceAndPlaceMap = warehouses.stream()
                    .collect(Collectors.toMap(
                        DecInventoryVo::getDrugCode,
                        item -> new AbstractMap.SimpleEntry<>(item.getDrugSechengPrice(), item.getDrugPlace()),
                        (existing, replacement) -> existing
                    ));

                result.getRecords().forEach(x -> {
                    Map.Entry<BigDecimal, String> entry = priceAndPlaceMap.get(x.getDrugCode());
                    if (entry != null) {
                        x.setDrugPurchasePrice(entry.getKey());
                        x.setDrugPlace(entry.getValue());
                    } else {
                        x.setDrugPurchasePrice(BigDecimal.ZERO);
                        x.setDrugPlace("");
                    }
                });
            }
        }

        return TableDataInfo.build(result);
    }
    /**
     * 查询药品信息列表
     */
    @Override
    public List<DecDrugInfoVo> queryList(DecDrugInfoBo bo) {
        LambdaQueryWrapper<DecDrugInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecDrugInfo> buildQueryWrapper(DecDrugInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecDrugInfo> lqw = Wrappers.lambdaQuery();

        lqw.eq(StringUtils.isNotBlank(bo.getDrugCode()), DecDrugInfo::getDrugCode, bo.getDrugCode());
        if(StringUtils.isNotBlank(bo.getDrugName())){
            lqw.like(StringUtils.isNotBlank(bo.getDrugName()), DecDrugInfo::getDrugName, bo.getDrugName());
            lqw.or().like(StringUtils.isNotBlank(bo.getDrugName()), DecDrugInfo::getPinyin, bo.getDrugName());
        }
        lqw.eq(StringUtils.isNotBlank(bo.getDrugSupplier()), DecDrugInfo::getDrugSupplier, bo.getDrugSupplier());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugProducer()), DecDrugInfo::getDrugProducer, bo.getDrugProducer());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugPlace()), DecDrugInfo::getDrugPlace, bo.getDrugPlace());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), DecDrugInfo::getStatus, bo.getStatus());
        if (StringUtils.isNotEmpty(bo.getDrugTypes())) {
            lqw.in(DecDrugInfo::getDrugType, Arrays.asList(bo.getDrugTypes().split(",")));
        } else if (StringUtils.isNotBlank(bo.getDrugType())) {
            lqw.eq(DecDrugInfo::getDrugType, bo.getDrugType());
        }
        return lqw;
    }

    /**
     * 新增药品信息
     */
    @Override
    public Boolean insertByBo(DecDrugInfoBo bo) {
        bo.setPinyin(getFirstLetter(bo.getDrugName()));
        // 判断药品编码是否已存在
        if (isDrugCodeExists(bo.getDrugCode())) {
            throw new ServiceException("已存在该药品编码信息");
        }

        // 判断药品信息是否已存在
        if (isDrugInfoExists(bo)) {
            throw new ServiceException("已存在该药品信息");
        }
        DecDrugInfo add = BeanUtil.toBean(bo, DecDrugInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 判断药品编码是否已存在
     */
    private boolean isDrugCodeExists(String drugCode) {
        LambdaQueryWrapper<DecDrugInfo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(DecDrugInfo::getDrugCode, drugCode);
        List<DecDrugInfoVo> decDrugInfoVos = baseMapper.selectVoList(queryWrapper);
        return !decDrugInfoVos.isEmpty();
    }

    /**
     * 判断药品信息是否已存在
     */
    private boolean isDrugInfoExists(DecDrugInfoBo bo) {
        LambdaQueryWrapper<DecDrugInfo> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(DecDrugInfo::getDrugName, bo.getDrugName())
            .eq(DecDrugInfo::getDrugType, bo.getDrugType())
            .eq(DecDrugInfo::getDrugSpecifications, bo.getDrugSpecifications())
            .eq(DecDrugInfo::getDrugUnit, bo.getDrugUnit())
            .eq(DecDrugInfo::getDrugProducer, bo.getDrugProducer());
        if (StringUtils.isNotEmpty(bo.getDrugOrigin())) {
            queryWrapper.eq(DecDrugInfo::getDrugOrigin, bo.getDrugOrigin());
        } else {
            // queryWrapper.isNull(DecDrugInfo::getDrugOrigin);
            queryWrapper.eq(DecDrugInfo::getDrugOrigin, "");
        }
        List<DecDrugInfoVo> decDrugInfoVos = baseMapper.selectVoList(queryWrapper);
        return !decDrugInfoVos.isEmpty();
    }

    /**
     * 修改药品信息
     */
    @Override
    @Transactional
    public Boolean updateByBo(DecDrugInfoBo bo) {
//        // 判断是否有库存信息
//        DecInventoryVo decInventoryVo = decInventoryMapper.selectVoOne(Wrappers.lambdaQuery(DecInventory.class).eq(DecInventory::getDrugInfoId, bo.getId()));
//        if (decInventoryVo != null){
//            throw new ServiceException("该药品已入库,不可修改");
//        }
        // 判断是否存在
        LambdaQueryWrapper<DecDrugInfo> lqw = Wrappers.lambdaQuery();
        lqw.eq(DecDrugInfo::getDrugCode, bo.getDrugCode());
        lqw.ne(DecDrugInfo:: getId, bo.getId());
        List<DecDrugInfoVo> decDrugInfoVos = baseMapper.selectVoList(lqw);
        if(decDrugInfoVos.size() > 0){
            throw new ServiceException("已存在该药品编码信息");
        }
        DecDrugInfo update = BeanUtil.toBean(bo, DecDrugInfo.class);
        validEntityBeforeSave(update);
        //根据修改的药品字典信息修改库存药品信息
        this.InventoryUpdate(bo);
        return baseMapper.updateById(update) > 0;
    }

    /**
     *
     * 根据修改的药品字典信息修改库存药品信息
     * @param bo
     */
    private void InventoryUpdate(DecDrugInfoBo bo) {
        LambdaQueryWrapper<DecInventory> decInventoryWrapper = Wrappers.lambdaQuery();
        decInventoryWrapper.eq(DecInventory::getDrugInfoId, bo.getId());
        List<DecInventory> decInventories = decInventoryMapper.selectList(decInventoryWrapper);
        if (ListUtil.empty().isEmpty()){
            return;
        }
        for (DecInventory decInventory : decInventories){
            decInventory.setDrugCode(bo.getDrugCode());
            decInventory.setDrugName(bo.getDrugName());
            decInventory.setDrugSpecifications(bo.getDrugSpecifications());
            decInventory.setDrugUnit(bo.getDrugUnit());
            decInventory.setDrugOrigin(bo.getDrugOrigin());
            decInventory.setDrugProducer(bo.getDrugProducer());
            decInventory.setDrugSupplier(bo.getDrugSupplier());
            decInventory.setDrugPlace(bo.getDrugPlace());
            decInventory.setPinyin(bo.getPinyin());
        }
        decInventoryMapper.updateBatchById(decInventories);
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecDrugInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除药品信息
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
            // 仓库已包含 不可删除
            Long id = ids.stream().findFirst().orElse(null);
            DecInventoryVo decInventoryVo = decInventoryMapper.selectVoOne(Wrappers.lambdaQuery(DecInventory.class).eq(DecInventory::getDrugInfoId, id));
            if (decInventoryVo != null){
                throw new ServiceException("该药品已入库,不可删除");
            }
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
