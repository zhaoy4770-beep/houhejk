package com.ruoyi.dec.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 处方流程状态视图对象 dec_prescription_status
 *
 * @author ruoyi
 * @date 2024-10-15
 */
@Data
@ExcelIgnoreUnannotated
public class DecPrescriptionStatusVo implements Serializable {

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
     * 医院名称
     */
    @ExcelProperty(value = "医院名称")
    private String hospitalName;

    /**
     * 医院名称
     */
    @ExcelProperty(value = "医院编码")
    private String hospitalCode;

    /**
     * 当前状态编码
     */
    @ExcelProperty(value = "当前状态编码")
    private String currentStatusCode;

    /**
     * 当前状态名称
     */
    @ExcelProperty(value = "当前状态名称")
    private String currentStatusName;

    /**
     * 处方详情id
     */
    @ExcelProperty(value = "处方详情id")
    private Long prescriptionDetailId;

    /**
     * 更新者
     */
    @ExcelProperty(value = "更新者")
    private String updateBy;

    /**
     * 更新时间
     */
    @ExcelProperty(value = "更新时间")
    private Date updateTime;


    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 创建人
     */
    @ExcelProperty(value = "创建人")
    private String createBy;

    /**
     * 工作量
     * */
    private String totalRecordCount;

    /**
     * 名称
     */
    private String name;

    /**
     * 图片路径
     * */
    private String imagePath;
}
