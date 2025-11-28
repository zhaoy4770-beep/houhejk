package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.Map;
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
import com.ruoyi.dec.domain.vo.DecInWarehouseVo;
import com.ruoyi.dec.domain.bo.DecInWarehouseBo;
import com.ruoyi.dec.service.IDecInWarehouseService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入库信息
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/inWarehouse")
public class DecInWarehouseController extends BaseController {

    private final IDecInWarehouseService iDecInWarehouseService;

    /**
     * 查询入库信息列表
     */
    @SaCheckPermission("dec:inWarehouse:list")
    @GetMapping("/list")
    public TableDataInfo<DecInWarehouseVo> list(DecInWarehouseBo bo, PageQuery pageQuery) {
        return iDecInWarehouseService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出入库信息列表
     */
    @SaCheckPermission("dec:inWarehouse:export")
    @Log(title = "入库信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecInWarehouseBo bo, HttpServletResponse response) {
        List<DecInWarehouseVo> list = iDecInWarehouseService.queryList(bo);
        ExcelUtil.exportExcel(list, "入库信息", DecInWarehouseVo.class, response);
    }

    /**
     * 获取入库信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:inWarehouse:query")
    @GetMapping("/{id}")
    public R<DecInWarehouseVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecInWarehouseService.queryById(id));
    }

    /**
     * 新增入库信息
     */
    @SaCheckPermission("dec:inWarehouse:add")
    @Log(title = "入库信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody List<DecInWarehouseBo> bos) {
        return toAjax(iDecInWarehouseService.insertBatchByBo(bos));
    }

    /**
     * 新增二级药房入库信息
     */
    @SaCheckPermission("dec:inWarehouse:add")
    @Log(title = "二级药房入库信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/pharmacy")
    public R<Void> addPharmacy(@Validated(AddGroup.class) @RequestBody List<DecInWarehouseBo> bos,@RequestParam Integer inType) {
        return toAjax(iDecInWarehouseService.insertBatchPharmacy(bos,inType));
    }

    /**
     * 修改（审核）二级药房入库信息
     */
//    @SaCheckPermission("dec:inWarehouse:edit")
    @Log(title = "二级药房入库信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/updatePharmacy")
    public R<Void> updatePharmacy(@Validated(EditGroup.class) @RequestBody DecInWarehouseBo bo) {
        return toAjax(iDecInWarehouseService.updatePharmacyByBo(bo));
    }

    /**
     * 批量审核
     */
//    @SaCheckPermission("dec:inWarehouse:edit")
    @Log(title = "批量审核", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/updatePharmacyList")
    public R<Void> updatePharmacyList(@Validated(EditGroup.class) @RequestBody List<DecInWarehouseBo> bo) {
        return toAjax(iDecInWarehouseService.updatePharmacyByBoList(bo));
    }

    /**
     * 修改入库信息
     */
    @SaCheckPermission("dec:inWarehouse:edit")
    @Log(title = "入库信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecInWarehouseBo bo) {
        return toAjax(iDecInWarehouseService.updateByBo(bo));
    }

    /**
     * 删除入库信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:inWarehouse:remove")
    @Log(title = "入库信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecInWarehouseService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
