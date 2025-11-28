package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import lombok.RequiredArgsConstructor;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.core.validate.QueryGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.dec.domain.vo.VDetailParticleVo;
import com.ruoyi.dec.domain.bo.VDetailParticleBo;
import com.ruoyi.dec.service.IVDetailParticleService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 颗粒药材
 *
 * @author ruoyi
 * @date 2025-07-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/detailParticle")
public class VDetailParticleController extends BaseController {

    private final IVDetailParticleService iVDetailParticleService;

    /**
     * 查询颗粒药材列表
     */
    @SaCheckPermission("dec:detailParticle:list")
    @GetMapping("/list")
    public TableDataInfo<VDetailParticleVo> list(VDetailParticleBo bo, PageQuery pageQuery) {
        return iVDetailParticleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出颗粒药材列表
     */
    @SaCheckPermission("dec:detailParticle:export")
    @Log(title = "颗粒药材", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(VDetailParticleBo bo, HttpServletResponse response) {
        List<VDetailParticleVo> list = iVDetailParticleService.queryList(bo);
        ExcelUtil.exportExcel(list, "颗粒药材", VDetailParticleVo.class, response);
    }

    /**
     * 获取颗粒药材详细信息
     *
     * @param PrescriptionId 主键
     */
    @SaCheckPermission("dec:detailParticle:query")
    @GetMapping("/{PrescriptionId}")
    public R<VDetailParticleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long PrescriptionId) {
        return R.ok(iVDetailParticleService.queryById(PrescriptionId));
    }

    /**
     * 新增颗粒药材
     */
    @SaCheckPermission("dec:detailParticle:add")
    @Log(title = "颗粒药材", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody VDetailParticleBo bo) {
        return toAjax(iVDetailParticleService.insertByBo(bo));
    }

    /**
     * 修改颗粒药材
     */
    @SaCheckPermission("dec:detailParticle:edit")
    @Log(title = "颗粒药材", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody VDetailParticleBo bo) {
        return toAjax(iVDetailParticleService.updateByBo(bo));
    }

    /**
     * 删除颗粒药材
     *
     * @param PrescriptionIds 主键串
     */
    @SaCheckPermission("dec:detailParticle:remove")
    @Log(title = "颗粒药材", businessType = BusinessType.DELETE)
    @DeleteMapping("/{PrescriptionIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] PrescriptionIds) {
        return toAjax(iVDetailParticleService.deleteWithValidByIds(Arrays.asList(PrescriptionIds), true));
    }
}
