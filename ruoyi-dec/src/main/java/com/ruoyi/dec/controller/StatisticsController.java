package com.ruoyi.dec.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.dec.domain.bo.DecCostDictBo;
import com.ruoyi.dec.domain.vo.DecCostDictVo;
import com.ruoyi.dec.service.IDecCostDictService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 数据统计
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/dec/statistics")
public class StatisticsController extends BaseController {

    private final IDecCostDictService iDecCostDictService;

    /**
     * 查询费用字典列表
     */
    @SaCheckPermission("dec:costDict:list")
    @GetMapping("/list")
    public TableDataInfo<DecCostDictVo> list(DecCostDictBo bo, PageQuery pageQuery) {
        return iDecCostDictService.queryPageList(bo, pageQuery);
    }
}
