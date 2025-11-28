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
import com.ruoyi.dec.domain.vo.DecDrugInfoVo;
import com.ruoyi.dec.domain.bo.DecDrugInfoBo;
import com.ruoyi.dec.service.IDecDrugInfoService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 药品信息
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/drugInfo")
public class DecDrugInfoController extends BaseController {

    private final IDecDrugInfoService iDecDrugInfoService;

    /**
     * 查询药品信息列表
     */
    @SaCheckPermission("dec:drugInfo:list")
    @GetMapping("/list")
    public TableDataInfo<DecDrugInfoVo> list(DecDrugInfoBo bo, PageQuery pageQuery) {
        return iDecDrugInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 一级入库查询药品信息列表
     */
    @SaCheckPermission("dec:drugInfo:list")
    @GetMapping("/getDrugList")
    public TableDataInfo<DecDrugInfoVo> getDrugList(DecDrugInfoBo bo, PageQuery pageQuery) {
        return iDecDrugInfoService.getDrugList(bo, pageQuery);
    }
    /**
     * 导出药品信息列表
     */
    @SaCheckPermission("dec:drugInfo:export")
    @Log(title = "药品信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecDrugInfoBo bo, HttpServletResponse response) {
        List<DecDrugInfoVo> list = iDecDrugInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "药品信息", DecDrugInfoVo.class, response);
    }

    /**
     * 获取药品信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:drugInfo:query")
    @GetMapping("/{id}")
    public R<DecDrugInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecDrugInfoService.queryById(id));
    }

    /**
     * 新增药品信息
     */
    @SaCheckPermission("dec:drugInfo:add")
    @Log(title = "药品信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecDrugInfoBo bo) {

        return toAjax(iDecDrugInfoService.insertByBo(bo));
    }

    /**
     * 修改药品信息
     */
    @SaCheckPermission("dec:drugInfo:edit")
    @Log(title = "药品信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecDrugInfoBo bo) {
        return toAjax(iDecDrugInfoService.updateByBo(bo));
    }

    /**
     * 删除药品信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:drugInfo:remove")
    @Log(title = "药品信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecDrugInfoService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
