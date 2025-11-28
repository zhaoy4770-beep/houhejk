package com.ruoyi.system.controller;

import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import com.ruoyi.dec.domain.bo.DecPrescriptionRecordBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionRecordVo;
import com.ruoyi.dec.service.IDecPrescriptionRecordService;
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
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 处方记录
 *
 * @author ruoyi
 * @date 2025-06-11
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/system/prescriptionRecord")
public class DecPrescriptionRecordController extends BaseController {

    private final IDecPrescriptionRecordService iDecPrescriptionRecordService;

    /**
     * 查询处方记录列表
     */
    @SaCheckPermission("system:prescriptionRecord:list")
    @GetMapping("/list")
    public TableDataInfo<DecPrescriptionRecordVo> list(DecPrescriptionRecordBo bo, PageQuery pageQuery) {
        return iDecPrescriptionRecordService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出处方记录列表
     */
    @SaCheckPermission("system:prescriptionRecord:export")
    @Log(title = "处方记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecPrescriptionRecordBo bo, HttpServletResponse response) {
        List<DecPrescriptionRecordVo> list = iDecPrescriptionRecordService.queryList(bo);
        ExcelUtil.exportExcel(list, "处方记录", DecPrescriptionRecordVo.class, response);
    }

    /**
     * 获取处方记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:prescriptionRecord:query")
    @GetMapping("/{id}")
    public R<DecPrescriptionRecordVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecPrescriptionRecordService.queryById(id));
    }

    /**
     * 新增处方记录
     */
    @SaCheckPermission("system:prescriptionRecord:add")
    @Log(title = "处方记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecPrescriptionRecordBo bo) {
        return toAjax(iDecPrescriptionRecordService.insertByBo(bo));
    }

    /**
     * 修改处方记录
     */
    @SaCheckPermission("system:prescriptionRecord:edit")
    @Log(title = "处方记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecPrescriptionRecordBo bo) {
        return toAjax(iDecPrescriptionRecordService.updateByBo(bo));
    }

    /**
     * 删除处方记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:prescriptionRecord:remove")
    @Log(title = "处方记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecPrescriptionRecordService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
