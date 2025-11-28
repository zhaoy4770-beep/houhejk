package com.ruoyi.dec.mapper;

import com.ruoyi.dec.domain.DecPrescriptionDetail;
import com.ruoyi.dec.domain.DecPrescriptionDrug;
import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionDetailVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 处方详情Mapper接口
 *
 * @author ruoyi
 * @date 2024-10-15
 */
public interface DecPrescriptionDetailMapper extends BaseMapperPlus<DecPrescriptionDetailMapper, DecPrescriptionDetail, DecPrescriptionDetailVo> {

    public List<Map<String,Object>> seladdresspeis(Map<String,Object> map);

    List<Map> selectDetailVoList(@Param("groupName") String groupName,@Param("type") String type,
                                 @Param("hospitalCode") String hospitalCode,@Param("status") String status);

    String selectLog(Long id);

    List<Map> financialReconciliation(DecPrescriptionDetailBo bo);

    Long financialReconciliationCount(DecPrescriptionDetailBo bo);
}
