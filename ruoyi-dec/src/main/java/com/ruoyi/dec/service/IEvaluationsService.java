package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.Evaluations;
import com.ruoyi.dec.domain.vo.EvaluationsVo;
import com.ruoyi.dec.domain.bo.EvaluationsBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 用户评价，包含物流、药房和疗效的评价信息Service接口
 *
 * @author ruoyi
 * @date 2025-06-23
 */
public interface IEvaluationsService {

    /**
     * 查询用户评价，包含物流、药房和疗效的评价信息
     */
    EvaluationsVo queryById(Long id);

    /**
     * 查询用户评价，包含物流、药房和疗效的评价信息列表
     */
    TableDataInfo<EvaluationsVo> queryPageList(EvaluationsBo bo, PageQuery pageQuery);

    /**
     * 查询用户评价，包含物流、药房和疗效的评价信息列表
     */
    List<EvaluationsVo> queryList(EvaluationsBo bo);

    /**
     * 新增用户评价，包含物流、药房和疗效的评价信息
     */
    Boolean insertByBo(EvaluationsBo bo);

    /**
     * 修改用户评价，包含物流、药房和疗效的评价信息
     */
    Boolean updateByBo(EvaluationsBo bo);

    /**
     * 校验并批量删除用户评价，包含物流、药房和疗效的评价信息信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
