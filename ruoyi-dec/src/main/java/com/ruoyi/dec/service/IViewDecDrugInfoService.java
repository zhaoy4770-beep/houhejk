package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.ViewDecDrugInfo;
import com.ruoyi.dec.domain.vo.ViewDecDrugInfoVo;
import com.ruoyi.dec.domain.bo.ViewDecDrugInfoBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import javax.servlet.http.HttpServletResponse;
import java.util.Collection;
import java.util.List;

/**
 * 药材视图Service接口
 *
 * @author ruoyi
 * @date 2025-07-11
 */
public interface IViewDecDrugInfoService {

    /**
     * 查询药材视图
     */
    ViewDecDrugInfoVo queryById(Long id);

    /**
     * 查询药材视图列表
     */
    TableDataInfo<ViewDecDrugInfoVo> queryPageList(ViewDecDrugInfoBo bo, PageQuery pageQuery);

    /**
     * 查询药材视图列表
     */
    List<ViewDecDrugInfoVo> queryList(ViewDecDrugInfoBo bo);

    /**
     * 新增药材视图
     */
    Boolean insertByBo(ViewDecDrugInfoBo bo);

    /**
     * 修改药材视图
     */
    Boolean updateByBo(ViewDecDrugInfoBo bo);

    /**
     * 校验并批量删除药材视图信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    void export(List<ViewDecDrugInfoVo> list, HttpServletResponse response);
}
