package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import com.ruoyi.common.utils.StringUtils;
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
import com.ruoyi.dec.domain.vo.DecInventoryVo;
import com.ruoyi.dec.domain.bo.DecInventoryBo;
import com.ruoyi.dec.service.IDecInventoryService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 库存信息
 *
 * @author ruoyi
 * @date 2024-10-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/inventory")
public class DecInventoryController extends BaseController {

    private final IDecInventoryService iDecInventoryService;

    /**
     * 查询库存信息列表
     */
    @SaCheckPermission("dec:inventory:list")
    @GetMapping("/list")
    public TableDataInfo<DecInventoryVo> list(DecInventoryBo bo, PageQuery pageQuery) {
        return iDecInventoryService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出库存信息列表
     */
    @SaCheckPermission("dec:inventory:export")
    @Log(title = "库存信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecInventoryBo bo, HttpServletResponse response) {
        List<DecInventoryVo> list = iDecInventoryService.queryList(bo);
        // 2. 根据仓库类型选择导出方式
        if (StringUtils.isNotEmpty(bo.getWarehouseType()) && "1".equals(bo.getWarehouseType())) {
            // 仓库类型为1时，使用自定义导出逻辑
            iDecInventoryService.export(bo, list, response);
        } else {
            // 其他情况使用通用Excel工具导出
            ExcelUtil.exportExcel(list, "库存信息", DecInventoryVo.class, response);
        }
    }

    /**
     * 获取库存信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:inventory:query")
    @GetMapping("/{id}")
    public R<DecInventoryVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecInventoryService.queryById(id));
    }

    /**
     * 新增库存信息
     */
    @SaCheckPermission("dec:inventory:add")
    @Log(title = "库存信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecInventoryBo bo) {
        return toAjax(iDecInventoryService.insertByBo(bo));
    }

    /**
     * 修改库存信息
     */
//    @SaCheckPermission("dec:inventory:edit")
    @Log(title = "库存信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecInventoryBo bo) {
        return toAjax(iDecInventoryService.updateByBo(bo));
    }

    /**
     * 删除库存信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:inventory:remove")
    @Log(title = "库存信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecInventoryService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
    /**
     * 库存盘点
     *
     */
    @SaCheckPermission("dec:inventory:list")
    @GetMapping("/inventoryCount")
    public TableDataInfo<List<Map>> inventoryCount(DecInventoryBo bo, PageQuery pageQuery) {
        return iDecInventoryService.inventoryQueryPageList(bo, pageQuery);
    }

    /**
     * 库存盘点导出
     *
     */
    @SaCheckPermission("dec:inventory:export")
    @PostMapping("/inventoryCountExport")
    public void inventoryCountExport(DecInventoryBo bo, HttpServletResponse response) {
        List<Map> list = iDecInventoryService.inventoryList(bo,response);
    }

    /**
     * 医院库存查询
     * */
    @SaCheckPermission("dec:inventory:list")
    @GetMapping("/hospitalInventory")
    public TableDataInfo<Map> hospitalInventoryCount(DecInventoryBo bo, PageQuery pageQuery) {
        return iDecInventoryService.hospitalInventoryCountQueryPageList(bo, pageQuery);
    }

    /**
     * 医院库存查询导出
     *
     */
    @SaCheckPermission("dec:inventory:export")
    @PostMapping("/hospitalInventoryExport")
    public void hospitalInventoryExport(DecInventoryBo bo, HttpServletResponse response) {
        List<Map> list = iDecInventoryService.hospitalInventoryExport(bo,response);
    }
}
