package com.ruoyi.dec.util.sf.domain.exchange;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

/**
 * @author justin.wu
 * @date 2021/5/2 0:11
 * @desc
 */
@Data
public class CargoDO {
    // "货物名称")
    private String name;
    // "数量")
    private String count;
    // "单位")
    private String unit;
    // "重量")
    private String weight;
    // "价格")
    private String amount;
    // "单位")
    private String remark;

    // 数量默认为1
    public String getCount() {
        if (StringUtils.isBlank(count)) {
            return "1";
        }
        return count;
    }

    public Integer depositumNos() {
        if (StringUtils.isBlank(count)) {
            return 1;
        }
        Integer theCount = Integer.parseInt(count);
        if (theCount < 1) {
            return 1;
        }
        return theCount;
    }
}
