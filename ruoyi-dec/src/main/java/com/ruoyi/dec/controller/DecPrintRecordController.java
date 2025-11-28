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
import com.ruoyi.dec.domain.vo.DecPrintRecordVo;
import com.ruoyi.dec.domain.bo.DecPrintRecordBo;
import com.ruoyi.dec.service.IDecPrintRecordService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 打印记录
 *
 * @author ruoyi
 * @date 2024-10-30
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/printRecord")
public class DecPrintRecordController extends BaseController {

    private final IDecPrintRecordService iDecPrintRecordService;

    /**
     * 查询打印记录列表
     */
    @SaCheckPermission("dec:printRecord:list")
    @GetMapping("/list")
    public TableDataInfo<DecPrintRecordVo> list(DecPrintRecordBo bo, PageQuery pageQuery) {
        return iDecPrintRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出打印记录列表
     */
    @SaCheckPermission("dec:printRecord:export")
    @Log(title = "打印记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecPrintRecordBo bo, HttpServletResponse response) {
        List<DecPrintRecordVo> list = iDecPrintRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "打印记录", DecPrintRecordVo.class, response);
    }

    /**
     * 获取打印记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:printRecord:query")
    @GetMapping("/{id}")
    public R<DecPrintRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecPrintRecordService.queryById(id));
    }

    /**
     * 新增打印记录
     */
    @SaCheckPermission("dec:printRecord:add")
    @Log(title = "打印记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecPrintRecordBo bo) {
        return toAjax(iDecPrintRecordService.insertByBo(bo));
    }

    /**
     * 修改打印记录
     */
    @SaCheckPermission("dec:printRecord:edit")
    @Log(title = "打印记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecPrintRecordBo bo) {
        return toAjax(iDecPrintRecordService.updateByBo(bo));
    }

    /**
     * 删除打印记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:printRecord:remove")
    @Log(title = "打印记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecPrintRecordService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
