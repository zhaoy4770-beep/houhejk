package com.ruoyi.dec.service;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.dec.domain.bo.DecPrescriptionBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionVo;

import java.util.Collection;
import java.util.List;

/**
 * 处方列Service接口
 *
 * @author ruoyi
 * @date 2024-10-08
 */
public interface IDecPrescriptionService {

    /**
     * 查询处方列
     */
    DecPrescriptionVo queryById(Long id);

    /**
     * 查询处方列列表
     */
    TableDataInfo<DecPrescriptionVo> queryPageList(DecPrescriptionBo bo, PageQuery pageQuery);

    /**
     * 查询处方列列表
     */
    List<DecPrescriptionVo> queryList(DecPrescriptionBo bo);

    /**
     * 新增处方列
     */
    Boolean insertByBo(DecPrescriptionBo bo);

    /**
     * 修改处方列
     */
    Boolean updateByBo(DecPrescriptionBo bo);

    /**
     * 校验并批量删除处方列信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
