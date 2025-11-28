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
import com.ruoyi.dec.domain.vo.DecPurchaseInventoryRecordVo;
import com.ruoyi.dec.domain.bo.DecPurchaseInventoryRecordBo;
import com.ruoyi.dec.service.IDecPurchaseInventoryRecordService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集采记录
 *
 * @author ruoyi
 * @date 2025-08-25
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/purchaseInventoryRecord")
public class DecPurchaseInventoryRecordController extends BaseController {

    private final IDecPurchaseInventoryRecordService iDecPurchaseInventoryRecordService;

    /**
     * 查询集采记录列表
     */
    @SaCheckPermission("dec:purchaseInventoryRecord:list")
    @GetMapping("/list")
    public TableDataInfo<DecPurchaseInventoryRecordVo> list(DecPurchaseInventoryRecordBo bo, PageQuery pageQuery) {
        return iDecPurchaseInventoryRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出集采记录列表
     */
    @SaCheckPermission("dec:purchaseInventoryRecord:export")
    @Log(title = "集采记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecPurchaseInventoryRecordBo bo, HttpServletResponse response) {
        List<DecPurchaseInventoryRecordVo> list = iDecPurchaseInventoryRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "集采记录", DecPurchaseInventoryRecordVo.class, response);
    }

    /**
     * 获取集采记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:purchaseInventoryRecord:query")
    @GetMapping("/{id}")
    public R<DecPurchaseInventoryRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecPurchaseInventoryRecordService.queryById(id));
    }

    /**
     * 新增集采记录
     */
    @SaCheckPermission("dec:purchaseInventoryRecord:add")
    @Log(title = "集采记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecPurchaseInventoryRecordBo bo) {
        return toAjax(iDecPurchaseInventoryRecordService.insertByBo(bo));
    }

    /**
     * 修改集采记录
     */
    @SaCheckPermission("dec:purchaseInventoryRecord:edit")
    @Log(title = "集采记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecPurchaseInventoryRecordBo bo) {
        return toAjax(iDecPurchaseInventoryRecordService.updateByBo(bo));
    }

    /**
     * 删除集采记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:purchaseInventoryRecord:remove")
    @Log(title = "集采记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecPurchaseInventoryRecordService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
