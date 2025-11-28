package com.ruoyi.dec.controller;

import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import com.ruoyi.dec.domain.bo.DecInWarehouseBo;
import com.ruoyi.dec.util.Keloop;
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
import com.ruoyi.dec.domain.vo.DecUserReceiveAddressVo;
import com.ruoyi.dec.domain.bo.DecUserReceiveAddressBo;
import com.ruoyi.dec.service.IDecUserReceiveAddressService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 用户收货地址
 *
 * @author ruoyi
 * @date 2024-10-08
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/decUser/userReceiveAddress")
public class DecUserReceiveAddressController extends BaseController {

    private final IDecUserReceiveAddressService iDecUserReceiveAddressService;

    /**
     * 查询用户收货地址列表
     */
    @SaCheckPermission("decUser:userReceiveAddress:list")
    @GetMapping("/list")
    public TableDataInfo<DecUserReceiveAddressVo> list(DecUserReceiveAddressBo bo, PageQuery pageQuery) {
        return iDecUserReceiveAddressService.queryPageList(bo, pageQuery);
    }

    /**
     * 查询用户收货地址列表
     */

    @GetMapping("/listNew")
    public TableDataInfo<DecUserReceiveAddressVo> listNew(DecUserReceiveAddressBo bo, PageQuery pageQuery) {
        return iDecUserReceiveAddressService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出用户收货地址列表
     */
    @SaCheckPermission("decUser:userReceiveAddress:export")
    @Log(title = "用户收货地址", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(DecUserReceiveAddressBo bo, HttpServletResponse response) {
        List<DecUserReceiveAddressVo> list = iDecUserReceiveAddressService.queryList(bo);
        ExcelUtil.exportExcel(list, "用户收货地址", DecUserReceiveAddressVo.class, response);
    }

    /**
     * 获取用户收货地址详细信息
     *
     * @param id 主键
     */
    @GetMapping("/{id}")
    public R<DecUserReceiveAddressVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(iDecUserReceiveAddressService.queryById(id));
    }


    /**
     * 新增用户收货地址
     */
    @SaCheckPermission("decUser:userReceiveAddress:add")
    @Log(title = "用户收货地址", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody DecUserReceiveAddressBo bo) {
        return toAjax(iDecUserReceiveAddressService.insertByBo(bo));
    }
    /**
     * 新增用户收货地址
     */
    @ResponseBody
    @PostMapping("/addNew")
    public R<Void> addNew(@Validated(AddGroup.class) @RequestBody DecUserReceiveAddressBo bo) {
        return toAjax(iDecUserReceiveAddressService.insertByBo(bo));
    }

    /**
     * 修改用户收货地址
     */
    @SaCheckPermission("decUser:userReceiveAddress:edit")
    @Log(title = "用户收货地址", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody DecUserReceiveAddressBo bo) {
        return toAjax(iDecUserReceiveAddressService.updateByBo(bo));
    }

    /**
     * 删除用户收货地址
     *
     * @param ids 主键串
     */
    @SaCheckPermission("decUser:userReceiveAddress:remove")
    @Log(title = "用户收货地址", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(iDecUserReceiveAddressService.deleteWithValidByIds(Arrays.asList(ids), true));
    }

    /**
     * 批量发货
     */
    @SaCheckPermission("decUser:userReceiveAddress:edit")
    @Log(title = "批量发货", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping("/list")
    public R<Void> editList(@Validated(EditGroup.class) @RequestBody List<DecUserReceiveAddressBo> bo,
                            @RequestParam String deliveryMethod,
                            @RequestParam String shipper) {
        return toAjax(iDecUserReceiveAddressService.updateByListBo(bo,deliveryMethod,shipper));
    }

    @GetMapping("/cancelOrder")
    public void cancelOrder(String tradeNo,String reason) throws Exception {
        Keloop.cancelOrder(tradeNo,reason);
    }
    @GetMapping("/getOrderInfo")
    public R<String> getOrderInfo(String tradeNo) throws Exception {
        return R.ok(Keloop.getOrderInfo(tradeNo));
    }

}
