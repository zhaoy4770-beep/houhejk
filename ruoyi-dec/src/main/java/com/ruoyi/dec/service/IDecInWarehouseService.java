package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecInWarehouse;
import com.ruoyi.dec.domain.vo.DecInWarehouseVo;
import com.ruoyi.dec.domain.bo.DecInWarehouseBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 入库信息Service接口
 *
 * @author ruoyi
 * @date 2024-10-11
 */
public interface IDecInWarehouseService {

    /**
     * 查询入库信息
     */
    DecInWarehouseVo queryById(Long id);

    /**
     * 查询入库信息列表
     */
    TableDataInfo<DecInWarehouseVo> queryPageList(DecInWarehouseBo bo, PageQuery pageQuery);

    /**
     * 查询入库信息列表
     */
    List<DecInWarehouseVo> queryList(DecInWarehouseBo bo);

    /**
     * 新增入库信息
     */
    Boolean insertByBo(DecInWarehouseBo bo);
    //** 批量添加
    Boolean insertBatchByBo(List<DecInWarehouseBo> bos);

    /**
     * 修改入库信息
     */
    Boolean updateByBo(DecInWarehouseBo bo);

    /**
     * 校验并批量删除入库信息信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 批量添加二级药房入库信息
     */
    Boolean insertBatchPharmacy(List<DecInWarehouseBo> bos,Integer inType);

    Boolean updatePharmacyByBo(DecInWarehouseBo bo);

    Boolean updatePharmacyByBoList(List<DecInWarehouseBo> bo);
}
