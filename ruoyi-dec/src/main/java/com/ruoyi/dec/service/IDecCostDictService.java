package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecCostDict;
import com.ruoyi.dec.domain.vo.DecCostDictVo;
import com.ruoyi.dec.domain.bo.DecCostDictBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 费用字典Service接口
 *
 * @author ruoyi
 * @date 2024-10-21
 */
public interface IDecCostDictService {

    /**
     * 查询费用字典
     */
    DecCostDictVo queryById(Long id);

    /**
     * 查询费用字典列表
     */
    TableDataInfo<DecCostDictVo> queryPageList(DecCostDictBo bo, PageQuery pageQuery);

    /**
     * 查询费用字典列表
     */
    List<DecCostDictVo> queryList(DecCostDictBo bo);

    /**
     * 新增费用字典
     */
    Boolean insertByBo(DecCostDictBo bo);

    /**
     * 修改费用字典
     */
    Boolean updateByBo(DecCostDictBo bo);

    /**
     * 校验并批量删除费用字典信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
