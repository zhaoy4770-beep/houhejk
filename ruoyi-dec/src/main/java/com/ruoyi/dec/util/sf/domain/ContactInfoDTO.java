package com.ruoyi.dec.util.sf.domain;

import lombok.Data;

/**
 * 联系人信息
 *
 * @author zhangqian
 * @date 2022/9/16
 */
@Data
public class ContactInfoDTO {

    /**
     * 地址类型：
     * 1，寄件方信息
     * 2，到件方信息
     */
    private Integer contactType;
    /**
     * 如果收寄双方联系方式都有传则会进行电话黑名单防骚扰校验，以及高峰管控校验
     * 非必填
     */
    private String tel;
    /**
     * 所在省级行政区名称，必须是标准的省级行政区名称如：北京、广东省、广西壮族自治区等；此字段影响原寄地代码识别，建议尽可能传该字段的值。
     */
    private String province;
    /**
     * 所在地级行政区名称，必须是标准的城市称谓 如：北京市、深圳市、大理白族自治州等；此字段影响原寄地代码识别，建议尽可能传该字段的值。
     */
    private String city;
    /**
     * 所在县/区级行政区名称，必须是标准的县/区称谓，如：福田区，南涧彝族自治县、准格尔旗等。
     * 非必填
     */
    private String county;
    /**
     * 详细地址，若province/city字段的值不传，此字段必须包含省市信息，避免影响原寄地代码识别，如：广东省深圳市福田区新洲十一街万基商务大厦10楼；若需要生成电子运单，则为必填。
     */
    private String address;

}
