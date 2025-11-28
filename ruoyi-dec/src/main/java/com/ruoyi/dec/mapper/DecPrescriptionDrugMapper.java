package com.ruoyi.dec.mapper;

import com.ruoyi.dec.domain.DecPrescriptionDrug;
import com.ruoyi.dec.domain.bo.DecPrescriptionDrugBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionDetailVo;
import com.ruoyi.dec.domain.vo.DecPrescriptionDrugVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;

import java.util.List;
import java.util.Map;

/**
 * 处方药品信息Mapper接口
 *
 * @author ruoyi
 * @date 2024-10-15
 */
public interface DecPrescriptionDrugMapper extends BaseMapperPlus<DecPrescriptionDrugMapper, DecPrescriptionDrug, DecPrescriptionDrugVo> {

    public List<DecPrescriptionDrug> selectDecPrescriptionDrugBoList(DecPrescriptionDrug dcPrescriptionDrug);

    public List<Map<String,Object>> kflistNew(DecPrescriptionDrug dcPrescriptionDrug);

    public List<Map> getCommonlyMedicinal();

    public List<Map> getTongBi();

    public Map getMonth();


    List<DecPrescriptionDetailVo> selectDecPrescriptionTody();
}
