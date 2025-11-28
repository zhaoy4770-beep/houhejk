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
import com.ruoyi.dec.domain.bo.DecPrintRecordBo;
import com.ruoyi.dec.domain.vo.DecPrintRecordVo;
import com.ruoyi.dec.domain.DecPrintRecord;
import com.ruoyi.dec.mapper.DecPrintRecordMapper;
import com.ruoyi.dec.service.IDecPrintRecordService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 打印记录Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-30
 */
@RequiredArgsConstructor
@Service
public class DecPrintRecordServiceImpl implements IDecPrintRecordService {

    private final DecPrintRecordMapper baseMapper;

    /**
     * 查询打印记录
     */
    @Override
    public DecPrintRecordVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询打印记录列表
     */
    @Override
    public TableDataInfo<DecPrintRecordVo> queryPageList(DecPrintRecordBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<DecPrintRecord> lqw = buildQueryWrapper(bo);
        Page<DecPrintRecordVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询打印记录列表
     */
    @Override
    public List<DecPrintRecordVo> queryList(DecPrintRecordBo bo) {
        LambdaQueryWrapper<DecPrintRecord> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecPrintRecord> buildQueryWrapper(DecPrintRecordBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecPrintRecord> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getCode()), DecPrintRecord::getCode, bo.getCode());
        lqw.eq(StringUtils.isNotBlank(bo.getPrescriptionNo()), DecPrintRecord::getPrescriptionNo, bo.getPrescriptionNo());
        lqw.eq(StringUtils.isNotBlank(bo.getPrintUser()), DecPrintRecord::getPrintUser, bo.getPrintUser());
        lqw.eq(bo.getPrintUserId() != null, DecPrintRecord::getPrintUserId, bo.getPrintUserId());
        return lqw;
    }

    /**
     * 新增打印记录
     */
    @Override
    public Boolean insertByBo(DecPrintRecordBo bo) {
        DecPrintRecord add = BeanUtil.toBean(bo, DecPrintRecord.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改打印记录
     */
    @Override
    public Boolean updateByBo(DecPrintRecordBo bo) {
        DecPrintRecord update = BeanUtil.toBean(bo, DecPrintRecord.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecPrintRecord entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除打印记录
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
