package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import cn.dev33.satoken.annotation.SaIgnore;
import com.ruoyi.dec.data.service.IInteractiveDataService;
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
import com.ruoyi.dec.domain.vo.DecPrescriptionDetailVo;
import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;
import com.ruoyi.dec.service.IDecPrescriptionDetailService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 处方详情
 *
 * @author ruoyi
 * @date 2024-10-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/prescriptionDetail")
public class DecPrescriptionDetailController extends BaseController {

    private final IDecPrescriptionDetailService iDecPrescriptionDetailService;

    private final IInteractiveDataService iInteractiveDataService;

    /**
     * 查询处方详情列表
     */
    @SaCheckPermission("dec:prescriptionDetail:list")
    @GetMapping("/list")
    public TableDataInfo<DecPrescriptionDetailVo> list(DecPrescriptionDetailBo bo, PageQuery pageQuery) {
        return iDecPrescriptionDetailService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询处方详情列表
     */
    @GetMapping("/listNew")
    public TableDataInfo<DecPrescriptionDetailVo> listNew(DecPrescriptionDetailBo bo, PageQuery pageQuery) {
        return iDecPrescriptionDetailService.queryPageList(bo, pageQuery);
    }


    /**
     * 导出处方详情列表
     */
    @SaCheckPermission("dec:prescriptionDetail:export")
    @Log(title = "处方详情", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecPrescriptionDetailBo bo, HttpServletResponse response) {
        List<DecPrescriptionDetailVo> list = iDecPrescriptionDetailService.queryList(bo);
        ExcelUtil.exportExcel(list, "处方详情", DecPrescriptionDetailVo.class, response);
    }

    /**
     * 获取处方详情详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:prescriptionDetail:query")
    @GetMapping("/{id}")
    public R<DecPrescriptionDetailVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecPrescriptionDetailService.queryById(id));
    }

    /**
     * 新增处方详情
     */
    @SaCheckPermission("dec:prescriptionDetail:add")
    @Log(title = "处方详情", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecPrescriptionDetailBo bo) {
        return toAjax(iDecPrescriptionDetailService.insertByBo(bo));
    }

    /**
     * 修改处方详情     // 处方审核发药
     */
    @SaCheckPermission("dec:prescriptionDetail:edit")
    @Log(title = "处方详情", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecPrescriptionDetailBo bo) {
        return toAjax(iDecPrescriptionDetailService.updateByBo(bo));
    }



    /**
     * 删除处方详情
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:prescriptionDetail:remove")
    @Log(title = "处方详情", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecPrescriptionDetailService.deleteWithValidByIds(Arrays.asList(ids), true));
    }


    /**
     * 配药
     */
    @SaCheckPermission("dec:prescriptionDetail:edit")
    @Log(title = "处方配药", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/dispens")
    public R<Void> dispens(@Validated(EditGroup.class) @RequestBody DecPrescriptionDetailBo bo) {
        return toAjax(iDecPrescriptionDetailService.dispensByBo(bo));
    }

    /**
     * 核对
     */
    @SaCheckPermission("dec:prescriptionDetail:edit")
    @Log(title = "处方核对", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/check")
    public R<Void> check(@Validated(EditGroup.class) @RequestBody DecPrescriptionDetailBo bo) {
        return toAjax(iDecPrescriptionDetailService.checkByBo(bo));
    }


    /**
     * 泡药
     */
    @SaCheckPermission("dec:prescriptionDetail:edit")
    @Log(title = "处方泡药", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/soak")
    public R<Void> soak(@Validated(EditGroup.class) @RequestBody DecPrescriptionDetailBo bo) {
        return toAjax(iDecPrescriptionDetailService.soakByBo(bo));
    }

    /**
     * 煎煮
     */
    @SaCheckPermission("dec:prescriptionDetail:edit")
    @Log(title = "处方煎煮", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/decoct")
    public R<Void> decoct(@Validated(EditGroup.class) @RequestBody DecPrescriptionDetailBo bo) {
        return toAjax(iDecPrescriptionDetailService.decoctByBo(bo));
    }

    /**
     * 前台确认
     */
    @SaCheckPermission("dec:prescriptionDetail:edit")
    @Log(title = "前台确认", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/confirmation")
    public R<Void> confirmation(@Validated(EditGroup.class) @RequestBody DecPrescriptionDetailBo bo) {
        return toAjax(iDecPrescriptionDetailService.confirmationByBo(bo));
    }

    /**
     * 批量确认
     */
//    @SaCheckPermission("dec:prescriptionDetail:edit")
    @Log(title = "前台确认", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/confirmationList")
    public R<Void> confirmationList(@Validated(EditGroup.class) @RequestBody List<DecPrescriptionDetailBo> bo) {
        return toAjax(iDecPrescriptionDetailService.confirmationByBoList(bo));
    }
    /**
     * 药房退药
     */
    @Log(title = "药房退药", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PostMapping("/drugRepercussion")
    public R<Void> drugRepercussion(@Validated(EditGroup.class) @RequestBody DecPrescriptionDetailBo bo){
        return toAjax(iDecPrescriptionDetailService.drugRepercussion(bo));
    }

    /** 发药 */
    @PostMapping("/dispensing")
    public R<Void> dispensing(@Validated(EditGroup.class) @RequestBody DecPrescriptionDetailBo bo){
        return toAjax(iDecPrescriptionDetailService.dispensing(bo));
    }
    /**
     * 财务对账查询处方详情
     * */
    @GetMapping("/financialReconciliation")
    public TableDataInfo<Map> financialReconciliation(DecPrescriptionDetailBo bo,PageQuery pageQuery){
        return iDecPrescriptionDetailService.financialReconciliation(bo,pageQuery);
    }

    /**
     * 财务对账导出
     * */
    @PostMapping("/financialReconciliationExport")
    public void financialReconciliationExport(DecPrescriptionDetailBo bo, HttpServletResponse response){
        iDecPrescriptionDetailService.financialReconciliationExport(bo,response);
    }
}
