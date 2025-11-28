package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.VPtParticle;
import com.ruoyi.dec.domain.vo.VPtParticleVo;
import com.ruoyi.dec.domain.bo.VPtParticleBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * VIEWService接口
 *
 * @author ruoyi
 * @date 2025-07-01
 */
public interface IVPtParticleService {

    /**
     * 查询VIEW
     */
    VPtParticleVo queryById(Long PrescriptionId);

    /**
     * 查询VIEW列表
     */
    TableDataInfo<VPtParticleVo> queryPageList(VPtParticleBo bo, PageQuery pageQuery);

    /**
     * 查询VIEW列表
     */
    List<VPtParticleVo> queryList(VPtParticleBo bo);

    /**
     * 新增VIEW
     */
    Boolean insertByBo(VPtParticleBo bo);

    /**
     * 修改VIEW
     */
    Boolean updateByBo(VPtParticleBo bo);

    /**
     * 校验并批量删除VIEW信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
