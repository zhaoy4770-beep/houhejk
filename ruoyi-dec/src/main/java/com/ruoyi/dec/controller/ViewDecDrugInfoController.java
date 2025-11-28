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
import com.ruoyi.dec.domain.vo.ViewDecDrugInfoVo;
import com.ruoyi.dec.domain.bo.ViewDecDrugInfoBo;
import com.ruoyi.dec.service.IViewDecDrugInfoService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 药材视图
 *
 * @author ruoyi
 * @date 2025-07-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/decUser/ViewDecDrugInfo")
public class ViewDecDrugInfoController extends BaseController {

    private final IViewDecDrugInfoService iViewDecDrugInfoService;

    /**
     * 查询药材视图列表
     */
    @SaCheckPermission("decUser:ViewDecDrugInfo:list")
    @GetMapping("/list")
    public TableDataInfo<ViewDecDrugInfoVo> list(ViewDecDrugInfoBo bo, PageQuery pageQuery) {
        return iViewDecDrugInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出药材视图列表
     */
    @SaCheckPermission("decUser:ViewDecDrugInfo:export")
    @Log(title = "药材视图", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ViewDecDrugInfoBo bo, HttpServletResponse response) {
        List<ViewDecDrugInfoVo> list = iViewDecDrugInfoService.queryList(bo);
        iViewDecDrugInfoService.export(list,response);
//        ExcelUtil.exportExcel(list, "药材视图", ViewDecDrugInfoVo.class, response);
    }

    /**
     * 获取药材视图详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("decUser:ViewDecDrugInfo:query")
    @GetMapping("/{id}")
    public R<ViewDecDrugInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iViewDecDrugInfoService.queryById(id));
    }

    /**
     * 新增药材视图
     */
    @SaCheckPermission("decUser:ViewDecDrugInfo:add")
    @Log(title = "药材视图", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ViewDecDrugInfoBo bo) {
        return toAjax(iViewDecDrugInfoService.insertByBo(bo));
    }

    /**
     * 修改药材视图
     */
    @SaCheckPermission("decUser:ViewDecDrugInfo:edit")
    @Log(title = "药材视图", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ViewDecDrugInfoBo bo) {
        return toAjax(iViewDecDrugInfoService.updateByBo(bo));
    }

    /**
     * 删除药材视图
     *
     * @param ids 主键串
     */
    @SaCheckPermission("decUser:ViewDecDrugInfo:remove")
    @Log(title = "药材视图", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iViewDecDrugInfoService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
