package com.ruoyi.dec.data.service;

import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;

public interface PeopleHospitalHL7Service {
    /**
     * 将数据写入到人民医院HIS
     * @param bo
     * @param b
     * @return
     */
    Boolean writeStatusToRMHIS(DecPrescriptionDetailBo bo, Boolean b);

}
