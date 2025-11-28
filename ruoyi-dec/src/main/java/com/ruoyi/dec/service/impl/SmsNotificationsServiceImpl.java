package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.SmsNotificationsBo;
import com.ruoyi.dec.domain.vo.SmsNotificationsVo;
import com.ruoyi.dec.domain.SmsNotifications;
import com.ruoyi.dec.mapper.SmsNotificationsMapper;
import com.ruoyi.dec.service.ISmsNotificationsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 短信通知Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-09
 */
@RequiredArgsConstructor
@Service
public class SmsNotificationsServiceImpl implements ISmsNotificationsService {

    private final SmsNotificationsMapper baseMapper;

    /**
     * 查询短信通知
     */
    @Override
    public SmsNotificationsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询短信通知列表
     */
    @Override
    public TableDataInfo<SmsNotificationsVo> queryPageList(SmsNotificationsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsNotifications> lqw = buildQueryWrapper(bo);
        Page<SmsNotificationsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询短信通知列表
     */
    @Override
    public List<SmsNotificationsVo> queryList(SmsNotificationsBo bo) {
        LambdaQueryWrapper<SmsNotifications> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsNotifications> buildQueryWrapper(SmsNotificationsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsNotifications> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getUserName()), SmsNotifications::getUserName, bo.getUserName());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderNumber()), SmsNotifications::getOrderNumber, bo.getOrderNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getPhoneNumber()), SmsNotifications::getPhoneNumber, bo.getPhoneNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getMessage()), SmsNotifications::getMessage, bo.getMessage());
        lqw.eq(bo.getSentAt() != null, SmsNotifications::getSentAt, bo.getSentAt());
        lqw.eq(StringUtils.isNotBlank(bo.getMessageType()), SmsNotifications::getMessageType, bo.getMessageType());
        return lqw;
    }

    /**
     * 新增短信通知
     */
    @Override
    public Boolean insertByBo(SmsNotificationsBo bo) {
        SmsNotifications add = BeanUtil.toBean(bo, SmsNotifications.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改短信通知
     */
    @Override
    public Boolean updateByBo(SmsNotificationsBo bo) {
        SmsNotifications update = BeanUtil.toBean(bo, SmsNotifications.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsNotifications entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除短信通知
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
