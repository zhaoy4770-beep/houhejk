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
import com.ruoyi.dec.domain.bo.DevResponseDataBo;
import com.ruoyi.dec.domain.vo.DevResponseDataVo;
import com.ruoyi.dec.domain.DevResponseData;
import com.ruoyi.dec.mapper.DevResponseDataMapper;
import com.ruoyi.dec.service.IDevResponseDataService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 邮政接口返回参数Service业务层处理
 *
 * @author ruoyi
 * @date 2025-03-22
 */
@RequiredArgsConstructor
@Service
public class DevResponseDataServiceImpl implements IDevResponseDataService {

    private final DevResponseDataMapper baseMapper;

    /**
     * 查询邮政接口返回参数
     */
    @Override
    public DevResponseDataVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询邮政接口返回参数列表
     */
    @Override
    public TableDataInfo<DevResponseDataVo> queryPageList(DevResponseDataBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DevResponseData> lqw = buildQueryWrapper(bo);
        Page<DevResponseDataVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询邮政接口返回参数列表
     */
    @Override
    public List<DevResponseDataVo> queryList(DevResponseDataBo bo) {
        LambdaQueryWrapper<DevResponseData> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DevResponseData> buildQueryWrapper(DevResponseDataBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DevResponseData> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getSerialNo()), DevResponseData::getSerialNo, bo.getSerialNo());
        lqw.eq(StringUtils.isNotBlank(bo.getRetCode()), DevResponseData::getRetCode, bo.getRetCode());
        lqw.eq(StringUtils.isNotBlank(bo.getRetMsg()), DevResponseData::getRetMsg, bo.getRetMsg());
        lqw.eq(StringUtils.isNotBlank(bo.getRetBody()), DevResponseData::getRetBody, bo.getRetBody());
        lqw.eq(bo.getRetDate() != null, DevResponseData::getRetDate, bo.getRetDate());
        lqw.eq(bo.getSuccess() != null, DevResponseData::getSuccess, bo.getSuccess());
        lqw.eq(StringUtils.isNotBlank(bo.getWaybillNo()), DevResponseData::getWaybillNo, bo.getWaybillNo());
        lqw.eq(StringUtils.isNotBlank(bo.getInnerOrderNo()), DevResponseData::getInnerOrderNo, bo.getInnerOrderNo());
        lqw.eq(bo.getAddressId() != null, DevResponseData::getAddressId, bo.getAddressId());
        lqw.eq(StringUtils.isNotBlank(bo.getOrdercode()), DevResponseData::getOrdercode, bo.getOrdercode());
        lqw.eq(StringUtils.isNotBlank(bo.getShippingstatus()), DevResponseData::getShippingstatus, bo.getShippingstatus());
        return lqw;
    }

    /**
     * 新增邮政接口返回参数
     */
    @Override
    public Boolean insertByBo(DevResponseDataBo bo) {
        DevResponseData add = BeanUtil.toBean(bo, DevResponseData.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改邮政接口返回参数
     */
    @Override
    public Boolean updateByBo(DevResponseDataBo bo) {
        DevResponseData update = BeanUtil.toBean(bo, DevResponseData.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DevResponseData entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除邮政接口返回参数
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
