package com.ruoyi.dec.mapper;

import com.ruoyi.dec.domain.DecOutWarehouse;
import com.ruoyi.dec.domain.bo.DecOutWarehouseBo;
import com.ruoyi.dec.domain.vo.DecOutWarehouseVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 出库信息Mapper接口
 *
 * @author ruoyi
 * @date 2024-10-11
 */
public interface DecOutWarehouseMapper extends BaseMapperPlus<DecOutWarehouseMapper, DecOutWarehouse, DecOutWarehouseVo> {


    List<DecOutWarehouseVo> selectGroupedData(DecOutWarehouseBo bo);
}
