package com.ruoyi.dec.util.sf.domain;


public class OpenApiAddressDO extends BaseAddressDO {

    private Long timestamp;

    private String version;

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override
    public String toString() {
        return "OpenApiAddressDO{" +
                "timestamp=" + timestamp +
                ", version='" + version + '\'' +
                ", srcAddress='" + srcAddress + '\'' +
                ", destAddress='" + destAddress + '\'' +
                '}';
    }
}
