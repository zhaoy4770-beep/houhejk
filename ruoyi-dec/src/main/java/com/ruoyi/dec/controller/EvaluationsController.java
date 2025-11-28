package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import com.ruoyi.dec.domain.bo.EvaluationsBo;
import com.ruoyi.dec.domain.vo.EvaluationsVo;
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
import com.ruoyi.dec.service.IEvaluationsService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 用户评价，包含物流、药房和疗效的评价信息
 *
 * @author ruoyi
 * @date 2025-06-23
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/decUser/evaluations")
public class EvaluationsController extends BaseController {

    private final IEvaluationsService iEvaluationsService;

    /**
     * 查询用户评价，包含物流、药房和疗效的评价信息列表
     */
    @SaCheckPermission("decUser:evaluations:list")
    @GetMapping("/list")
    public TableDataInfo<EvaluationsVo> list(EvaluationsBo bo, PageQuery pageQuery) {
        return iEvaluationsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出用户评价，包含物流、药房和疗效的评价信息列表
     */
    @SaCheckPermission("decUser:evaluations:export")
    @Log(title = "用户评价，包含物流、药房和疗效的评价信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(EvaluationsBo bo, HttpServletResponse response) {
        List<EvaluationsVo> list = iEvaluationsService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户评价，包含物流、药房和疗效的评价信息", EvaluationsVo.class, response);
    }

    /**
     * 获取用户评价，包含物流、药房和疗效的评价信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("decUser:evaluations:query")
    @GetMapping("/{id}")
    public R<EvaluationsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iEvaluationsService.queryById(id));
    }

    /**
     * 新增用户评价，包含物流、药房和疗效的评价信息
     */
    @SaCheckPermission("decUser:evaluations:add")
    @Log(title = "用户评价，包含物流、药房和疗效的评价信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody EvaluationsBo bo) {
        return toAjax(iEvaluationsService.insertByBo(bo));
    }

    /**
     * 新增用户评价，包含物流、药房和疗效的评价信息
     */
    @Log(title = "用户评价，包含物流、药房和疗效的评价信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/addNew")
    public R<Void> addNew(@Validated(AddGroup.class) @RequestBody EvaluationsBo bo) {
        return toAjax(iEvaluationsService.insertByBo(bo));
    }

    /**
     * 修改用户评价，包含物流、药房和疗效的评价信息
     */
    @SaCheckPermission("decUser:evaluations:edit")
    @Log(title = "用户评价，包含物流、药房和疗效的评价信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody EvaluationsBo bo) {
        return toAjax(iEvaluationsService.updateByBo(bo));
    }

    /**
     * 删除用户评价，包含物流、药房和疗效的评价信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("decUser:evaluations:remove")
    @Log(title = "用户评价，包含物流、药房和疗效的评价信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iEvaluationsService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
