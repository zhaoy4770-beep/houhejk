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
import com.ruoyi.dec.domain.vo.DecCostInfoVo;
import com.ruoyi.dec.domain.bo.DecCostInfoBo;
import com.ruoyi.dec.service.IDecCostInfoService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 费用明细
 *
 * @author ruoyi
 * @date 2024-10-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/costInfo")
public class DecCostInfoController extends BaseController {

    private final IDecCostInfoService iDecCostInfoService;

    /**
     * 查询费用明细列表
     */
    @SaCheckPermission("dec:costInfo:list")
    @GetMapping("/list")
    public TableDataInfo<DecCostInfoVo> list(DecCostInfoBo bo, PageQuery pageQuery) {
        return iDecCostInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出费用明细列表
     */
    @SaCheckPermission("dec:costInfo:export")
    @Log(title = "费用明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecCostInfoBo bo, HttpServletResponse response) {
        List<DecCostInfoVo> list = iDecCostInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "费用明细", DecCostInfoVo.class, response);
    }

    /**
     * 获取费用明细详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:costInfo:query")
    @GetMapping("/{id}")
    public R<DecCostInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecCostInfoService.queryById(id));
    }

    /**
     * 新增费用明细
     */
    @SaCheckPermission("dec:costInfo:add")
    @Log(title = "费用明细", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecCostInfoBo bo) {
        return toAjax(iDecCostInfoService.insertByBo(bo));
    }

    /**
     * 修改费用明细
     */
    @SaCheckPermission("dec:costInfo:edit")
    @Log(title = "费用明细", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecCostInfoBo bo) {
        return toAjax(iDecCostInfoService.updateByBo(bo));
    }

    /**
     * 删除费用明细
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:costInfo:remove")
    @Log(title = "费用明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecCostInfoService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
