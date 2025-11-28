package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import com.ruoyi.dec.util.CallExpressNewAPIService;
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
import com.ruoyi.dec.domain.vo.DecMallOrderVo;
import com.ruoyi.dec.domain.bo.DecMallOrderBo;
import com.ruoyi.dec.service.IDecMallOrderService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 配送订单
 *
 * @author ruoyi
 * @date 2024-10-22
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/decmallorder")
public class DecMallOrderController extends BaseController {

    private final IDecMallOrderService iDecMallOrderService;

    /**
     * 查询配送订单列表
     */
    @SaCheckPermission("dec:decmallorder:list")
    @GetMapping("/list")
    public TableDataInfo<DecMallOrderVo> list(DecMallOrderBo bo, PageQuery pageQuery) {
        return iDecMallOrderService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出配送订单列表
     */
    @SaCheckPermission("dec:decmallorder:export")
    @Log(title = "配送订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecMallOrderBo bo, HttpServletResponse response) {
        List<DecMallOrderVo> list = iDecMallOrderService.queryList(bo);
        ExcelUtil.exportExcel(list, "配送订单", DecMallOrderVo.class, response);
    }

    /**
     * 获取配送订单详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("dec:decmallorder:query")
    @GetMapping("/{id}")
    public R<DecMallOrderVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecMallOrderService.queryById(id));
    }

    /**
     * 新增配送订单
     */
    @SaCheckPermission("dec:decmallorder:add")
    @Log(title = "配送订单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecMallOrderBo bo) {
        return toAjax(iDecMallOrderService.insertByBo(bo));
    }


//    /**
//     * 新增配送订单
//     */
//    @SaCheckPermission("dec:decmallorder:wlfhadd")
//    @Log(title = "配送订单", businessType = BusinessType.INSERT)
//    @RepeatSubmit()
//    @PostMapping()
//    public R<Void> wlfhadd(@RequestParam Map<String, String> params) {
//
//        System.err.println(""+params.toString());
//
//        return null;
//    }



    /**
     * 修改配送订单
     */
    @SaCheckPermission("dec:decmallorder:edit")
    @Log(title = "配送订单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecMallOrderBo bo) {
        return toAjax(iDecMallOrderService.updateByBo(bo));
    }

    /**
     * 删除配送订单
     *
     * @param ids 主键串
     */
    @SaCheckPermission("dec:decmallorder:remove")
    @Log(title = "配送订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecMallOrderService.deleteWithValidByIds(Arrays.asList(ids), true));
    }


    /**
     * 订单路由查询
     */
    @SaCheckPermission("dec:decmallorder:luyouCX")
    @GetMapping("/luyouCX")
    public String luyouCX(String order_sn) {
        String  result ="";
        try {
            result =  CallExpressNewAPIService.DingDanCX(order_sn);
        }catch (Exception e){
            return result;
        }
        return result;
    }




}
