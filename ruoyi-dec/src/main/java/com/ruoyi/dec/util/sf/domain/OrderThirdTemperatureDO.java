package com.ruoyi.dec.util.sf.domain;


import java.util.List;

/**
 * 温度查询do类
 *
 * @author zhangqian
 * @date 2020/7/13
 */
public class OrderThirdTemperatureDO {
    /**
     * 版本号
     */
    private String version;
    /**
     * 时间戳
     */
    private Long timestamp;
    /**
     * 业务订单号list
     */
    private List<String> expressList;

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public List<String> getExpressList() {
        return expressList;
    }

    public void setExpressList(List<String> expressList) {
        this.expressList = expressList;
    }

    @Override
    public String toString() {
        return "OrderThirdTemperatureDO{" +
                "version='" + version + '\'' +
                ", timestamp=" + timestamp +
                ", expressList=" + expressList +
                '}';
    }
}
