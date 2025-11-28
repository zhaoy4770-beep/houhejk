package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DeviceCommands;
import com.ruoyi.dec.domain.vo.DeviceCommandsVo;
import com.ruoyi.dec.domain.bo.DeviceCommandsBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 设备指令Service接口
 *
 * @author ruoyi
 * @date 2025-03-17
 */
public interface IDeviceCommandsService {

    /**
     * 查询设备指令
     */
    DeviceCommandsVo queryById(Long id);

    /**
     * 查询设备指令列表
     */
    TableDataInfo<DeviceCommandsVo> queryPageList(DeviceCommandsBo bo, PageQuery pageQuery);

    /**
     * 查询设备指令列表
     */
    List<DeviceCommandsVo> queryList(DeviceCommandsBo bo);

    /**
     * 新增设备指令
     */
    Boolean insertByBo(DeviceCommandsBo bo);

    /**
     * 修改设备指令
     */
    Boolean updateByBo(DeviceCommandsBo bo);

    /**
     * 校验并批量删除设备指令信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    List<DeviceCommands> freeDeviceList(Map<String, Object> map);

    Boolean updateJYJCommand(DeviceCommandsBo deviceCommandsBo);

    Boolean updateBZJCommand(DeviceCommandsBo deviceCommandsBo);

    Boolean handleEnd(Long BZJId,String JYJId);
}
