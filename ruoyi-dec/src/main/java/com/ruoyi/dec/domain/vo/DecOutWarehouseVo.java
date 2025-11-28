package com.ruoyi.dec.domain.vo;

import java.math.BigDecimal;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 出库信息视图对象 dec_out_warehouse
 *
 * @author ruoyi
 * @date 2024-10-29
 */
@Data
@ExcelIgnoreUnannotated
public class DecOutWarehouseVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 助记码
     */
    @ExcelProperty(value = "助记码")
    private String pinyin;

    /**
     * 药品编码
     */
    @ExcelProperty(value = "药品编码")
    private String drugCode;

    /**
     * 药品名称
     */
    @ExcelProperty(value = "药品名称")
    private String drugName;

    /**
     * 药品规格
     */
    @ExcelProperty(value = "药品规格")
    private String drugSpecifications;

    /**
     * 药品单位
     */
    @ExcelProperty(value = "药品单位")
    private String drugUnit;

    /**
     * 零售单价
     */
    @ExcelProperty(value = "零售单价")
    private BigDecimal drugSellingPrice;

    /**
     * 成本单价
     */
    @ExcelProperty(value = "成本单价")
    private BigDecimal drugSechengPrice;

    /**
     * 药品数量
     */
    @ExcelProperty(value = "药品数量")
    private BigDecimal drugAmount;

    /**
     * 出库类型（处方出库、非处方出库）
     */
    @ExcelProperty(value = "出库类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "处方出库、非处方出库")
    private String outboundType;
    /**
     * 出库说明
     */
    @ExcelProperty(value = "出库说明")
    private String outboundRemark;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 仓库类型
     */
    @ExcelProperty(value = "仓库类型", converter = ExcelDictConvert.class)
    private String warehouseType;

    /**
     * 出库类型
     * */
    private String outType;

    /**
     * 退药状态  0正常退药 ， 1退药补库存
     * */
    private String backType;

    /**
     * 医院编码
     * */
    private String hospitalCode;

}
