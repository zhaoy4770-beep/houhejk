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
import com.ruoyi.dec.domain.vo.DevResponseDataVo;
import com.ruoyi.dec.domain.bo.DevResponseDataBo;
import com.ruoyi.dec.service.IDevResponseDataService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 邮政接口返回参数
 *
 * @author ruoyi
 * @date 2025-03-22
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/devResponseData")
public class DevResponseDataController extends BaseController {

    private final IDevResponseDataService iDevResponseDataService;

    /**
     * 查询邮政接口返回参数列表
     */
    @SaCheckPermission("dec:devResponseData:list")
    @GetMapping("/list")
    public TableDataInfo<DevResponseDataVo> list(DevResponseDataBo bo, PageQuery pageQuery) {
        return iDevResponseDataService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出邮政接口返回参数列表
     */
    @SaCheckPermission("dec:devResponseData:export")
    @Log(title = "邮政接口返回参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DevResponseDataBo bo, HttpServletResponse response) {
        List<DevResponseDataVo> list = iDevResponseDataService.queryList(bo);
        ExcelUtil.exportExcel(list, "邮政接口返回参数", DevResponseDataVo.class, response);
    }

    /**
     * 获取邮政接口返回参数详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:devResponseData:query")
    @GetMapping("/{id}")
    public R<DevResponseDataVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDevResponseDataService.queryById(id));
    }

    /**
     * 新增邮政接口返回参数
     */
    @SaCheckPermission("dec:devResponseData:add")
    @Log(title = "邮政接口返回参数", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DevResponseDataBo bo) {
        return toAjax(iDevResponseDataService.insertByBo(bo));
    }

    /**
     * 修改邮政接口返回参数
     */
    @SaCheckPermission("dec:devResponseData:edit")
    @Log(title = "邮政接口返回参数", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DevResponseDataBo bo) {
        return toAjax(iDevResponseDataService.updateByBo(bo));
    }

    /**
     * 删除邮政接口返回参数
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:devResponseData:remove")
    @Log(title = "邮政接口返回参数", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDevResponseDataService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
