package com.ruoyi.dec.service.impl;

import cn.hutool.Hutool;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.*;
import com.ruoyi.dec.domain.vo.DecInventoryVo;
import com.ruoyi.dec.mapper.*;
import com.ruoyi.dec.service.IExternalDrugDictService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecInWarehouseBo;
import com.ruoyi.dec.domain.vo.DecInWarehouseVo;
import com.ruoyi.dec.service.IDecInWarehouseService;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.ruoyi.dec.util.pinyin4j.getFirstLetter;

/**
 * 入库信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@RequiredArgsConstructor
@Service
public class DecInWarehouseServiceImpl implements IDecInWarehouseService {

    private final DecInWarehouseMapper baseMapper;

    private final IExternalDrugDictService iExternalDrugDictService;
    @Resource
    private DecInventoryMapper inventoryMapper;

    @Resource
    private final DecOutWarehouseMapper outWarehouseMapper;

    /**
     * 查询入库信息
     */
    @Override
    public DecInWarehouseVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询入库信息列表
     */
    @Override
    public TableDataInfo<DecInWarehouseVo> queryPageList(DecInWarehouseBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecInWarehouse> lqw = buildQueryWrapper(bo);
        Page<DecInWarehouseVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);

        // 只有 warehouseType="1" 时才需要查询药品价格
        if (StringUtils.isNotEmpty(bo.getWarehouseType()) && "1".equals(bo.getWarehouseType())) {
            setDrugSellingPrice(result.getRecords());
        }

        return TableDataInfo.build(result);
    }
    /**
     * 查询入库信息列表
     */
    @Override
    public List<DecInWarehouseVo> queryList(DecInWarehouseBo bo) {
        LambdaQueryWrapper<DecInWarehouse> lqw = buildQueryWrapper(bo);
        List<DecInWarehouseVo> decInWarehouseVos = baseMapper.selectVoList(lqw);

        // 只有 warehouseType="1" 时才需要查询药品价格
        if (StringUtils.isNotEmpty(bo.getWarehouseType()) && "1".equals(bo.getWarehouseType())) {
            setDrugSellingPrice(decInWarehouseVos);
        }

        return decInWarehouseVos;
    }

    /**
     * 设置药品销售价格
     */
    private void setDrugSellingPrice(List<DecInWarehouseVo> warehouseVos) {

        List<Long> inventoryIds = warehouseVos.stream()
            .map(DecInWarehouseVo::getInventoryId)
            .filter(Objects::nonNull)
            .distinct()
            .collect(Collectors.toList());

        // 2. 批量查询
        if (!inventoryIds.isEmpty()) {
            Map<Long, DecInventoryVo> inventoryMap = inventoryMapper.selectVoBatchIds(inventoryIds)
                .stream()
                .collect(Collectors.toMap(DecInventoryVo::getId, Function.identity()));

            // 3. 设置价格
            warehouseVos.forEach(x -> {
                if (x.getInventoryId() != null) {
                    DecInventoryVo inventory = inventoryMap.get(x.getInventoryId());
                    x.setDrugSellingPrice(
                        inventory != null && inventory.getDrugSellingPrice() != null
                            ? inventory.getDrugSellingPrice()
                            : BigDecimal.ZERO
                    );
                } else {
                    x.setDrugSellingPrice(BigDecimal.ZERO);
                }
            });
        }
    }
    private LambdaQueryWrapper<DecInWarehouse> buildQueryWrapper(DecInWarehouseBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecInWarehouse> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getWarehouseReceipt()), DecInWarehouse::getWarehouseReceipt, bo.getWarehouseReceipt());
        lqw.like(StringUtils.isNotBlank(bo.getWarehouseName()), DecInWarehouse::getWarehouseName, bo.getWarehouseName());
        lqw.eq(StringUtils.isNotBlank(bo.getWarehouseType()), DecInWarehouse::getWarehouseType, bo.getWarehouseType());
        lqw.eq(StringUtils.isNotBlank(bo.getInStatus()), DecInWarehouse::getInStatus, bo.getInStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugName()), DecInWarehouse::getDrugName, bo.getDrugName());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugSupplier()), DecInWarehouse::getDrugSupplier, bo.getDrugSupplier());
        lqw.eq(StringUtils.isNotBlank(bo.getDrugProducer()), DecInWarehouse::getDrugProducer, bo.getDrugProducer());

        lqw.orderByDesc(DecInWarehouse::getId);
        if(StringUtils.isNotEmpty(bo.getBeginTime()) && StringUtils.isNotEmpty(bo.getEndTime())){
            lqw.between(bo.getBeginTime() != null && bo.getEndTime() != null,
                DecInWarehouse::getReceiptTime, bo.getBeginTime(), bo.getEndTime() );
        }
        if(StringUtils.isNotEmpty(bo.getIds())){
            lqw.in(StringUtils.isNotEmpty(bo.getIds()),DecInWarehouse::getId,Arrays.asList(bo.getIds().split(",")));
        }
        return lqw;
    }

    /**
     * 新增入库信息
     */
    @Override
    public Boolean insertByBo(DecInWarehouseBo bo) {
        DecInWarehouse add = BeanUtil.toBean(bo, DecInWarehouse.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }
    /**
     * 批量新增入库信息
     */
    @Override
    @DSTransactional
    public Boolean insertBatchByBo(List<DecInWarehouseBo> bos) {
        ArrayList<DecInWarehouse> decInWarehouses = new ArrayList<>();
        for (DecInWarehouseBo bo : bos) {
            DecInWarehouse add = BeanUtil.toBean(bo, DecInWarehouse.class);
            decInWarehouses.add(add);
            LambdaQueryWrapper<DecInventory> lqw = Wrappers.lambdaQuery();
            // lqw.eq(DecInventory :: getDrugInfoId, bo.getDrugInfoId());
            // 修改为药品编码相同就修改原库存
            lqw.eq(DecInventory :: getDrugCode, bo.getDrugCode());
            lqw.eq(DecInventory::getWarehouseType,"1");
            List<DecInventoryVo> inventoryVos = inventoryMapper.selectVoList(lqw);
            DecInventory inventory = new DecInventory();
            if(inventoryVos.size() > 0){
                inventory.setId(inventoryVos.get(0).getId());
                inventory.setDrugAmount(inventoryVos.get(0).getDrugAmount().add(bo.getDrugAmount()));
                inventoryMapper.updateById(inventory);
                add.setInventoryId(inventory.getId());
            }else{
                inventory = BeanUtil.toBean(bo, DecInventory.class);
                inventory.setPinyin(getFirstLetter(bo.getDrugName()));
                inventory.setInventoryMaximum(BigDecimal.valueOf(0));
                inventory.setInventoryMinimal(BigDecimal.valueOf(0));
                inventory.setDrugSechengPrice(bo.getDrugPurchasePrice());
                inventoryMapper.insert(inventory);
                add.setInventoryId(inventory.getId());
            }
            validEntityBeforeSave(add);
//            validDecInventorySave(inventory);
        }
        boolean flag = baseMapper.insertBatch(decInWarehouses) ;
        return flag;
    }

    /**
     * 修改入库信息
     */
    @Override
    public Boolean updateByBo(DecInWarehouseBo bo) {
        DecInWarehouse update = BeanUtil.toBean(bo, DecInWarehouse.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 同步数据数据校验
     */
    private  void validDecInventorySave(DecInventory decInventory){
        //TODO 做一些数据校验,如唯一约束
//     DecInventoryVo  inventory= inventoryMapper.selectVoById(decInventory.getId());
//        ExternalDrugDict externalDrugDict=new ExternalDrugDict();
//        externalDrugDict.setId(decInventory.getId());
//        externalDrugDict.setDrugType(Integer.valueOf(inventory.getDrugType()));
//        externalDrugDict.setDrugCode(inventory.getDrugCode());
//        externalDrugDict.setDrugName(inventory.getDrugName());
//        externalDrugDict.setStock(inventory.getDrugAmount().intValue()); //转为int类型
//        externalDrugDict.setSpec(inventory.getDrugSpecifications());
//        externalDrugDict.setUnit(inventory.getDrugUnit());
//        externalDrugDict.setManufacturer(inventory.getDrugProducer());
//        externalDrugDict.setStockWarnValue(inventory.getInventoryMinimal().intValue());
//        externalDrugDict.setPy(inventory.getPinyin());
//        externalDrugDict.setPrice(inventory.getDrugSellingPrice());
//        externalDrugDict.setCost(inventory.getDrugSechengPrice());
//        externalDrugDict.setStatus("0".equals(inventory.getStatus()) ? 1 : 0);
//     iExternalDrugDictService.insertExternalDrugDict(externalDrugDict);
    }


    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecInWarehouse entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除入库信息
     */
    @Override
    @Transactional
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
            Long id = ids.stream().findFirst().orElse(null);
            if (id == null){
                return false;
            }
            DecInWarehouse inventory = baseMapper.selectById(id);
            DecInventory decInventory = inventoryMapper.selectById(inventory.getInventoryId());
            decInventory.setDrugAmount(decInventory.getDrugAmount().subtract(inventory.getDrugAmount()));
            inventoryMapper.updateById(decInventory);
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 批量新增二级药房入库信息
     */
    @Override
    @Transactional
    public Boolean insertBatchPharmacy(List<DecInWarehouseBo> bos, Integer inType) {
        List<DecInWarehouse> decInWarehouses = new ArrayList<>();
        for (DecInWarehouseBo bo : bos) {
            DecInWarehouse add = BeanUtil.toBean(bo, DecInWarehouse.class);
            add.setInType(String.valueOf(inType));
            decInWarehouses.add(add);
        }

        try {
            boolean b = baseMapper.insertBatch(decInWarehouses);
            if (b && inType != null && inType.equals(2)) {
                for (DecInWarehouseBo bo : bos) {
                    DecInventory inventory = inventoryMapper.selectById(bo.getInventoryId());
                    if (inventory == null) {
                        throw new ServiceException(bo.getDrugName()+ "一级库存信息不存在，请联系管理员排查！");
                    }
                    DecInWarehouse update = BeanUtil.toBean(bo, DecInWarehouse.class);
                    boolean inventoryFlag = inventoryRecord(update, inventory,inType);
                    if (!inventoryFlag) {
                        throw new ServiceException("库存更新失败");
                    }
                }
            }
            return b;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    @Transactional
    public Boolean updatePharmacyByBo(DecInWarehouseBo bo) {
        DecInWarehouse update = BeanUtil.toBean(bo, DecInWarehouse.class);
        Boolean outWarehouseFlag = true;
        Boolean inventoryFlag = true;
        String inStatus = update.getInStatus();
        try {
            if ("2".equals(inStatus)) {
                validateFirstWarehouseInventory(update);
            }
            if ("4".equals(inStatus)) {
                DecInventory inventory = inventoryMapper.selectById(update.getInventoryId());
                if (inventory == null) {
                    throw new ServiceException("一级库存id:" + update.getInventoryId() + "不存在，请联系管理员排查！");
                }
                validateFirstWarehouseInventory(update);
                outWarehouseFlag = this.outWarehouseRecord(update, inventory);
                inventoryFlag = this.inventoryRecord(update, inventory, null);
            }
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
        return baseMapper.updateById(update) > 0 && outWarehouseFlag && inventoryFlag;
    }

    /**
     * 校验一级库存是否充足
     */
    private void validateFirstWarehouseInventory(DecInWarehouse update) {
        List<DecInventory> inventories = inventoryMapper.selectList(
            new LambdaQueryWrapper<DecInventory>()
                .eq(DecInventory::getDrugInfoId, update.getDrugInfoId())
                .eq(DecInventory::getWarehouseType, "1")  // 只查一级药房
        );

        if (inventories.isEmpty()) {
            throw new ServiceException("药品信息id:" + update.getDrugInfoId() + "在库存表中没有一级药房数据，请联系管理员排查！");
        }

        DecInventory firstWarehouse = inventories.get(0);
        if (firstWarehouse.getDrugAmount().compareTo(update.getDrugAmount()) < 0) {
            throw new ServiceException("一级库库存不足！");
        }
    }
    @Override
    public Boolean updatePharmacyByBoList(List<DecInWarehouseBo> dec) {
        if (dec == null) {
            return false;
        }

        boolean allSuccess = true;
        for (DecInWarehouseBo bo : dec) {
            try {
                DecInWarehouse update = BeanUtil.toBean(bo, DecInWarehouse.class);
                Boolean success = processSingleUpdate(update);
                if (!success) {
                    allSuccess = false;
                    // 可根据需求决定是否继续处理后续项或直接退出
                }
            } catch (Exception e) {
                allSuccess = false;
            }
        }
        return allSuccess;
    }

    private Boolean processSingleUpdate(DecInWarehouse update) {
        Boolean outWarehouseFlag = false;
        Boolean inventoryFlag = false;
        String inStatus = update.getInStatus();

        if(StringUtils.isNotEmpty(inStatus)){
            if ("4".equals(inStatus)) {
                DecInventory inventory = inventoryMapper.selectById(update.getInventoryId());
                if (inventory == null) {
                    throw new ServiceException("一级库存id:" + update.getInventoryId() + "不存在");
                }
                outWarehouseFlag = this.outWarehouseRecord(update, inventory);
                inventoryFlag = this.inventoryRecord(update, inventory, null);
            } else if ("1".equals(inStatus) || "3".equals(inStatus) || "2".equals(inStatus)) {
                outWarehouseFlag = true;
                inventoryFlag = true;
            }
        }else{
            outWarehouseFlag = true;
            inventoryFlag = true;
        }

        return baseMapper.updateById(update) > 0 && outWarehouseFlag && inventoryFlag;
    }


    /**
     * 一级库出库出库记录
     * */
    private Boolean outWarehouseRecord(DecInWarehouse update, DecInventory inventory) {
        DecOutWarehouse outWarehouse=new DecOutWarehouse();
        outWarehouse.setPinyin(getFirstLetter(update.getDrugName()));
        outWarehouse.setPrescriptionDetailId(null);
        outWarehouse.setDrugCode(update.getDrugCode());
        outWarehouse.setDrugName(update.getDrugName());
        outWarehouse.setDrugSpecifications(update.getDrugSpecifications());
        outWarehouse.setDrugUnit(update.getDrugUnit());
        outWarehouse.setDrugSellingPrice(inventory.getDrugSellingPrice());
        outWarehouse.setDrugSechengPrice(update.getDrugPurchasePrice());
        outWarehouse.setDrugAmount(update.getDrugAmount());
        outWarehouse.setOutboundType("0");
        outWarehouse.setCreateBy(update.getCreateBy());
        outWarehouse.setCreateTime(update.getCreateTime());
        outWarehouse.setDrugInfoId(update.getDrugInfoId());
        outWarehouse.setInventoryId(update.getInventoryId());
        outWarehouse.setOutboundRemark(update.getRemark());
        outWarehouse.setWarehouseType("1");
        outWarehouse.setOutType("1");
        return outWarehouseMapper.insert(outWarehouse) > 0;
    }

    private Boolean inventoryRecord(DecInWarehouse update, DecInventory inventory,Integer inType) {
        List<DecInventory> decInventorys = inventoryMapper.selectList(new LambdaQueryWrapper<DecInventory>().eq(DecInventory::getDrugInfoId, update.getDrugInfoId()));
        if (decInventorys.isEmpty() || decInventorys.size() > 2){
            throw new ServiceException("药品信息id:"+update.getDrugInfoId()+"不存在或在库存表中有大于2条的数据，请联系管理员排查！");
        }

        Boolean b1 = false;
        DecInventory decInventory1 = decInventorys.stream().filter(d -> d.getWarehouseType().equals("1")).findFirst().orElse(null);
        if (decInventory1 == null){
            throw new ServiceException("药品信息id:"+update.getDrugInfoId()+"在库存表中没有一级药房数据，请联系管理员排查！");
        } else {
            if(inType == null){
                DecInventory decInventoryNew1 = new DecInventory();
                decInventoryNew1.setId(decInventory1.getId());
                decInventoryNew1.setDrugAmount(decInventory1.getDrugAmount().subtract(update.getDrugAmount()));
                b1 = inventoryMapper.updateById(decInventoryNew1) > 0;
            }else {
                b1 = true;
            }
        }

        DecInventory decInventory2 = decInventorys.stream().filter(d -> d.getWarehouseType().equals("2")).findFirst().orElse(null);
        List<DecInventory> inventoryNewList = new ArrayList<>();
        DecInventory decInventoryNew2 = new DecInventory();
        if (decInventory2 != null){
            decInventoryNew2.setId(decInventory2.getId());
            decInventoryNew2.setDrugAmount(decInventory2.getDrugAmount().add(update.getDrugAmount()));
            inventoryNewList.add(decInventoryNew2);
        } else {
            decInventoryNew2.setWarehouseName(update.getWarehouseName());
            decInventoryNew2.setDrugPlace(update.getDrugPlace());
            decInventoryNew2.setDrugCode(update.getDrugCode());
            decInventoryNew2.setDrugName(update.getDrugName());
            decInventoryNew2.setDrugAmount(update.getDrugAmount());
            decInventoryNew2.setDrugSpecifications(update.getDrugSpecifications());
            decInventoryNew2.setDrugUnit(update.getDrugUnit());
            decInventoryNew2.setDrugSupplier(update.getDrugSupplier());
            decInventoryNew2.setDrugProducer(update.getDrugProducer());
            decInventoryNew2.setDrugOrigin(update.getDrugOrigin());
            decInventoryNew2.setInventoryMaximum(BigDecimal.valueOf(0));
            decInventoryNew2.setInventoryMinimal(BigDecimal.valueOf(0));
            decInventoryNew2.setCreateBy(update.getCreateBy());
            decInventoryNew2.setCreateTime(update.getCreateTime());
            decInventoryNew2.setDrugInfoId(update.getDrugInfoId());
            decInventoryNew2.setPinyin(getFirstLetter(update.getDrugName()));
            decInventoryNew2.setDrugSellingPrice(inventory.getDrugSellingPrice());
            decInventoryNew2.setDrugSechengPrice(update.getDrugPurchasePrice());
            decInventoryNew2.setDrugType(update.getDrugType());
            decInventoryNew2.setWarehouseType("2");
            decInventoryNew2.setStatus("1");
            inventoryNewList.add(decInventoryNew2);
        }
        boolean b2 = inventoryMapper.insertOrUpdate(decInventoryNew2);
        return b1 && b2;
    }


}
