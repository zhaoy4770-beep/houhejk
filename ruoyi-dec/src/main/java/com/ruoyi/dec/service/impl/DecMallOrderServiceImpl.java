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
import com.ruoyi.dec.domain.bo.DecMallOrderBo;
import com.ruoyi.dec.domain.vo.DecMallOrderVo;
import com.ruoyi.dec.domain.DecMallOrder;
import com.ruoyi.dec.mapper.DecMallOrderMapper;
import com.ruoyi.dec.service.IDecMallOrderService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 配送订单Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-22
 */
@RequiredArgsConstructor
@Service
public class DecMallOrderServiceImpl implements IDecMallOrderService {

    private final DecMallOrderMapper baseMapper;

    /**
     * 查询配送订单
     */
    @Override
    public DecMallOrderVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询配送订单列表
     */
    @Override
    public TableDataInfo<DecMallOrderVo> queryPageList(DecMallOrderBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecMallOrder> lqw = buildQueryWrapper(bo);
        Page<DecMallOrderVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询配送订单列表
     */
    @Override
    public List<DecMallOrderVo> queryList(DecMallOrderBo bo) {
        LambdaQueryWrapper<DecMallOrder> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecMallOrder> buildQueryWrapper(DecMallOrderBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecMallOrder> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getUserId() != null, DecMallOrder::getUserId, bo.getUserId());
        lqw.eq(StringUtils.isNotBlank(bo.getPrescriptionNo()), DecMallOrder::getPrescriptionNo, bo.getPrescriptionNo());
        lqw.eq(StringUtils.isNotBlank(bo.getMedicalRecordNo()), DecMallOrder::getMedicalRecordNo, bo.getMedicalRecordNo());
        lqw.like(StringUtils.isNotBlank(bo.getHospitalName()), DecMallOrder::getHospitalName, bo.getHospitalName());
        lqw.like(StringUtils.isNotBlank(bo.getPatientName()), DecMallOrder::getPatientName, bo.getPatientName());
        lqw.eq(bo.getPatientAge() != null, DecMallOrder::getPatientAge, bo.getPatientAge());
        lqw.eq(StringUtils.isNotBlank(bo.getPatientSex()), DecMallOrder::getPatientSex, bo.getPatientSex());
        lqw.like(StringUtils.isNotBlank(bo.getDoctorName()), DecMallOrder::getDoctorName, bo.getDoctorName());
        lqw.like(StringUtils.isNotBlank(bo.getDeptName()), DecMallOrder::getDeptName, bo.getDeptName());
        lqw.eq(bo.getPairs() != null, DecMallOrder::getPairs, bo.getPairs());
        lqw.eq(StringUtils.isNotBlank(bo.getProcessType()), DecMallOrder::getProcessType, bo.getProcessType());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderSn()), DecMallOrder::getOrderSn, bo.getOrderSn());
        lqw.eq(bo.getTotalAmount() != null, DecMallOrder::getTotalAmount, bo.getTotalAmount());
        lqw.eq(bo.getPayAmount() != null, DecMallOrder::getPayAmount, bo.getPayAmount());
        lqw.eq(bo.getFreightAmount() != null, DecMallOrder::getFreightAmount, bo.getFreightAmount());
        lqw.eq(bo.getPayType() != null, DecMallOrder::getPayType, bo.getPayType());
        lqw.eq(bo.getSourceType() != null, DecMallOrder::getSourceType, bo.getSourceType());
        lqw.eq(bo.getStatus() != null, DecMallOrder::getStatus, bo.getStatus());
        lqw.eq(bo.getOrderType() != null, DecMallOrder::getOrderType, bo.getOrderType());
        lqw.eq(StringUtils.isNotBlank(bo.getDeliveryCompany()), DecMallOrder::getDeliveryCompany, bo.getDeliveryCompany());
        lqw.eq(StringUtils.isNotBlank(bo.getDeliverySn()), DecMallOrder::getDeliverySn, bo.getDeliverySn());
        lqw.eq(bo.getAutoConfirmDay() != null, DecMallOrder::getAutoConfirmDay, bo.getAutoConfirmDay());
        lqw.eq(bo.getBillType() != null, DecMallOrder::getBillType, bo.getBillType());
        lqw.eq(StringUtils.isNotBlank(bo.getBillHeader()), DecMallOrder::getBillHeader, bo.getBillHeader());
        lqw.eq(StringUtils.isNotBlank(bo.getBillContent()), DecMallOrder::getBillContent, bo.getBillContent());
        lqw.eq(StringUtils.isNotBlank(bo.getBillReceiverPhone()), DecMallOrder::getBillReceiverPhone, bo.getBillReceiverPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getBillReceiverEmail()), DecMallOrder::getBillReceiverEmail, bo.getBillReceiverEmail());
        lqw.like(StringUtils.isNotBlank(bo.getReceiverName()), DecMallOrder::getReceiverName, bo.getReceiverName());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverPhone()), DecMallOrder::getReceiverPhone, bo.getReceiverPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverPostCode()), DecMallOrder::getReceiverPostCode, bo.getReceiverPostCode());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverProvince()), DecMallOrder::getReceiverProvince, bo.getReceiverProvince());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverCity()), DecMallOrder::getReceiverCity, bo.getReceiverCity());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverRegion()), DecMallOrder::getReceiverRegion, bo.getReceiverRegion());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverDetailAddress()), DecMallOrder::getReceiverDetailAddress, bo.getReceiverDetailAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), DecMallOrder::getNote, bo.getNote());
        lqw.eq(bo.getConfirmStatus() != null, DecMallOrder::getConfirmStatus, bo.getConfirmStatus());
        lqw.eq(bo.getDeleteStatus() != null, DecMallOrder::getDeleteStatus, bo.getDeleteStatus());
        lqw.eq(bo.getRealDelivery() != null, DecMallOrder::getRealDelivery, bo.getRealDelivery());
        lqw.eq(bo.getDeliveryTime() != null, DecMallOrder::getDeliveryTime, bo.getDeliveryTime());
        lqw.eq(bo.getReceiveTime() != null, DecMallOrder::getReceiveTime, bo.getReceiveTime());
        lqw.eq(bo.getCommentTime() != null, DecMallOrder::getCommentTime, bo.getCommentTime());
        lqw.eq(StringUtils.isNotBlank(bo.getOpenid()), DecMallOrder::getOpenid, bo.getOpenid());
        lqw.eq(StringUtils.isNotBlank(bo.getYuliu1()), DecMallOrder::getYuliu1, bo.getYuliu1());
        lqw.eq(StringUtils.isNotBlank(bo.getYuliu2()), DecMallOrder::getYuliu2, bo.getYuliu2());
        lqw.eq(StringUtils.isNotBlank(bo.getYuliu3()), DecMallOrder::getYuliu3, bo.getYuliu3());
        return lqw;
    }

    /**
     * 新增配送订单
     */
    @Override
    public Boolean insertByBo(DecMallOrderBo bo) {
        DecMallOrder add = BeanUtil.toBean(bo, DecMallOrder.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改配送订单
     */
    @Override
    public Boolean updateByBo(DecMallOrderBo bo) {
        DecMallOrder update = BeanUtil.toBean(bo, DecMallOrder.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecMallOrder entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除配送订单
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
