package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecOutWarehouse;
import com.ruoyi.dec.domain.vo.DecOutWarehouseVo;
import com.ruoyi.dec.domain.bo.DecOutWarehouseBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 出库信息Service接口
 *
 * @author ruoyi
 * @date 2024-10-29
 */
public interface IDecOutWarehouseService {

    /**
     * 查询出库信息
     */
    DecOutWarehouseVo queryById(Long id);

    /**
     * 查询出库信息列表
     */
    TableDataInfo<DecOutWarehouseVo> queryPageList(DecOutWarehouseBo bo, PageQuery pageQuery);

    /**
     * 查询出库信息列表
     */
    List<DecOutWarehouseVo> queryList(DecOutWarehouseBo bo);

    /**
     * 新增出库信息
     */
    Boolean insertByBo(DecOutWarehouseBo bo);

    /**
     * 修改出库信息
     */
    Boolean updateByBo(DecOutWarehouseBo bo);

    /**
     * 校验并批量删除出库信息信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
