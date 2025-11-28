package com.ruoyi.dec.util.sf.domain;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.Date;

/**
 * 路由信息
 *
 * @author zhangqian
 * @date 2022/7/8
 */
@Data
public class RouteInfoDTO {
    private String mailno;
    private String acceptAddress;
    private String acceptDate;
    private String remark;
    private String opcode;
    private String acceptTime;
    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    private Date acceptTotaltime;
}
