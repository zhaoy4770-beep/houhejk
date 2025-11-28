package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DevResponseData;
import com.ruoyi.dec.domain.vo.DevResponseDataVo;
import com.ruoyi.dec.domain.bo.DevResponseDataBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 邮政接口返回参数Service接口
 *
 * @author ruoyi
 * @date 2025-03-22
 */
public interface IDevResponseDataService {

    /**
     * 查询邮政接口返回参数
     */
    DevResponseDataVo queryById(Long id);

    /**
     * 查询邮政接口返回参数列表
     */
    TableDataInfo<DevResponseDataVo> queryPageList(DevResponseDataBo bo, PageQuery pageQuery);

    /**
     * 查询邮政接口返回参数列表
     */
    List<DevResponseDataVo> queryList(DevResponseDataBo bo);

    /**
     * 新增邮政接口返回参数
     */
    Boolean insertByBo(DevResponseDataBo bo);

    /**
     * 修改邮政接口返回参数
     */
    Boolean updateByBo(DevResponseDataBo bo);

    /**
     * 校验并批量删除邮政接口返回参数信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
