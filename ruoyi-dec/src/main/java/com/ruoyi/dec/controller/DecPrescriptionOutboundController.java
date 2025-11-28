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
import com.ruoyi.dec.domain.vo.DecPrescriptionOutboundVo;
import com.ruoyi.dec.domain.bo.DecPrescriptionOutboundBo;
import com.ruoyi.dec.service.IDecPrescriptionOutboundService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 处方出库管理
 *
 * @author ruoyi
 * @date 2024-10-29
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/prescriptionOutbound")
public class DecPrescriptionOutboundController extends BaseController {

    private final IDecPrescriptionOutboundService iDecPrescriptionOutboundService;

    /**
     * 查询处方出库管理列表
     */
    @SaCheckPermission("dec:prescriptionOutbound:list")
    @GetMapping("/list")
    public TableDataInfo<DecPrescriptionOutboundVo> list(DecPrescriptionOutboundBo bo, PageQuery pageQuery) {
        return iDecPrescriptionOutboundService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出处方出库管理列表
     */
    @PostMapping("/export")
    public void export(DecPrescriptionOutboundBo bo, HttpServletResponse response) {
        List<DecPrescriptionOutboundVo> list = iDecPrescriptionOutboundService.queryList(bo);
        iDecPrescriptionOutboundService.export(list,bo,response);
//        ExcelUtil.exportExcel(list, "处方出库管理", DecPrescriptionOutboundVo.class, response);
    }

    /**
     * 获取处方出库管理详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:prescriptionOutbound:query")
    @GetMapping("/{id}")
    public R<DecPrescriptionOutboundVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecPrescriptionOutboundService.queryById(id));
    }
}
