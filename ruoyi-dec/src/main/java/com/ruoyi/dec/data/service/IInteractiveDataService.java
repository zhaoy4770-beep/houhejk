package com.ruoyi.dec.data.service;

import com.ruoyi.dec.data.domain.InventoryInfoVo;
import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;

import java.util.List;
import java.util.Map;

public interface IInteractiveDataService {

    /**
     * 接收三方处方数据
     * @param data
     * @return
     */
    Boolean receiveData(Map<String, Object> data);

    /**
     * 获取药品信息
     * @return
     */
    List<InventoryInfoVo> getDrugInventory();


    Boolean refundFlag(Map<String, Object> data);


    List<Map<String, Object>>  checkInventory(   List<String>  cole);


    /**
     * 发药状态回写HIS
     */
    Boolean writeStatusToHIS(DecPrescriptionDetailBo bo);


    String refundFlagRM(String xmlBody);

    Boolean updateInfo(Map<String, Object> data);

    List<Map<String, Object>> checkCompatibility(List<Map<String, String>> drugNames);
}
