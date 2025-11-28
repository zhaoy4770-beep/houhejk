package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

/**
 * 同城急送收货人信息
 *
 * @author zhangqian
 * @date 2022/5/11
 */
@Data
public class TcReceiveDTO {
    /**
     * 是	用户姓名string（64）
     */
    private String userName;
    /**
     * 是	用户电话string（64）
     */
    private String userPhone;
    /**
     * 是	用户地址string（255）
     */
    private String userAddress;
    /**
     * 是	用户经度string（32）
     */
    private String userLng;
    /**
     * 是	用户纬度string（32）
     */
    private String userLat;
    /**
     * 否	发单城市	用来校验是否跨城；请填写城市的中文名称，如北京市、深圳市string（32）
     */
    private String cityName;
}
