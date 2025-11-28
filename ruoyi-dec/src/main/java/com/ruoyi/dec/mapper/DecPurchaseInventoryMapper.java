package com.ruoyi.dec.mapper;

import com.ruoyi.dec.domain.DecPurchaseInventory;
import com.ruoyi.dec.domain.bo.DecPurchaseInventoryBo;
import com.ruoyi.dec.domain.vo.DecPurchaseInventoryVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

/**
 * 集采库存Mapper接口
 *
 * @author ruoyi
 * @date 2025-07-10
 */
public interface DecPurchaseInventoryMapper extends BaseMapperPlus<DecPurchaseInventoryMapper, DecPurchaseInventory, DecPurchaseInventoryVo> {

    List<Map> getPurchaseComsume(DecPurchaseInventoryBo bo);

    @Update("UPDATE dec_purchase_inventory SET drug_amount = #{drugAmount}, version = version + 1 " +
        "WHERE id = #{id} AND version = #{version}")
    int updateByIdWithOptimisticLock(DecPurchaseInventory entity);
}
