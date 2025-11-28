package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecPurchaseInventory;
import com.ruoyi.dec.domain.vo.DecPurchaseInventoryVo;
import com.ruoyi.dec.domain.bo.DecPurchaseInventoryBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import javax.servlet.http.HttpServletResponse;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 集采库存Service接口
 *
 * @author ruoyi
 * @date 2025-07-10
 */
public interface IDecPurchaseInventoryService {

    /**
     * 查询集采库存
     */
    DecPurchaseInventoryVo queryById(Long id);

    /**
     * 查询集采库存列表
     */
    TableDataInfo<DecPurchaseInventoryVo> queryPageList(DecPurchaseInventoryBo bo, PageQuery pageQuery);

    /**
     * 查询集采库存列表
     */
    List<DecPurchaseInventoryVo> queryList(DecPurchaseInventoryBo bo);

    /**
     * 新增集采库存
     */
    Boolean insertByBo(DecPurchaseInventoryBo bo);

    /**
     * 修改集采库存
     */
    Boolean updateByBo(DecPurchaseInventoryBo bo);

    /**
     * 校验并批量删除集采库存信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    void export(List<DecPurchaseInventoryVo> list, HttpServletResponse response);

    TableDataInfo<Map> getPurchaseComsume(DecPurchaseInventoryBo bo, PageQuery pageQuery);

    void purchaseConsumeExport(DecPurchaseInventoryBo bo, HttpServletResponse response);
}
