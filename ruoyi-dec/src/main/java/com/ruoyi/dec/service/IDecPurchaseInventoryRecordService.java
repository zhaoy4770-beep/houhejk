package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecPurchaseInventoryRecord;
import com.ruoyi.dec.domain.vo.DecPurchaseInventoryRecordVo;
import com.ruoyi.dec.domain.bo.DecPurchaseInventoryRecordBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 集采记录Service接口
 *
 * @author ruoyi
 * @date 2025-08-25
 */
public interface IDecPurchaseInventoryRecordService {

    /**
     * 查询集采记录
     */
    DecPurchaseInventoryRecordVo queryById(Long id);

    /**
     * 查询集采记录列表
     */
    TableDataInfo<DecPurchaseInventoryRecordVo> queryPageList(DecPurchaseInventoryRecordBo bo, PageQuery pageQuery);

    /**
     * 查询集采记录列表
     */
    List<DecPurchaseInventoryRecordVo> queryList(DecPurchaseInventoryRecordBo bo);

    /**
     * 新增集采记录
     */
    Boolean insertByBo(DecPurchaseInventoryRecordBo bo);

    /**
     * 修改集采记录
     */
    Boolean updateByBo(DecPurchaseInventoryRecordBo bo);

    /**
     * 校验并批量删除集采记录信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
