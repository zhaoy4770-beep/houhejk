package com.ruoyi.dec.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.ruoyi.dec.domain.vo.DecPrescriptionOutboundVo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.ruoyi.dec.domain.bo.DecPrescriptionStatusBo;
import com.ruoyi.dec.domain.vo.DecPrescriptionStatusVo;
import com.ruoyi.dec.domain.DecPrescriptionStatus;
import com.ruoyi.dec.mapper.DecPrescriptionStatusMapper;
import com.ruoyi.dec.service.IDecPrescriptionStatusService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 处方流程状态Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-15
 */
@RequiredArgsConstructor
@Service
public class DecPrescriptionStatusServiceImpl implements IDecPrescriptionStatusService {

    private final DecPrescriptionStatusMapper baseMapper;

    @Value("${file.path}")
    private String filePath;

    /**
     * 查询处方流程状态
     */
    @Override
    public DecPrescriptionStatusVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 查询处方流程状态列表
     */
    @Override
    public TableDataInfo<DecPrescriptionStatusVo> queryPageList(DecPrescriptionStatusBo bo, PageQuery pageQuery,String type) {
        LambdaQueryWrapper<DecPrescriptionStatus> lqw = buildQueryWrapper(bo);
        //type 1 需要添加的条件
        if ("1".equals(type)){
            lqw.orderByDesc(DecPrescriptionStatus::getId);
        }
        //type 2 需要添加的条件
        if ("2".equals(type)){
            lqw.orderByAsc(DecPrescriptionStatus::getId);
        }
        Page<DecPrescriptionStatusVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        result.getRecords().forEach(x->{
            if(StringUtils.isNotEmpty(x.getImagePath())){
                x.setImagePath(filePath+x.getImagePath());
            }
        });
        return TableDataInfo.build(result);
    }

    /**
     * 查询处方流程状态列表
     */
    @Override
    public List<DecPrescriptionStatusVo> queryList(DecPrescriptionStatusBo bo) {
        LambdaQueryWrapper<DecPrescriptionStatus> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<DecPrescriptionStatus> buildQueryWrapper(DecPrescriptionStatusBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<DecPrescriptionStatus> lqw = Wrappers.lambdaQuery();
        lqw.eq(StringUtils.isNotBlank(bo.getPrescriptionNo()), DecPrescriptionStatus::getPrescriptionNo, bo.getPrescriptionNo());
        lqw.like(StringUtils.isNotBlank(bo.getHospitalName()), DecPrescriptionStatus::getHospitalName, bo.getHospitalName());
        lqw.eq(StringUtils.isNotBlank(bo.getCurrentStatusCode()), DecPrescriptionStatus::getCurrentStatusCode, bo.getCurrentStatusCode());
        lqw.like(StringUtils.isNotBlank(bo.getCurrentStatusName()), DecPrescriptionStatus::getCurrentStatusName, bo.getCurrentStatusName());
        lqw.eq(bo.getPrescriptionDetailId() != null, DecPrescriptionStatus::getPrescriptionDetailId, bo.getPrescriptionDetailId());
        return lqw;
    }

    /**
     * 新增处方流程状态
     */
    @Override
    public Boolean insertByBo(DecPrescriptionStatusBo bo) {
        DecPrescriptionStatus add = BeanUtil.toBean(bo, DecPrescriptionStatus.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改处方流程状态
     */
    @Override
    public Boolean updateByBo(DecPrescriptionStatusBo bo) {
        DecPrescriptionStatus update = BeanUtil.toBean(bo, DecPrescriptionStatus.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(DecPrescriptionStatus entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除处方流程状态
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }

    /**
     * 根据标识处理状态
     */
    @Override
    public void handleStatus(DecPrescriptionStatus decPrescriptionStatus) {

    }

    @Override
    public TableDataInfo<DecPrescriptionStatusVo> getWorkloadList(DecPrescriptionStatusBo bo, PageQuery pageQuery) {
        // 参数校验
        if (pageQuery == null || pageQuery.getPageSize() == null || pageQuery.getPageNum() == null) {
            throw new ServiceException("分页参数不能为空");
        }

        // 设置分页参数
        Map<String, Object> params = new HashMap<>();
        params.put("pageSize", pageQuery.getPageSize());
        params.put("pageNum", (pageQuery.getPageNum()-1)*pageQuery.getPageSize());
        params.put("orderByColumn", StringUtils.toUnderScoreCase(pageQuery.getOrderByColumn()));
        params.put("isAsc", pageQuery.getIsAsc());

        bo.setParams(params);
        try {
            // 获取分页数据
            List<DecPrescriptionStatusVo> pageData = baseMapper.getWorkloadList(bo);

            // 获取总数（重置分页参数为null）
            bo.setParams(null);
            List<DecPrescriptionStatusVo> totalData = baseMapper.getWorkloadList(bo);
            long totalCount = totalData.size();

            // 构建分页结果
            IPage page = new Page(pageQuery.getPageNum(), pageQuery.getPageSize(), totalCount);
            page.setRecords(pageData);

            return TableDataInfo.build(page);
        } finally {
            // 确保清理params参数，避免影响后续操作
            bo.setParams(null);
        }
    }

    @Override
    public TableDataInfo<DecPrescriptionStatusVo> getChildrenList(DecPrescriptionStatusBo bo, PageQuery pageQuery) {
        // 参数校验
        if (pageQuery == null || pageQuery.getPageSize() == null || pageQuery.getPageNum() == null) {
            throw new ServiceException("分页参数不能为空");
        }

        // 设置分页参数
        Map<String, Object> params = new HashMap<>();
        params.put("pageSize", pageQuery.getPageSize());
        params.put("pageNum", (pageQuery.getPageNum()-1)*pageQuery.getPageSize());
        params.put("orderByColumn", StringUtils.toUnderScoreCase(pageQuery.getOrderByColumn()));
        params.put("isAsc", pageQuery.getIsAsc());

        bo.setParams(params);
        try {
            // 获取分页数据
            List<DecPrescriptionStatusVo> pageData = baseMapper.getChildrenList(bo);

            // 获取总数（重置分页参数为null）
            bo.setParams(null);
            List<DecPrescriptionStatusVo> totalData = baseMapper.getChildrenList(bo);
            long totalCount = totalData.size();

            // 构建分页结果
            IPage page = new Page(pageQuery.getPageNum(), pageQuery.getPageSize(), totalCount);
            page.setRecords(pageData);

            return TableDataInfo.build(page);
        } finally {
            // 确保清理params参数，避免影响后续操作
            bo.setParams(null);
        }
    }
}
