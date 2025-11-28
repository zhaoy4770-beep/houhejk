package com.ruoyi.dec.mapper;

import cn.hutool.db.Page;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.dec.domain.DecInventory;
import com.ruoyi.dec.domain.DecPurchaseInventory;
import com.ruoyi.dec.domain.bo.DecInventoryBo;
import com.ruoyi.dec.domain.vo.DecInventoryVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

/**
 * 库存信息Mapper接口
 *
 * @author ruoyi
 * @date 2024-10-11
 */
public interface DecInventoryMapper extends BaseMapperPlus<DecInventoryMapper, DecInventory, DecInventoryVo> {


    List<Map> inventoryCount(DecInventoryBo bo);

    @Update("UPDATE dec_inventory SET drug_amount = #{drugAmount}, version = version + 1 " +
        "WHERE id = #{id} AND version = #{version}")
    int updateByIdWithOptimisticLock(DecInventory entity);

    List<Map> hospitalInventoryMap(DecInventoryBo bo);

    Long hospitalInventoryCount(DecInventoryBo bo);
}
