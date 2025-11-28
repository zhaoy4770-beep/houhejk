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
import com.ruoyi.dec.domain.vo.DecPrescriptionStatusVo;
import com.ruoyi.dec.domain.bo.DecPrescriptionStatusBo;
import com.ruoyi.dec.service.IDecPrescriptionStatusService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 处方流程状态
 *
 * @author ruoyi
 * @date 2024-10-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/prescriptionStatus")
public class DecPrescriptionStatusController extends BaseController {

    private final IDecPrescriptionStatusService iDecPrescriptionStatusService;

    /**
     * 查询处方流程状态（表单）
     */
    @SaCheckPermission("dec:prescriptionStatus:list")
    @GetMapping("/list")
    public TableDataInfo<DecPrescriptionStatusVo> list(DecPrescriptionStatusBo bo, PageQuery pageQuery) {
        return iDecPrescriptionStatusService.queryPageList(bo, pageQuery,"1");
    }
    /**
     * 查询处方流程状态列表(其他)
     */
    @SaCheckPermission("dec:prescriptionStatus:listNew")
    @GetMapping("/listNew")
    public TableDataInfo<DecPrescriptionStatusVo> listNew(DecPrescriptionStatusBo bo, PageQuery pageQuery) {
        return iDecPrescriptionStatusService.queryPageList(bo, pageQuery,"2");
    }

    /**
     * 导出处方流程状态列表
     */
    @SaCheckPermission("dec:prescriptionStatus:export")
    @Log(title = "处方流程状态", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecPrescriptionStatusBo bo, HttpServletResponse response) {
        List<DecPrescriptionStatusVo> list = iDecPrescriptionStatusService.queryList(bo);
        ExcelUtil.exportExcel(list, "处方流程状态", DecPrescriptionStatusVo.class, response);
    }

    /**
     * 获取处方流程状态详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:prescriptionStatus:query")
    @GetMapping("/{id}")
    public R<DecPrescriptionStatusVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecPrescriptionStatusService.queryById(id));
    }

    /**
     * 新增处方流程状态
     */
    @SaCheckPermission("dec:prescriptionStatus:add")
    @Log(title = "处方流程状态", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecPrescriptionStatusBo bo) {
        return toAjax(iDecPrescriptionStatusService.insertByBo(bo));
    }

    /**
     * 修改处方流程状态
     */
    @SaCheckPermission("dec:prescriptionStatus:edit")
    @Log(title = "处方流程状态", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecPrescriptionStatusBo bo) {
        return toAjax(iDecPrescriptionStatusService.updateByBo(bo));
    }

    /**
     * 删除处方流程状态
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:prescriptionStatus:remove")
    @Log(title = "处方流程状态", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecPrescriptionStatusService.deleteWithValidByIds(Arrays.asList(ids), true));
    }

    /**
     * 查询处方流程状态（统计）
     */
    @SaCheckPermission("dec:prescriptionStatus:list")
    @GetMapping("/workload")
    public TableDataInfo<DecPrescriptionStatusVo> workload(DecPrescriptionStatusBo bo, PageQuery pageQuery) {
        return iDecPrescriptionStatusService.getWorkloadList(bo, pageQuery);
    }

    /**
     * 查询处方流程状态详细信息
     */
    @SaCheckPermission("dec:prescriptionStatus:list")
    @GetMapping("/children")
    public TableDataInfo<DecPrescriptionStatusVo> children(DecPrescriptionStatusBo bo, PageQuery pageQuery) {
        return iDecPrescriptionStatusService.getChildrenList(bo, pageQuery);
    }
}
