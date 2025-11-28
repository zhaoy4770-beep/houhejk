package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecCostInfo;
import com.ruoyi.dec.domain.vo.DecCostInfoVo;
import com.ruoyi.dec.domain.bo.DecCostInfoBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 费用明细Service接口
 *
 * @author ruoyi
 * @date 2024-10-21
 */
public interface IDecCostInfoService {

    /**
     * 查询费用明细
     */
    DecCostInfoVo queryById(Long id);

    /**
     * 查询费用明细列表
     */
    TableDataInfo<DecCostInfoVo> queryPageList(DecCostInfoBo bo, PageQuery pageQuery);

    /**
     * 查询费用明细列表
     */
    List<DecCostInfoVo> queryList(DecCostInfoBo bo);

    /**
     * 新增费用明细
     */
    Boolean insertByBo(DecCostInfoBo bo);

    /**
     * 修改费用明细
     */
    Boolean updateByBo(DecCostInfoBo bo);

    /**
     * 校验并批量删除费用明细信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
