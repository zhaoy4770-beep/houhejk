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
import com.ruoyi.dec.domain.vo.DeviceDynamicDataVo;
import com.ruoyi.dec.domain.bo.DeviceDynamicDataBo;
import com.ruoyi.dec.service.IDeviceDynamicDataService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 设备动态采集
 *
 * @author ruoyi
 * @date 2025-03-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/deviceDynamicData")
public class DeviceDynamicDataController extends BaseController {

    private final IDeviceDynamicDataService iDeviceDynamicDataService;

    /**
     * 查询设备动态采集列表
     */
    @SaCheckPermission("dec:deviceDynamicData:list")
    @GetMapping("/list")
    public TableDataInfo<DeviceDynamicDataVo> list(DeviceDynamicDataBo bo, PageQuery pageQuery) {
        return iDeviceDynamicDataService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出设备动态采集列表
     */
    @SaCheckPermission("dec:deviceDynamicData:export")
    @Log(title = "设备动态采集", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DeviceDynamicDataBo bo, HttpServletResponse response) {
        List<DeviceDynamicDataVo> list = iDeviceDynamicDataService.queryList(bo);
        ExcelUtil.exportExcel(list, "设备动态采集", DeviceDynamicDataVo.class, response);
    }

    /**
     * 获取设备动态采集详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:deviceDynamicData:query")
    @GetMapping("/{id}")
    public R<DeviceDynamicDataVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable String id) {
        return R.ok(iDeviceDynamicDataService.queryById(id));
    }

    /**
     * 新增设备动态采集
     */
    @SaCheckPermission("dec:deviceDynamicData:add")
    @Log(title = "设备动态采集", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DeviceDynamicDataBo bo) {
        return toAjax(iDeviceDynamicDataService.insertByBo(bo));
    }

    /**
     * 修改设备动态采集
     */
    @SaCheckPermission("dec:deviceDynamicData:edit")
    @Log(title = "设备动态采集", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DeviceDynamicDataBo bo) {
        return toAjax(iDeviceDynamicDataService.updateByBo(bo));
    }

    /**
     * 删除设备动态采集
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:deviceDynamicData:remove")
    @Log(title = "设备动态采集", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable String[] ids) {
        return toAjax(iDeviceDynamicDataService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
