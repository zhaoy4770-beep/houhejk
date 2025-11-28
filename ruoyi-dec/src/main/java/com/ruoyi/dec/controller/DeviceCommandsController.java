package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import com.ruoyi.dec.domain.DeviceCommands;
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
import com.ruoyi.dec.domain.vo.DeviceCommandsVo;
import com.ruoyi.dec.domain.bo.DeviceCommandsBo;
import com.ruoyi.dec.service.IDeviceCommandsService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 设备指令
 *
 * @author ruoyi
 * @date 2025-03-17
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/deviceCommands")
public class DeviceCommandsController extends BaseController {

    private final IDeviceCommandsService iDeviceCommandsService;

    /**
     * 查询设备指令列表
     */
    @SaCheckPermission("dec:deviceCommands:list")
    @GetMapping("/list")
    public TableDataInfo<DeviceCommandsVo> list(DeviceCommandsBo bo, PageQuery pageQuery) {
        return iDeviceCommandsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出设备指令列表
     */
    @SaCheckPermission("dec:deviceCommands:export")
    @Log(title = "设备指令", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DeviceCommandsBo bo, HttpServletResponse response) {
        List<DeviceCommandsVo> list = iDeviceCommandsService.queryList(bo);
        ExcelUtil.exportExcel(list, "设备指令", DeviceCommandsVo.class, response);
    }

    /**
     * 获取设备指令详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:deviceCommands:query")
    @GetMapping("/{id}")
    public R<DeviceCommandsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDeviceCommandsService.queryById(id));
    }

    /**
     * 新增设备指令
     */
    @SaCheckPermission("dec:deviceCommands:add")
    @Log(title = "设备指令", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DeviceCommandsBo bo) {
        return toAjax(iDeviceCommandsService.insertByBo(bo));
    }

    /**
     * 修改设备指令
     */
    @SaCheckPermission("dec:deviceCommands:edit")
    @Log(title = "设备指令", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DeviceCommandsBo bo) {

        System.err.println(bo.toString()+"-------------");
        return toAjax(iDeviceCommandsService.updateByBo(bo));
    }

    /**
     * 删除设备指令
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:deviceCommands:remove")
    @Log(title = "设备指令", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDeviceCommandsService.deleteWithValidByIds(Arrays.asList(ids), true));
    }

    /**
     * 查询空闲煎煮设备列表
     */
    @SaCheckPermission("dec:deviceCommands:list")
    @PostMapping("/freeDeviceList")
    public List<DeviceCommands> freeDeviceList(@RequestBody Map<String, Object> map) {
        return iDeviceCommandsService.freeDeviceList(map);
    }
}
