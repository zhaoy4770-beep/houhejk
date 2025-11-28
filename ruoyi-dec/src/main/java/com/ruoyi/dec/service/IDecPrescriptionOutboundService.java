package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecPrescriptionOutbound;
import com.ruoyi.dec.domain.vo.DecPrescriptionOutboundVo;
import com.ruoyi.dec.domain.bo.DecPrescriptionOutboundBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import javax.servlet.http.HttpServletResponse;
import java.util.Collection;
import java.util.List;

/**
 * 处方出库管理Service接口
 *
 * @author ruoyi
 * @date 2024-10-29
 */
public interface IDecPrescriptionOutboundService {

    /**
     * 查询处方出库管理
     */
    DecPrescriptionOutboundVo queryById(Long id);

    /**
     * 查询处方出库管理列表
     */
    TableDataInfo<DecPrescriptionOutboundVo> queryPageList(DecPrescriptionOutboundBo bo, PageQuery pageQuery);

    /**
     * 查询处方出库管理列表
     */
    List<DecPrescriptionOutboundVo> queryList(DecPrescriptionOutboundBo bo);

    /**
     * 新增处方出库管理
     */
    Boolean insertByBo(DecPrescriptionOutboundBo bo);

    /**
     * 修改处方出库管理
     */
    Boolean updateByBo(DecPrescriptionOutboundBo bo);

    /**
     * 校验并批量删除处方出库管理信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    void export(List<DecPrescriptionOutboundVo> list, DecPrescriptionOutboundBo bo, HttpServletResponse response);
}
