package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecPrescriptionStatus;
import com.ruoyi.dec.domain.vo.DecPrescriptionStatusVo;
import com.ruoyi.dec.domain.bo.DecPrescriptionStatusBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 处方流程状态Service接口
 *
 * @author ruoyi
 * @date 2024-10-15
 */
public interface IDecPrescriptionStatusService {

    /**
     * 查询处方流程状态
     */
    DecPrescriptionStatusVo queryById(Long id);

    /**
     * 查询处方流程状态列表
     */
    TableDataInfo<DecPrescriptionStatusVo> queryPageList(DecPrescriptionStatusBo bo, PageQuery pageQuery,String type);

    /**
     * 查询处方流程状态列表
     */
    List<DecPrescriptionStatusVo> queryList(DecPrescriptionStatusBo bo);

    /**
     * 新增处方流程状态
     */
    Boolean insertByBo(DecPrescriptionStatusBo bo);

    /**
     * 修改处方流程状态
     */
    Boolean updateByBo(DecPrescriptionStatusBo bo);

    /**
     * 校验并批量删除处方流程状态信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);


    void handleStatus(DecPrescriptionStatus decPrescriptionStatus);

    TableDataInfo<DecPrescriptionStatusVo> getWorkloadList(DecPrescriptionStatusBo bo, PageQuery pageQuery);

    TableDataInfo<DecPrescriptionStatusVo> getChildrenList(DecPrescriptionStatusBo bo, PageQuery pageQuery);
}
