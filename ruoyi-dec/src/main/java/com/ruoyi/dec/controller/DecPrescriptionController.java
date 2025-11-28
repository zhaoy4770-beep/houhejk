package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.dec.domain.bo.DecPrescriptionBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionVo;
import com.ruoyi.dec.service.IDecPrescriptionService;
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
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;

/**
 * 处方列
 *
 * @author ruoyi
 * @date 2024-10-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/prescription")
public class DecPrescriptionController extends BaseController {

    private final IDecPrescriptionService iDecPrescriptionService;

    /**
     * 查询处方列列表
     */
    @SaCheckPermission("system:prescription:list")
    @GetMapping("/list")
    public TableDataInfo<DecPrescriptionVo> list(DecPrescriptionBo bo, PageQuery pageQuery) {
        return iDecPrescriptionService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出处方列列表
     */
    @SaCheckPermission("system:prescription:export")
    @Log(title = "处方列", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecPrescriptionBo bo, HttpServletResponse response) {
        List<DecPrescriptionVo> list = iDecPrescriptionService.queryList(bo);
        ExcelUtil.exportExcel(list, "处方列", DecPrescriptionVo.class, response);
    }

    /**
     * 获取处方列详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("system:prescription:query")
    @GetMapping("/{id}")
    public R<DecPrescriptionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecPrescriptionService.queryById(id));
    }

    /**
     * 新增处方列
     */
    @SaCheckPermission("system:prescription:add")
    @Log(title = "处方列", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecPrescriptionBo bo) {
        return toAjax(iDecPrescriptionService.insertByBo(bo));
    }


    /**
     * 新增处方列
     */
    @ResponseBody
    @PostMapping("/addNew")
    public  R<Void>  addNew(@Validated(AddGroup.class) @RequestBody DecPrescriptionBo bo)
    {
        System.err.println("============"+bo.toString());
        return toAjax(iDecPrescriptionService.insertByBo(bo));
    }




    /**
     * 修改处方列
     */
    @SaCheckPermission("system:prescription:edit")
    @Log(title = "处方列", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecPrescriptionBo bo) {
        return toAjax(iDecPrescriptionService.updateByBo(bo));
    }

    /**
     * 删除处方列
     *
     * @param ids 主键串
     */
    @SaCheckPermission("system:prescription:remove")
    @Log(title = "处方列", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecPrescriptionService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
