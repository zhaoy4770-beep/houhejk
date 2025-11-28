package com.ruoyi.dec.service;

import com.ruoyi.dec.domain.SmsNotifications;
import com.ruoyi.dec.domain.vo.SmsNotificationsVo;
import com.ruoyi.dec.domain.bo.SmsNotificationsBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 短信通知Service接口
 *
 * @author ruoyi
 * @date 2024-10-09
 */
public interface ISmsNotificationsService {

    /**
     * 查询短信通知
     */
    SmsNotificationsVo queryById(Long id);

    /**
     * 查询短信通知列表
     */
    TableDataInfo<SmsNotificationsVo> queryPageList(SmsNotificationsBo bo, PageQuery pageQuery);

    /**
     * 查询短信通知列表
     */
    List<SmsNotificationsVo> queryList(SmsNotificationsBo bo);

    /**
     * 新增短信通知
     */
    Boolean insertByBo(SmsNotificationsBo bo);

    /**
     * 修改短信通知
     */
    Boolean updateByBo(SmsNotificationsBo bo);

    /**
     * 校验并批量删除短信通知信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
