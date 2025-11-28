package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.ruoyi.dec.domain.ExternalDrugDict;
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
import com.ruoyi.dec.domain.vo.ExternalDrugDictVo;
import com.ruoyi.dec.domain.bo.ExternalDrugDictBo;
import com.ruoyi.dec.service.IExternalDrugDictService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 外部系统药品字典
 *
 * @author ruoyi
 * @date 2025-03-06
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/drugDict")
public class ExternalDrugDictController extends BaseController {

    private final IExternalDrugDictService iExternalDrugDictService;

    /**
     * 查询外部系统药品字典列表
     */
    @SaCheckPermission("dec:drugDict:list")
    @GetMapping("/list")
    public TableDataInfo<ExternalDrugDictVo> list(ExternalDrugDictBo bo, PageQuery pageQuery) {
        return iExternalDrugDictService.queryPageList(bo, pageQuery);
    }


    @GetMapping("/listNew")
    public ExternalDrugDict listNew(ExternalDrugDictBo bo, PageQuery pageQuery) {
        return iExternalDrugDictService.selectExternalDrugDictByIdslave(1894L);
    }
    /**
     * 导出外部系统药品字典列表
     */
    @SaCheckPermission("dec:drugDict:export")
    @Log(title = "外部系统药品字典", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(ExternalDrugDictBo bo, HttpServletResponse response) {
        List<ExternalDrugDictVo> list = iExternalDrugDictService.queryList(bo);
        ExcelUtil.exportExcel(list, "外部系统药品字典", ExternalDrugDictVo.class, response);
    }

    /**
     * 获取外部系统药品字典详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:drugDict:query")
    @GetMapping("/{id}")
    public R<ExternalDrugDictVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iExternalDrugDictService.queryById(id));
    }

    /**
     * 新增外部系统药品字典
     */
    @SaCheckPermission("dec:drugDict:add")
    @Log(title = "外部系统药品字典", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody ExternalDrugDictBo bo) {
        return toAjax(iExternalDrugDictService.insertByBo(bo));
    }

    /**
     * 修改外部系统药品字典
     */
    @SaCheckPermission("dec:drugDict:edit")
    @Log(title = "外部系统药品字典", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody ExternalDrugDictBo bo) {
        return toAjax(iExternalDrugDictService.updateByBo(bo));
    }

    /**
     * 删除外部系统药品字典
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:drugDict:remove")
    @Log(title = "外部系统药品字典", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iExternalDrugDictService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
