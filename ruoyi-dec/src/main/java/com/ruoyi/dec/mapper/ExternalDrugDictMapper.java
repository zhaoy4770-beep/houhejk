package com.ruoyi.dec.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.ruoyi.dec.domain.ExternalDrugDict;
import com.ruoyi.dec.domain.vo.ExternalDrugDictVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;

import java.util.List;

/**
 * 外部系统药品字典Mapper接口
 *
 * @author ruoyi
 * @date 2025-03-06
 */
public interface ExternalDrugDictMapper extends BaseMapperPlus<ExternalDrugDictMapper, ExternalDrugDict, ExternalDrugDictVo> {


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
     * @param externalDrugDict 药品字典externalDrugDict
     * @return 药品字典信息
     */

    ExternalDrugDict selectExternalDrugDictByIdslave(ExternalDrugDict externalDrugDict);

    /**
     * 动态查询药品字典列表
     *
     * @param externalDrugDict 查询条件
     * @return 药品字典列表
     */

    List<ExternalDrugDict> selectExternalDrugDictList(ExternalDrugDict externalDrugDict);


}
