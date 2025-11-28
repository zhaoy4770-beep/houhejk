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
import com.ruoyi.dec.domain.vo.DecWarehouseVo;
import com.ruoyi.dec.domain.bo.DecWarehouseBo;
import com.ruoyi.dec.service.IDecWarehouseService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 仓库管理
 *
 * @author ruoyi
 * @date 2024-10-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/warehouse")
public class DecWarehouseController extends BaseController {

    private final IDecWarehouseService iDecWarehouseService;

    /**
     * 查询仓库管理列表
     */
//    @SaCheckPermission("system:warehouse:list")
    @GetMapping("/list")
    public TableDataInfo<DecWarehouseVo> list(DecWarehouseBo bo, PageQuery pageQuery) {
        return iDecWarehouseService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出仓库管理列表
     */
    @SaCheckPermission("system:warehouse:export")
    @Log(title = "仓库管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecWarehouseBo bo, HttpServletResponse response) {
        List<DecWarehouseVo> list = iDecWarehouseService.queryList(bo);
        ExcelUtil.exportExcel(list, "仓库管理", DecWarehouseVo.class, response);
    }

    /**
     * 获取仓库管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:warehouse:query")
    @GetMapping("/{id}")
    public R<DecWarehouseVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecWarehouseService.queryById(id));
    }

    /**
     * 新增仓库管理
     */
    @SaCheckPermission("system:warehouse:add")
    @Log(title = "仓库管理", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecWarehouseBo bo) {
        return toAjax(iDecWarehouseService.insertByBo(bo));
    }

    /**
     * 修改仓库管理
     */
    @SaCheckPermission("system:warehouse:edit")
    @Log(title = "仓库管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecWarehouseBo bo) {
        return toAjax(iDecWarehouseService.updateByBo(bo));
    }

    /**
     * 删除仓库管理
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:warehouse:remove")
    @Log(title = "仓库管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecWarehouseService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
