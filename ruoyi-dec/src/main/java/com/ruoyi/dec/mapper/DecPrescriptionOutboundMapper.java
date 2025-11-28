package com.ruoyi.dec.mapper;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.dec.domain.DecPrescriptionOutbound;
import com.ruoyi.dec.domain.bo.DecPrescriptionOutboundBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionOutboundVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 处方出库管理Mapper接口
 *
 * @author ruoyi
 * @date 2024-10-29
 */
public interface DecPrescriptionOutboundMapper extends BaseMapperPlus<DecPrescriptionOutboundMapper, DecPrescriptionOutbound, DecPrescriptionOutboundVo> {

    List<DecPrescriptionOutboundVo> selectGroupedData(DecPrescriptionOutboundBo bo);

    Long selectGroupedDataCount(DecPrescriptionOutboundBo bo);
}
