package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.DecUserReceiveAddress;
import com.ruoyi.dec.domain.vo.DecUserReceiveAddressVo;
import com.ruoyi.dec.domain.bo.DecUserReceiveAddressBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 用户收货地址Service接口
 *
 * @author ruoyi
 * @date 2024-10-08
 */
public interface IDecUserReceiveAddressService {

    /**
     * 查询用户收货地址
     */
    DecUserReceiveAddressVo queryById(Long id);

    /**
     * 查询用户收货地址列表
     */
    TableDataInfo<DecUserReceiveAddressVo> queryPageList(DecUserReceiveAddressBo bo, PageQuery pageQuery);

    /**
     * 查询用户收货地址列表
     */
    List<DecUserReceiveAddressVo> queryList(DecUserReceiveAddressBo bo);

    /**
     * 新增用户收货地址
     */
    Boolean insertByBo(DecUserReceiveAddressBo bo);

    /**
     * 修改用户收货地址
     */
    Boolean updateByBo(DecUserReceiveAddressBo bo);

    /**
     * 校验并批量删除用户收货地址信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);

    Boolean updateByListBo(List<DecUserReceiveAddressBo> bo,String deliveryMethod,String shipper);
}
