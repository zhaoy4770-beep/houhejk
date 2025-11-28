package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecMallOrder;
import com.ruoyi.dec.domain.vo.DecMallOrderVo;
import com.ruoyi.dec.domain.bo.DecMallOrderBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 配送订单Service接口
 *
 * @author ruoyi
 * @date 2024-10-22
 */
public interface IDecMallOrderService {

    /**
     * 查询配送订单
     */
    DecMallOrderVo queryById(Long id);

    /**
     * 查询配送订单列表
     */
    TableDataInfo<DecMallOrderVo> queryPageList(DecMallOrderBo bo, PageQuery pageQuery);

    /**
     * 查询配送订单列表
     */
    List<DecMallOrderVo> queryList(DecMallOrderBo bo);

    /**
     * 新增配送订单
     */
    Boolean insertByBo(DecMallOrderBo bo);

    /**
     * 修改配送订单
     */
    Boolean updateByBo(DecMallOrderBo bo);

    /**
     * 校验并批量删除配送订单信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
