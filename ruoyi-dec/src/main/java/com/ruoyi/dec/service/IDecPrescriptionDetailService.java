package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.dec.domain.vo.DecPrescriptionDetailVo;
import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import javax.servlet.http.HttpServletResponse;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 处方详情Service接口
 *
 * @author ruoyi
 * @date 2024-10-15
 */
public interface IDecPrescriptionDetailService {

    /**
     * 查询处方详情
     */
    DecPrescriptionDetailVo queryById(Long id);

    /**
     * 查询处方详情列表
     */
    TableDataInfo<DecPrescriptionDetailVo> queryPageList(DecPrescriptionDetailBo bo, PageQuery pageQuery);

    /**
     * 查询处方详情列表
     */
    List<DecPrescriptionDetailVo> queryList(DecPrescriptionDetailBo bo);

    /**
     * 新增处方详情
     */
    Boolean insertByBo(DecPrescriptionDetailBo bo);

    /**
     * 修改处方详情
     */
    Boolean updateByBo(DecPrescriptionDetailBo bo);

    /**
     * 校验并批量删除处方详情信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    /**
     * 配药
     */
    Boolean dispensByBo(DecPrescriptionDetailBo bo);

    /**
     * 泡药
     */
    Boolean soakByBo(DecPrescriptionDetailBo bo);


    Boolean decoctByBo(DecPrescriptionDetailBo bo);

    Boolean checkByBo(DecPrescriptionDetailBo bo);

    Boolean drugRepercussion(DecPrescriptionDetailBo bo);

    Boolean dispensing(DecPrescriptionDetailBo bo);

    Boolean confirmationByBo(DecPrescriptionDetailBo bo);

    Boolean confirmationByBoList(List<DecPrescriptionDetailBo> bo);

    TableDataInfo<Map> financialReconciliation(DecPrescriptionDetailBo bo, PageQuery pageQuery);

    void financialReconciliationExport(DecPrescriptionDetailBo bo, HttpServletResponse response);
}
