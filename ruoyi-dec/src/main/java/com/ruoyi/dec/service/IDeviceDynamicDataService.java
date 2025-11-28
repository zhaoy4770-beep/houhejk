package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.vo.DeviceDynamicDataVo;
import com.ruoyi.dec.domain.bo.DeviceDynamicDataBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import javax.validation.constraints.NotBlank;
import java.util.Collection;
import java.util.List;

/**
 * 设备动态采集Service接口
 *
 * @author ruoyi
 * @date 2025-03-17
 */
public interface IDeviceDynamicDataService {

    /**
     * 查询设备动态采集
     */
    DeviceDynamicDataVo queryById(String id);

    /**
     * 查询设备动态采集列表
     */
    TableDataInfo<DeviceDynamicDataVo> queryPageList(DeviceDynamicDataBo bo, PageQuery pageQuery);

    /**
     * 查询设备动态采集列表
     */
    List<DeviceDynamicDataVo> queryList(DeviceDynamicDataBo bo);

    /**
     * 新增设备动态采集
     */
    Boolean insertByBo(DeviceDynamicDataBo bo);

    /**
     * 修改设备动态采集
     */
    Boolean updateByBo(DeviceDynamicDataBo bo);

    /**
     * 校验并批量删除设备动态采集信息
     */
    Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid);


    Boolean validationPackage(String prescriptionNo, Long device);
}
