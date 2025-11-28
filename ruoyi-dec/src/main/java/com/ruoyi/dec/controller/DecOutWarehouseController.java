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
import com.ruoyi.dec.domain.vo.DecOutWarehouseVo;
import com.ruoyi.dec.domain.bo.DecOutWarehouseBo;
import com.ruoyi.dec.service.IDecOutWarehouseService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出库信息
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/outWarehouse")
public class DecOutWarehouseController extends BaseController {

    private final IDecOutWarehouseService iDecOutWarehouseService;

    /**
     * 查询出库信息列表
     */
    @SaCheckPermission("dec:outWarehouse:list")
    @GetMapping("/list")
    public TableDataInfo<DecOutWarehouseVo> list(DecOutWarehouseBo bo, PageQuery pageQuery) {
        return iDecOutWarehouseService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出出库信息列表
     */
    @SaCheckPermission("dec:outWarehouse:export")
    @Log(title = "出库信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecOutWarehouseBo bo, HttpServletResponse response) {
        List<DecOutWarehouseVo> list = iDecOutWarehouseService.queryList(bo);
        ExcelUtil.exportExcel(list, "出库信息", DecOutWarehouseVo.class, response);
    }

    /**
     * 获取出库信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:outWarehouse:query")
    @GetMapping("/{id}")
    public R<DecOutWarehouseVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecOutWarehouseService.queryById(id));
    }

    /**
     * 新增出库信息
     */
    @SaCheckPermission("dec:outWarehouse:add")
    @Log(title = "出库信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecOutWarehouseBo bo) {
        return toAjax(iDecOutWarehouseService.insertByBo(bo));
    }

    /**
     * 修改出库信息
     */
    @SaCheckPermission("dec:outWarehouse:edit")
    @Log(title = "出库信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecOutWarehouseBo bo) {
        return toAjax(iDecOutWarehouseService.updateByBo(bo));
    }

    /**
     * 删除出库信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:outWarehouse:remove")
    @Log(title = "出库信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecOutWarehouseService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
