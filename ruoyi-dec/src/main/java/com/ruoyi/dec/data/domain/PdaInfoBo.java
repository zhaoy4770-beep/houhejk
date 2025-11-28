package com.ruoyi.dec.data.domain;

import lombok.Data;

@Data
public class PdaInfoBo {
    /**
     * 操作人 张三
     */
    private String name;
    /**
     * 操作人编码
     */
    private String code;
    /**
     * 处方单号
     */
    private String prescriptionNo;
    /**
     * 图片路径
     * */
    private String imagePath;
}
