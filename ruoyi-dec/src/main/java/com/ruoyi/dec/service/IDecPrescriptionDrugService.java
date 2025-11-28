package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecPrescriptionDrug;
import com.ruoyi.dec.domain.vo.DecPrescriptionDrugVo;
import com.ruoyi.dec.domain.bo.DecPrescriptionDrugBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 处方药品信息Service接口
 *
 * @author ruoyi
 * @date 2024-10-15
 */
public interface IDecPrescriptionDrugService {

    /**
     * 查询处方药品信息
     */
    DecPrescriptionDrugVo queryById(Long id);

    /**
     * 查询处方药品信息列表
     */
    TableDataInfo<DecPrescriptionDrugVo> queryPageList(DecPrescriptionDrugBo bo, PageQuery pageQuery);

    /**
     * 查询处方药品信息列表
     */
    List<DecPrescriptionDrugVo> queryList(DecPrescriptionDrugBo bo);

    /**
     * 新增处方药品信息
     */
    Boolean insertByBo(DecPrescriptionDrugBo bo);

    /**
     * 修改处方药品信息
     */
    Boolean updateByBo(DecPrescriptionDrugBo bo);

    /**
     * 校验并批量删除处方药品信息信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    List<Map> getCommonlyMedicinal();

    Map getLargeScreen();

}
