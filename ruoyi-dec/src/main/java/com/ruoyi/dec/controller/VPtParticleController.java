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
import com.ruoyi.dec.domain.vo.VPtParticleVo;
import com.ruoyi.dec.domain.bo.VPtParticleBo;
import com.ruoyi.dec.service.IVPtParticleService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * VIEW
 *
 * @author ruoyi
 * @date 2025-07-01
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/ptParticle")
public class VPtParticleController extends BaseController {

    private final IVPtParticleService iVPtParticleService;

    /**
     * 查询VIEW列表
     */
    @SaCheckPermission("dec:ptParticle:list")
    @GetMapping("/list")
    public TableDataInfo<VPtParticleVo> list(VPtParticleBo bo, PageQuery pageQuery) {
        return iVPtParticleService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出VIEW列表
     */
    @SaCheckPermission("dec:ptParticle:export")
    @Log(title = "VIEW", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(VPtParticleBo bo, HttpServletResponse response) {
        List<VPtParticleVo> list = iVPtParticleService.queryList(bo);
        ExcelUtil.exportExcel(list, "VIEW", VPtParticleVo.class, response);
    }

    /**
     * 获取VIEW详细信息
     *
     * @param PrescriptionId 主键
     */
    @SaCheckPermission("dec:ptParticle:query")
    @GetMapping("/{PrescriptionId}")
    public R<VPtParticleVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long PrescriptionId) {
        return R.ok(iVPtParticleService.queryById(PrescriptionId));
    }

    /**
     * 新增VIEW
     */
    @SaCheckPermission("dec:ptParticle:add")
    @Log(title = "VIEW", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody VPtParticleBo bo) {
        return toAjax(iVPtParticleService.insertByBo(bo));
    }

    /**
     * 修改VIEW
     */
    @SaCheckPermission("dec:ptParticle:edit")
    @Log(title = "VIEW", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody VPtParticleBo bo) {
        return toAjax(iVPtParticleService.updateByBo(bo));
    }

    /**
     * 删除VIEW
     *
     * @param PrescriptionIds 主键串
     */
    @SaCheckPermission("dec:ptParticle:remove")
    @Log(title = "VIEW", businessType = BusinessType.DELETE)
    @DeleteMapping("/{PrescriptionIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] PrescriptionIds) {
        return toAjax(iVPtParticleService.deleteWithValidByIds(Arrays.asList(PrescriptionIds), true));
    }
}
