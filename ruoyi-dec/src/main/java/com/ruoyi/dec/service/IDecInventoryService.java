package com.ruoyi.dec.service;

import com.ruoyi.common.core.domain.R;
import com.ruoyi.dec.domain.DecInventory;
import com.ruoyi.dec.domain.vo.DecInventoryVo;
import com.ruoyi.dec.domain.bo.DecInventoryBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import javax.servlet.http.HttpServletResponse;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 库存信息Service接口
 *
 * @author ruoyi
 * @date 2024-10-11
 */
public interface IDecInventoryService {

    /**
     * 查询库存信息
     */
    DecInventoryVo queryById(Long id);

    /**
     * 查询库存信息列表
     */
    TableDataInfo<DecInventoryVo> queryPageList(DecInventoryBo bo, PageQuery pageQuery);

    /**
     * 查询库存信息列表
     */
    List<DecInventoryVo> queryList(DecInventoryBo bo);

    /**
     * 新增库存信息
     */
    Boolean insertByBo(DecInventoryBo bo);

    /**
     * 修改库存信息
     */
    Boolean updateByBo(DecInventoryBo bo);

    /**
     * 校验并批量删除库存信息信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    TableDataInfo<List<Map>> inventoryQueryPageList(DecInventoryBo bo, PageQuery pageQuery);

    List<Map> inventoryList(DecInventoryBo bo, HttpServletResponse response);

    void export(DecInventoryBo bo,List<DecInventoryVo> list,HttpServletResponse response);

    TableDataInfo<Map> hospitalInventoryCountQueryPageList(DecInventoryBo bo, PageQuery pageQuery);

    List<Map> hospitalInventoryExport(DecInventoryBo bo, HttpServletResponse response);
}
