package com.ruoyi.dec.mapper;

import com.ruoyi.dec.domain.DeviceDynamicData;
import com.ruoyi.dec.domain.vo.DeviceDynamicDataVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 设备动态采集Mapper接口
 *
 * @author ruoyi
 * @date 2025-03-17
 */
public interface DeviceDynamicDataMapper extends BaseMapperPlus<DeviceDynamicDataMapper, DeviceDynamicData, DeviceDynamicDataVo> {

    /**
     * 查询每个设备的最新温度数据
     *
     * @return 返回设备ID和最新温度的映射列表
     */
    List<DeviceDynamicData> selectLatestTempByDevice(@Param("deviceIds") List<String> deviceIds );


}
