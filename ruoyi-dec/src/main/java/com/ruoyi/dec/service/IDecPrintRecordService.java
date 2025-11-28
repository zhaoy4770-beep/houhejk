package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecPrintRecord;
import com.ruoyi.dec.domain.vo.DecPrintRecordVo;
import com.ruoyi.dec.domain.bo.DecPrintRecordBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 打印记录Service接口
 *
 * @author ruoyi
 * @date 2024-10-30
 */
public interface IDecPrintRecordService {

    /**
     * 查询打印记录
     */
    DecPrintRecordVo queryById(Long id);

    /**
     * 查询打印记录列表
     */
    TableDataInfo<DecPrintRecordVo> queryPageList(DecPrintRecordBo bo, PageQuery pageQuery);

    /**
     * 查询打印记录列表
     */
    List<DecPrintRecordVo> queryList(DecPrintRecordBo bo);

    /**
     * 新增打印记录
     */
    Boolean insertByBo(DecPrintRecordBo bo);

    /**
     * 修改打印记录
     */
    Boolean updateByBo(DecPrintRecordBo bo);

    /**
     * 校验并批量删除打印记录信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
