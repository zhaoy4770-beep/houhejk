package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

/**
 * Class Description
 *
 * @author zhangqian
 * @date 2022/5/11
 */
@Data
public class TcProductDetailDTO {

    /**
     * 	string(64)	空	是	物品名称
     */
    private String productName;
    /**
     * 	int(11)	0	否	物品ID
     */
    private Integer productId;
    /**
     * 	int(11)	0	是	物品数量
     */
    private Integer productNum;
    /**
     * 	int(11)	0	否	物品价格
     */
    private Integer productPrice;
    /**
     * 	string(64)	空	否	物品单位
     */
    private String productUnit;
    /**
     * 	string(256)	空	否	备注
     */
    private String productRemark;
    /**
     * 	string(1024)	空	否	详情
     */
    private String itemDetail;

}
