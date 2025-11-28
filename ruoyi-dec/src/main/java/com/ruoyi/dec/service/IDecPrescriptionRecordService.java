package com.ruoyi.dec.service;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.dec.domain.bo.DecPrescriptionRecordBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionRecordVo;

import java.util.Collection;
import java.util.List;

/**
 * 处方记录Service接口
 *
 * @author ruoyi
 * @date 2025-06-11
 */
public interface IDecPrescriptionRecordService {

    /**
     * 查询处方记录
     */
    DecPrescriptionRecordVo queryById(Long id);

    /**
     * 查询处方记录列表
     */
    TableDataInfo<DecPrescriptionRecordVo> queryPageList(DecPrescriptionRecordBo bo, PageQuery pageQuery);

    /**
     * 查询处方记录列表
     */
    List<DecPrescriptionRecordVo> queryList(DecPrescriptionRecordBo bo);

    /**
     * 新增处方记录
     */
    Boolean insertByBo(DecPrescriptionRecordBo bo);

    /**
     * 修改处方记录
     */
    Boolean updateByBo(DecPrescriptionRecordBo bo);

    /**
     * 校验并批量删除处方记录信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
