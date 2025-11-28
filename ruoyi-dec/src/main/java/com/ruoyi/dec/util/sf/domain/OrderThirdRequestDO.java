package com.ruoyi.dec.util.sf.domain;


import java.util.List;

public class OrderThirdRequestDO {
    private String version;
    private Long timestamp;
    private List<OrderThirdDO> orderThirds;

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

    public List<OrderThirdDO> getOrderThirds() {
        return orderThirds;
    }

    public void setOrderThirds(List<OrderThirdDO> orderThirds) {
        this.orderThirds = orderThirds;
    }

    @Override
    public String toString() {
        return "OrderThirdRequestDO{" +
                "version='" + version + '\'' +
                ", timestamp=" + timestamp +
                ", orderThirds=" + orderThirds +
                '}';
    }
}
