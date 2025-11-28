package com.ruoyi.dec.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 打印记录视图对象 dec_print_record
 *
 * @author ruoyi
 * @date 2024-10-30
 */
@Data
@ExcelIgnoreUnannotated
public class DecPrintRecordVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 唯一id
     */
    @ExcelProperty(value = "唯一id")
    private Long id;

    /**
     * 打印编号
     */
    @ExcelProperty(value = "打印编号")
    private String code;

    /**
     * 处方号
     */
    @ExcelProperty(value = "处方号")
    private String prescriptionNo;

    /**
     * 打印人员名称
     */
    @ExcelProperty(value = "打印人员名称")
    private String printUser;

    /**
     * 打印人员唯一id
     */
    @ExcelProperty(value = "打印人员唯一id")
    private Long printUserId;

    /**
     * 配送单
     */
    @ExcelProperty(value = "配送单")
    private String peisongd;

    /**
     * 上传状态
     */
    @ExcelProperty(value = "上传状态")
    private String status;

    /**
     * 上传人
     */
    @ExcelProperty(value = "上传人")
    private String shangchuanBy;

    /**
     * 上传时间
     */
    @ExcelProperty(value = "上传时间")
    private Date shangchuanTime;


}
