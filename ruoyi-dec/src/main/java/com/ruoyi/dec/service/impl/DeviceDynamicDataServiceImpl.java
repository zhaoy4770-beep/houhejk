package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.bo.DeviceCommandsBo;
import com.ruoyi.dec.domain.vo.DeviceCommandsVo;
import com.ruoyi.dec.service.IDeviceCommandsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DeviceDynamicDataBo;
import com.ruoyi.dec.domain.vo.DeviceDynamicDataVo;
import com.ruoyi.dec.domain.DeviceDynamicData;
import com.ruoyi.dec.mapper.DeviceDynamicDataMapper;
import com.ruoyi.dec.service.IDeviceDynamicDataService;

import javax.validation.constraints.NotBlank;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 设备动态采集Service业务层处理
 *
 * @author ruoyi
 * @date 2025-03-17
 */
@RequiredArgsConstructor
@Service
public class DeviceDynamicDataServiceImpl implements IDeviceDynamicDataService {

    private final DeviceDynamicDataMapper baseMapper;

    private final IDeviceCommandsService iDeviceCommandsService;

    /**
     * 查询设备动态采集
     */
    @Override
    public DeviceDynamicDataVo queryById(String id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询设备动态采集列表
     */
    @Override
    public TableDataInfo<DeviceDynamicDataVo> queryPageList(DeviceDynamicDataBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DeviceDynamicData> lqw = buildQueryWrapper(bo);
        Page<DeviceDynamicDataVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询设备动态采集列表
     */
    @Override
    public List<DeviceDynamicDataVo> queryList(DeviceDynamicDataBo bo) {
        LambdaQueryWrapper<DeviceDynamicData> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DeviceDynamicData> buildQueryWrapper(DeviceDynamicDataBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DeviceDynamicData> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getDevice()), DeviceDynamicData::getDevice, bo.getDevice());
        lqw.eq(StringUtils.isNotBlank(bo.getStatus()), DeviceDynamicData::getStatus, bo.getStatus());
        lqw.eq(bo.getTemp() != null, DeviceDynamicData::getTemp, bo.getTemp());
        lqw.eq(bo.getMakeTime() != null, DeviceDynamicData::getMakeTime, bo.getMakeTime());
        return lqw;
    }

    /**
     * 新增设备动态采集
     */
    @Override
    public Boolean insertByBo(DeviceDynamicDataBo bo) {
        DeviceDynamicData add = BeanUtil.toBean(bo, DeviceDynamicData.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改设备动态采集
     */
    @Override
    public Boolean updateByBo(DeviceDynamicDataBo bo) {
        DeviceDynamicData update = BeanUtil.toBean(bo, DeviceDynamicData.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DeviceDynamicData entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除设备动态采集
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<String> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public Boolean validationPackage(String prescriptionNo,Long device) {
        Boolean flag = false;
        DeviceCommandsVo deviceCommandsVo = iDeviceCommandsService.queryById(device);
        if (deviceCommandsVo == null || !StringUtils.isBlank(deviceCommandsVo.getPrescriptionNo())){
            throw new RuntimeException("处方号："+prescriptionNo+"在设备中未找到对应的设备数据");
        }
        if (!deviceCommandsVo.getName().startsWith("BZJ")){
            throw new RuntimeException("执行的是包装机指令,不能入参煎药机指令!!!");
        }
/*        LambdaQueryWrapper<DeviceDynamicData> lqw = Wrappers.lambdaQuery();
        lqw.eq(DeviceDynamicData::getDevice, String.valueOf(device));
        lqw.orderByDesc(DeviceDynamicData::getMakeTime);
        lqw.last("limit 1");
        DeviceDynamicData deviceDynamicData = baseMapper.selectOne(lqw);
        if (deviceDynamicData == null || !DateUtil.isSameDay(deviceDynamicData.getMakeTime(), new Date())){
            throw new RuntimeException("设备："+deviceCommandsVo.getName()+"未采集到今日数据！该包装设备是否正在运行？");
        }
        if (deviceDynamicData.getStatus().equals("heating")){
            throw new RuntimeException("设备："+deviceCommandsVo.getName()+"正在加热中,不能执行包装指令!");
        }else if (deviceDynamicData.getStatus().equals("free")){
            flag = true;
        }*/

        return true;
    }
}
