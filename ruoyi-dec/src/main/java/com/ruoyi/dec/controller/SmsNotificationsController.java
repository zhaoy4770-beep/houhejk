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
import com.ruoyi.dec.domain.vo.SmsNotificationsVo;
import com.ruoyi.dec.domain.bo.SmsNotificationsBo;
import com.ruoyi.dec.service.ISmsNotificationsService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 短信通知
 *
 * @author ruoyi
 * @date 2024-10-09
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/decUser/smsNotifications")
public class SmsNotificationsController extends BaseController {

    private final ISmsNotificationsService iSmsNotificationsService;

    /**
     * 查询短信通知列表
     */
    @SaCheckPermission("decUser:smsNotifications:list")
    @GetMapping("/list")
    public TableDataInfo<SmsNotificationsVo> list(SmsNotificationsBo bo, PageQuery pageQuery) {
        return iSmsNotificationsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出短信通知列表
     */
    @SaCheckPermission("decUser:smsNotifications:export")
    @Log(title = "短信通知", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsNotificationsBo bo, HttpServletResponse response) {
        List<SmsNotificationsVo> list = iSmsNotificationsService.queryList(bo);
        ExcelUtil.exportExcel(list, "短信通知", SmsNotificationsVo.class, response);
    }

    /**
     * 获取短信通知详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("decUser:smsNotifications:query")
    @GetMapping("/{id}")
    public R<SmsNotificationsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iSmsNotificationsService.queryById(id));
    }

    /**
     * 新增短信通知
     */
    @SaCheckPermission("decUser:smsNotifications:add")
    @Log(title = "短信通知", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsNotificationsBo bo) {
        return toAjax(iSmsNotificationsService.insertByBo(bo));
    }

    /**
     * 修改短信通知
     */
    @SaCheckPermission("decUser:smsNotifications:edit")
    @Log(title = "短信通知", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsNotificationsBo bo) {
        return toAjax(iSmsNotificationsService.updateByBo(bo));
    }

    /**
     * 删除短信通知
     *
     * @param ids 主键串
     */
    @SaCheckPermission("decUser:smsNotifications:remove")
    @Log(title = "短信通知", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iSmsNotificationsService.deleteWithValidByIds(Arrays.asList(ids), true));
    }
}
