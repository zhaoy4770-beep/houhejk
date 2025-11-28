package com.ruoyi.dec.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 处方列视图对象 dec_prescription
 *
 * @author ruoyi
 * @date 2024-10-08
 */
@Data
@ExcelIgnoreUnannotated
public class DecPrescriptionVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 处方号
     */
    @ExcelProperty(value = "处方号")
    private String prescriptionNo;

    /**
     * 医院
     */
    @ExcelProperty(value = "医院")
    private String receiveHospital;

    /**
     * 数据来源
     */
    @ExcelProperty(value = "数据来源")
    private String receiveSource;

    /**
     * 状态	未处理、已处理、异常
     */
    @ExcelProperty(value = "状态	未处理、已处理、异常")
    private String receiveStatus;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 原始数据集1
     */
    @ExcelProperty(value = "原始数据集1	")
    private Map<String,Object> receiveData1;

    /**
     * 原始数据集2
     */
    @ExcelProperty(value = "原始数据集2")
    private List<Map<String,Object>> receiveData2;

    /**
     * 原始数据集3
     */
    @ExcelProperty(value = "原始数据集3")
    private Map<String,Object> receiveData3;


}
