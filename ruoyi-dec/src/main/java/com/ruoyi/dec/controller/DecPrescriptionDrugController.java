package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import com.ruoyi.dec.domain.DecPrescriptionDrug;
import com.ruoyi.dec.mapper.DecPrescriptionDrugMapper;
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
import com.ruoyi.dec.domain.vo.DecPrescriptionDrugVo;
import com.ruoyi.dec.domain.bo.DecPrescriptionDrugBo;
import com.ruoyi.dec.service.IDecPrescriptionDrugService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 处方药品信息
 *
 * @author ruoyi
 * @date 2024-10-15
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/prescriptionDrug")
public class DecPrescriptionDrugController extends BaseController {

    private final IDecPrescriptionDrugService iDecPrescriptionDrugService;
    private final DecPrescriptionDrugMapper prescriptionDrugMapper;
    /**
     * 查询处方药品信息列表
     */
    @SaCheckPermission("dec:prescriptionDrug:list")
    @GetMapping("/list")
    public TableDataInfo<DecPrescriptionDrugVo> list(DecPrescriptionDrugBo bo, PageQuery pageQuery) {
        return iDecPrescriptionDrugService.queryPageList(bo, pageQuery);
    }

    @GetMapping("/listNew")
    public TableDataInfo<DecPrescriptionDrugVo> listNew(DecPrescriptionDrugBo bo, PageQuery pageQuery) {
        return iDecPrescriptionDrugService.queryPageList(bo, pageQuery);
    }
    @SaCheckPermission("dec:prescriptionDrug:list")
    @GetMapping("/kflistNew")
    public List<Map<String,Object>> kflistNew(DecPrescriptionDrug bo) {

        return prescriptionDrugMapper.kflistNew(bo);
    }


    /**
     * 导出处方药品信息列表
     */
    @SaCheckPermission("dec:prescriptionDrug:export")
    @Log(title = "处方药品信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecPrescriptionDrugBo bo, HttpServletResponse response) {
        List<DecPrescriptionDrugVo> list = iDecPrescriptionDrugService.queryList(bo);
        ExcelUtil.exportExcel(list, "处方药品信息", DecPrescriptionDrugVo.class, response);
    }

    /**
     * 获取处方药品信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:prescriptionDrug:query")
    @GetMapping("/{id}")
    public R<DecPrescriptionDrugVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecPrescriptionDrugService.queryById(id));
    }

    /**
     * 新增处方药品信息
     */
    @SaCheckPermission("dec:prescriptionDrug:add")
    @Log(title = "处方药品信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecPrescriptionDrugBo bo) {
        return toAjax(iDecPrescriptionDrugService.insertByBo(bo));
    }

    /**
     * 修改处方药品信息
     */
    @SaCheckPermission("dec:prescriptionDrug:edit")
    @Log(title = "处方药品信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecPrescriptionDrugBo bo) {
        return toAjax(iDecPrescriptionDrugService.updateByBo(bo));
    }

    /**
     * 删除处方药品信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:prescriptionDrug:remove")
    @Log(title = "处方药品信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecPrescriptionDrugService.deleteWithValidByIds(Arrays.asList(ids), true));
    }


    /**
     * 常用药材
     */
    @GetMapping("/commonlyMedicinal")
    public R<List<Map>> listCommonlyMedicinal() {
        return R.ok(iDecPrescriptionDrugService.getCommonlyMedicinal());
    }

    /**
     *  当月 month
     * */
    @GetMapping("/largeScreen")
    public R<Map> largeScreen() {
        return R.ok(iDecPrescriptionDrugService.getLargeScreen());
    }

    /**
     * 近七日 seven days
     * */


}
