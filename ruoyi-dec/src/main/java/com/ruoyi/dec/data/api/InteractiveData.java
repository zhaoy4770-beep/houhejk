package com.ruoyi.dec.data.api;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.dec.data.domain.InventoryInfoVo;
import com.ruoyi.dec.data.service.IInteractiveDataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 数据交互接口
 *
 * @author ruoyi
 * @date 2024-10-11
 */

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/interactiveData")
@Slf4j
public class InteractiveData extends BaseController {

    private final IInteractiveDataService iInteractiveDataService;

    /**
     * 接收处方数据
     * @param data
     */
   // @Log(title = "接收处方数据", businessType = BusinessType.INSERT)
   // @RepeatSubmit()
    @PostMapping("/prescriptionInfo")
    public R<Void> receiveData(@RequestBody Map<String,Object> data) {
        return toAjax(iInteractiveDataService.receiveData(data));
    }

    /**
     * 获取药品信息列表
     */
    @Log(title = "获取药品信息列表", businessType = BusinessType.OTHER)
    @RepeatSubmit()
    @PostMapping("/getDrugInventory")
    public R<List<InventoryInfoVo>> getDrugInventory() {
        return R.ok(iInteractiveDataService.getDrugInventory());
    }

    @RepeatSubmit()
    @PostMapping("/refundFlag")
    public R<Boolean> refundFlag(@RequestBody Map<String,Object> data) {
        return R.ok(iInteractiveDataService.refundFlag(data));
    }


    @RepeatSubmit()
    @PostMapping("/refundFlagRM")
    public String refundFlagRM(@RequestBody String xmlBody) {
        return iInteractiveDataService.refundFlagRM(xmlBody);
    }

    /**
     * 平台效验药房库存量
     */
    @PostMapping("/checkInventory")
    public R<List<Map<String,Object>>> checkInventory(@RequestBody  List<Map<String,String>> drugCodes) {
        List<String> codes = drugCodes.stream().map(drug -> drug.get("code")).collect(Collectors.toList());
        return R.ok(iInteractiveDataService.checkInventory(codes));
    }

    /**
     * 代煎状态修改
     * @param data
     */
    @Log(title = "代煎状态修改", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping("/updateInfo")
    public R<Void> updateInfo(@RequestBody Map<String,Object> data) {
        return toAjax(iInteractiveDataService.updateInfo(data));
    }

    @PostMapping("/checkCompatibility")
    public R<List<Map<String, Object>>> checkCompatibility(@RequestBody  List<Map<String,String>> drugNames) {
//        List<String> drugName = drugNames.stream().map(drug -> drug.get("name")).collect(Collectors.toList());
        return R.ok(iInteractiveDataService.checkCompatibility(drugNames));
    }

}
