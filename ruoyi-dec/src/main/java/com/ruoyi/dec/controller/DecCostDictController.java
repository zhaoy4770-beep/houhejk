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
import com.ruoyi.dec.domain.vo.DecCostDictVo;
import com.ruoyi.dec.domain.bo.DecCostDictBo;
import com.ruoyi.dec.service.IDecCostDictService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 费用字典
 *
 * @author ruoyi
 * @date 2024-10-21
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/costDict")
public class DecCostDictController extends BaseController {

    private final IDecCostDictService iDecCostDictService;

    /**
     * 查询费用字典列表
     */
    @SaCheckPermission("dec:costDict:list")
    @GetMapping("/list")
    public TableDataInfo<DecCostDictVo> list(DecCostDictBo bo, PageQuery pageQuery) {
        return iDecCostDictService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出费用字典列表
     */
    @SaCheckPermission("dec:costDict:export")
    @Log(title = "费用字典", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecCostDictBo bo, HttpServletResponse response) {
        List<DecCostDictVo> list = iDecCostDictService.queryList(bo);
        ExcelUtil.exportExcel(list, "费用字典", DecCostDictVo.class, response);
    }

    /**
     * 获取费用字典详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:costDict:query")
    @GetMapping("/{id}")
    public R<DecCostDictVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecCostDictService.queryById(id));
    }

    /**
     * 新增费用字典
     */
    @SaCheckPermission("dec:costDict:add")
    @Log(title = "费用字典", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecCostDictBo bo) {
        return toAjax(iDecCostDictService.insertByBo(bo));
    }

    /**
     * 修改费用字典
     */
    @SaCheckPermission("dec:costDict:edit")
    @Log(title = "费用字典", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecCostDictBo bo) {
        return toAjax(iDecCostDictService.updateByBo(bo));
    }

    /**
     * 删除费用字典
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:costDict:remove")
    @Log(title = "费用字典", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecCostDictService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
