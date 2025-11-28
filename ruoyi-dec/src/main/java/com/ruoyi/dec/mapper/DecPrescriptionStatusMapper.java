package com.ruoyi.dec.mapper;

import com.ruoyi.dec.domain.DecPrescriptionStatus;
import com.ruoyi.dec.domain.bo.DecPrescriptionStatusBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionOutboundVo;
import com.ruoyi.dec.domain.vo.DecPrescriptionStatusVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 处方流程状态Mapper接口
 *
 * @author ruoyi
 * @date 2024-10-15
 */
public interface DecPrescriptionStatusMapper extends BaseMapperPlus<DecPrescriptionStatusMapper, DecPrescriptionStatus, DecPrescriptionStatusVo> {

    List<DecPrescriptionStatusVo> getWorkloadList(DecPrescriptionStatusBo bo);

    List<DecPrescriptionStatusVo> getChildrenList(DecPrescriptionStatusBo bo);
}
