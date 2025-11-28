package com.ruoyi.dec.mapper;

import com.ruoyi.dec.domain.DecPrintRecord;
import com.ruoyi.dec.domain.vo.DecPrintRecordVo;
import com.ruoyi.common.core.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 打印记录Mapper接口
 *
 * @author ruoyi
 * @date 2024-10-30
 */
public interface DecPrintRecordMapper extends BaseMapperPlus<DecPrintRecordMapper, DecPrintRecord, DecPrintRecordVo> {


    @MapKey("prescriptionNo")
    List<Map<String, Object>> selectBatchPrintCounts(@Param("prescriptionNos") Set<String> prescriptionNos);
}
