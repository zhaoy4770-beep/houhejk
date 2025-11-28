package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.VDetailParticle;
import com.ruoyi.dec.domain.vo.VDetailParticleVo;
import com.ruoyi.dec.domain.bo.VDetailParticleBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 颗粒药材Service接口
 *
 * @author ruoyi
 * @date 2025-07-01
 */
public interface IVDetailParticleService {

    /**
     * 查询颗粒药材
     */
    VDetailParticleVo queryById(Long PrescriptionId);

    /**
     * 查询颗粒药材列表
     */
    TableDataInfo<VDetailParticleVo> queryPageList(VDetailParticleBo bo, PageQuery pageQuery);

    /**
     * 查询颗粒药材列表
     */
    List<VDetailParticleVo> queryList(VDetailParticleBo bo);

    /**
     * 新增颗粒药材
     */
    Boolean insertByBo(VDetailParticleBo bo);

    /**
     * 修改颗粒药材
     */
    Boolean updateByBo(VDetailParticleBo bo);

    /**
     * 校验并批量删除颗粒药材信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
