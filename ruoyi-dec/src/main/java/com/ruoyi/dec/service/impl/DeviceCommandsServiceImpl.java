package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.map.MapUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.common.utils.redis.RedisUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DeviceCommandsBo;
import com.ruoyi.dec.domain.vo.DeviceCommandsVo;
import com.ruoyi.dec.domain.DeviceCommands;
import com.ruoyi.dec.mapper.DeviceCommandsMapper;
import com.ruoyi.dec.service.IDeviceCommandsService;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 设备指令Service业务层处理
 *
 * @author ruoyi
 * @date 2025-03-17
 */
@RequiredArgsConstructor
@Service
public class DeviceCommandsServiceImpl implements IDeviceCommandsService {

    private final DeviceCommandsMapper baseMapper;

    /**
     * 查询设备指令
     */
    @Override
    public DeviceCommandsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询设备指令列表
     */
    @Override
    public TableDataInfo<DeviceCommandsVo> queryPageList(DeviceCommandsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DeviceCommands> lqw = buildQueryWrapper(bo);
        Page<DeviceCommandsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询设备指令列表
     */
    @Override
    public List<DeviceCommandsVo> queryList(DeviceCommandsBo bo) {
        LambdaQueryWrapper<DeviceCommands> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DeviceCommands> buildQueryWrapper(DeviceCommandsBo bo) {
        Map<String, Object> params =  bo.getParams();
        LambdaQueryWrapper<DeviceCommands> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getDevice()), DeviceCommands::getDevice, bo.getDevice());
        lqw.like(StringUtils.isNotBlank(bo.getName()), DeviceCommands::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getIp()), DeviceCommands::getIp, bo.getIp());
        lqw.eq(StringUtils.isNotBlank(bo.getCommand()), DeviceCommands::getCommand, bo.getCommand());
        lqw.eq(bo.getP1Temp() != null, DeviceCommands::getP1Temp, bo.getP1Temp());
        lqw.eq(bo.getP1Time() != null, DeviceCommands::getP1Time, bo.getP1Time());
        lqw.eq(bo.getP2Temp() != null, DeviceCommands::getP2Temp, bo.getP2Temp());
        lqw.eq(bo.getP2Time() != null, DeviceCommands::getP2Time, bo.getP2Time());
        lqw.eq(bo.getP3Temp() != null, DeviceCommands::getP3Temp, bo.getP3Temp());
        lqw.eq(bo.getP3Time() != null, DeviceCommands::getP3Time, bo.getP3Time());
        lqw.eq(bo.getPackPacket() != null, DeviceCommands::getPackPacket, bo.getPackPacket());
        lqw.eq(bo.getPackVolume() != null, DeviceCommands::getPackVolume, bo.getPackVolume());
        lqw.eq(bo.getMakeTime() != null, DeviceCommands::getMakeTime, bo.getMakeTime());
        lqw.eq(StringUtils.isNotBlank(bo.getPrescriptionNo()), DeviceCommands::getPrescriptionNo, bo.getPrescriptionNo());
        return lqw;
    }

    /**
     * 新增设备指令
     */
    @Override
    public Boolean insertByBo(DeviceCommandsBo bo) {
        DeviceCommands add = BeanUtil.toBean(bo, DeviceCommands.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改设备指令
     */
    @Override
    public Boolean updateByBo(DeviceCommandsBo bo) {
        bo.setMakeTime(new Date());
        DeviceCommands update = BeanUtil.toBean(bo, DeviceCommands.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DeviceCommands entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除设备指令
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }


    @Override
    public List<DeviceCommands> freeDeviceList(Map<String, Object> map) {
        System.err.println("==========="+map.toString());
        String type = MapUtil.getStr(map, "deviceType");
        List<DeviceCommands> deviceCommands = baseMapper.selectList();
        if (deviceCommands == null && deviceCommands.size() == 0) {
            throw new RuntimeException("煎药设备表数据为空，请联系管理员维护煎药设备!");
        }
        List<DeviceCommands> freeDeviceList = new ArrayList<>();
        if (type.equals("JYJ")){
            freeDeviceList = deviceCommands.stream().filter(deviceCommand -> deviceCommand.getName().startsWith(type) && StringUtils.isBlank(deviceCommand.getPrescriptionNo())).collect(Collectors.toList());
        }else if (type.equals("BZJ")){
            String deviceId = MapUtil.getStr(map, "deviceId");
            if (StringUtils.isBlank(deviceId)){
                throw new RuntimeException("请输入正确的煎药机设备ID!");
            }
            //获取redis缓存
            Map<String, Object> sysDict = RedisUtils.getCacheMap("sys_dict");
            List<SysDictData> deviceCompares = MapUtil.get(sysDict, "device_compare", List.class);
            SysDictData sysDictData = deviceCompares.stream().filter(deviceCompare -> deviceCompare.getDictLabel().equals(deviceId)).findFirst().orElse(null);
            if (sysDictData == null){
                throw new RuntimeException("请维护device_compare设备字典!");
            }
            freeDeviceList = deviceCommands.stream().filter(deviceCommand -> deviceCommand.getName().startsWith(type) && StringUtils.isBlank(deviceCommand.getPrescriptionNo()) && deviceCommand.getId().toString().equals(sysDictData.getDictValue())).collect(Collectors.toList());
        } else {
            throw new RuntimeException("请输入正确的设备类型!");
        }
        System.err.println("++++++++++"+freeDeviceList.toString());
        return freeDeviceList;
    }

    @Override
    public Boolean updateJYJCommand(DeviceCommandsBo deviceCommandsBo) {
        Boolean b1= false;
        Boolean b2= false;
        Boolean b3= false;
        DeviceCommands update = BeanUtil.toBean(deviceCommandsBo, DeviceCommands.class);
        if (update.getP1Temp() == null && update.getP1Time() == null){
            b1 = true;
        }
        if (update.getP2Temp() == null && update.getP2Time() == null){
            b2 = true;
        }
        if (update.getP3Temp() == null && update.getP3Time() == null){
            b3 = true;
        }
        if (b1 && b2 && b3){
            throw new SecurityException("请务必输入一组温度或时间!");
        }
        validEntityBeforeSave(update);
        LambdaUpdateWrapper<DeviceCommands> lqw2 = Wrappers.lambdaUpdate();
        lqw2.eq(DeviceCommands::getId, update.getId());
        lqw2.set(DeviceCommands::getMakeTime, DateUtil.offsetSecond(new Date(), 10));
        lqw2.set(DeviceCommands::getCommand, update.getCommand());
        lqw2.set(DeviceCommands::getP1Temp, update.getP1Temp());
        lqw2.set(DeviceCommands::getP1Time, update.getP1Time());
        lqw2.set(DeviceCommands::getP2Temp, update.getP2Temp());
        lqw2.set(DeviceCommands::getP2Time, update.getP2Time());
        lqw2.set(DeviceCommands::getP3Temp, update.getP3Temp());
        lqw2.set(DeviceCommands::getP3Time, update.getP3Time());
        lqw2.set(DeviceCommands::getPrescriptionId, update.getPrescriptionId());
        lqw2.set(DeviceCommands::getPrescriptionNo, update.getPrescriptionNo());
        return baseMapper.update(lqw2) > 0;
    }

    @Override
    public Boolean updateBZJCommand(DeviceCommandsBo deviceCommandsBo) {
        Boolean b1= false;
        DeviceCommands update = BeanUtil.toBean(deviceCommandsBo, DeviceCommands.class);
        if (update.getPackPacket() == null || update.getPackVolume() == null){
            b1 = true;
        }
        if (b1){
            throw new SecurityException("请输入包装数据!");
        }
        update.setMakeTime(DateUtil.offsetSecond(new Date(), 10));
        return baseMapper.updateById(update) > 0;
    }

    @Override
    public Boolean handleEnd(Long BZJId,String JYJId) {
        LambdaUpdateWrapper<DeviceCommands> lqw = Wrappers.lambdaUpdate();
        lqw.eq(DeviceCommands::getId, BZJId);
        lqw.set(DeviceCommands::getPrescriptionId, null);
        lqw.set(DeviceCommands::getPrescriptionNo, null);
        LambdaUpdateWrapper<DeviceCommands> lqw2 = Wrappers.lambdaUpdate();
        lqw2.eq(DeviceCommands::getId, JYJId);
        lqw2.set(DeviceCommands::getPrescriptionId, null);
        lqw2.set(DeviceCommands::getPrescriptionNo, null);
        return baseMapper.update(lqw) > 0 && baseMapper.update(lqw2) > 0;
    }
}
