package com.ruoyi.dec.service;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.dec.domain.bo.DecWarehouseBo;
import com.ruoyi.dec.domain.vo.DecWarehouseVo;

import java.util.Collection;
import java.util.List;

/**
 * 仓库管理Service接口
 *
 * @author ruoyi
 * @date 2024-10-08
 */
public interface IDecWarehouseService {

    /**
     * 查询仓库管理
     */
    DecWarehouseVo queryById(Long id);

    /**
     * 查询仓库管理列表
     */
    TableDataInfo<DecWarehouseVo> queryPageList(DecWarehouseBo bo, PageQuery pageQuery);

    /**
     * 查询仓库管理列表
     */
    List<DecWarehouseVo> queryList(DecWarehouseBo bo);

    /**
     * 新增仓库管理
     */
    Boolean insertByBo(DecWarehouseBo bo);

    /**
     * 修改仓库管理
     */
    Boolean updateByBo(DecWarehouseBo bo);

    /**
     * 校验并批量删除仓库管理信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
