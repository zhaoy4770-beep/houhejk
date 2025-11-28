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
import com.ruoyi.dec.domain.vo.DecPurchaseInventoryVo;
import com.ruoyi.dec.domain.bo.DecPurchaseInventoryBo;
import com.ruoyi.dec.service.IDecPurchaseInventoryService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集采库存
 *
 * @author ruoyi
 * @date 2025-07-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/decUser/purchaseInventory")
public class DecPurchaseInventoryController extends BaseController {

    private final IDecPurchaseInventoryService iDecPurchaseInventoryService;

    /**
     * 查询集采库存列表
     */
    @SaCheckPermission("decUser:purchaseInventory:list")
    @GetMapping("/list")
    public TableDataInfo<DecPurchaseInventoryVo> list(DecPurchaseInventoryBo bo, PageQuery pageQuery) {
        return iDecPurchaseInventoryService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出集采库存列表
     */
    @SaCheckPermission("decUser:purchaseInventory:export")
    @Log(title = "集采库存", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecPurchaseInventoryBo bo, HttpServletResponse response) {
        List<DecPurchaseInventoryVo> list = iDecPurchaseInventoryService.queryList(bo);
//        ExcelUtil.exportExcel(list, "集采库存", DecPurchaseInventoryVo.class, response);
        iDecPurchaseInventoryService.export(list,response);
    }

    /**
     * 获取集采库存详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("decUser:purchaseInventory:query")
    @GetMapping("/{id}")
    public R<DecPurchaseInventoryVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecPurchaseInventoryService.queryById(id));
    }

    /**
     * 新增集采库存
     */
    @SaCheckPermission("decUser:purchaseInventory:add")
    @Log(title = "集采库存", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecPurchaseInventoryBo bo) {
        return toAjax(iDecPurchaseInventoryService.insertByBo(bo));
    }

    /**
     * 修改集采库存
     */
    @SaCheckPermission("decUser:purchaseInventory:edit")
    @Log(title = "集采库存", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecPurchaseInventoryBo bo) {
        return toAjax(iDecPurchaseInventoryService.updateByBo(bo));
    }



    /**
     * 删除集采库存
     *
     * @param ids 主键串
     */
    @SaCheckPermission("decUser:purchaseInventory:remove")
    @Log(title = "集采库存", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecPurchaseInventoryService.deleteWithValidByIds(Arrays.asList(ids), true));
    }

    /**
     * 集采消耗统计
     *
     */
    @Log(title = "集采消耗统计")
    @GetMapping("/purchaseConsume")
    public TableDataInfo<Map> purchaseConsume(DecPurchaseInventoryBo bo, PageQuery pageQuery) {
        return iDecPurchaseInventoryService.getPurchaseComsume(bo,pageQuery);

    }

    /**
     * 集采消耗导出
     *
     */
    @Log(title = "集采消耗导出")
    @PostMapping("/purchaseConsumeExport")
    public void purchaseConsumeExport(DecPurchaseInventoryBo bo, HttpServletResponse response) {
//        ExcelUtil.exportExcel(list, "集采库存", DecPurchaseInventoryVo.class, response);
        iDecPurchaseInventoryService.purchaseConsumeExport(bo,response);
    }

}
