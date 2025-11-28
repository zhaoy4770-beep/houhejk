package com.ruoyi.dec.service;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.ruoyi.dec.domain.ExternalDrugDict;
import com.ruoyi.dec.domain.vo.ExternalDrugDictVo;
import com.ruoyi.dec.domain.bo.ExternalDrugDictBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 外部系统药品字典Service接口
 *
 * @author ruoyi
 * @date 2025-03-06
 */
public interface IExternalDrugDictService  {

    /**
     * 查询外部系统药品字典
     */
    ExternalDrugDictVo queryById(Long id);

    /**
     * 查询外部系统药品字典列表
     */
    TableDataInfo<ExternalDrugDictVo> queryPageList(ExternalDrugDictBo bo, PageQuery pageQuery);

    /**
     * 查询外部系统药品字典列表
     */
    List<ExternalDrugDictVo> queryList(ExternalDrugDictBo bo);

    /**
     * 新增外部系统药品字典
     */
    Boolean insertByBo(ExternalDrugDictBo bo);

    /**
     * 修改外部系统药品字典
     */
    Boolean updateByBo(ExternalDrugDictBo bo);

    /**
     * 校验并批量删除外部系统药品字典信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);



    /**
     * 新增药品字典
     *
     * @param externalDrugDict 药品字典信息
     * @return 受影响的行数
     */

    int insertExternalDrugDict(ExternalDrugDict externalDrugDict);

    /**
     * 根据ID删除药品字典
     *
     * @param id 药品字典ID
     * @return 受影响的行数
     */

    int deleteExternalDrugDictById(Long id);

    /**
     * 更新药品字典信息
     *
     * @param externalDrugDict 药品字典信息
     * @return 受影响的行数
     */


    int updateExternalDrugDict(ExternalDrugDict externalDrugDict);

    /**
     * 根据ID查询药品字典
     *
     * @param id 药品字典ID
     * @return 药品字典信息
     */

    ExternalDrugDict selectExternalDrugDictByIdslave(Long id);

    /**
     * 动态查询药品字典列表
     *
     * @param externalDrugDict 查询条件
     * @return 药品字典列表
     */

    List<ExternalDrugDict> selectExternalDrugDictList(ExternalDrugDict externalDrugDict);




}
