package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecDrugInfo;
import com.ruoyi.dec.domain.vo.DecDrugInfoVo;
import com.ruoyi.dec.domain.bo.DecDrugInfoBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 药品信息Service接口
 *
 * @author ruoyi
 * @date 2024-10-11
 */
public interface IDecDrugInfoService {

    /**
     * 查询药品信息
     */
    DecDrugInfoVo queryById(Long id);

    /**
     * 查询药品信息列表
     */
    TableDataInfo<DecDrugInfoVo> queryPageList(DecDrugInfoBo bo, PageQuery pageQuery);

    TableDataInfo<DecDrugInfoVo> getDrugList(DecDrugInfoBo bo, PageQuery pageQuery);


    /**
     * 查询药品信息列表
     */
    List<DecDrugInfoVo> queryList(DecDrugInfoBo bo);

    /**
     * 新增药品信息
     */
    Boolean insertByBo(DecDrugInfoBo bo);

    /**
     * 修改药品信息
     */
    Boolean updateByBo(DecDrugInfoBo bo);

    /**
     * 校验并批量删除药品信息信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
