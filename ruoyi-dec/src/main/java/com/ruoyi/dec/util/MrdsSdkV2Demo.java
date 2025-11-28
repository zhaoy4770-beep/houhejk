package com.ruoyi.dec.util;

import com.alibaba.fastjson.JSONObject;
import com.ruoyi.dec.domain.bo.DecUserReceiveAddressBo;
import com.ruoyi.dec.domain.vo.DecUserReceiveAddressVo;
import com.ruoyi.dec.util.sf.client.MrdsClientV2;
import com.ruoyi.dec.util.sf.common.ConstantV2;
import com.ruoyi.dec.util.sf.domain.ContactInfoDTO;
import com.ruoyi.dec.util.sf.domain.PreOrderDTO;
import com.ruoyi.dec.util.sf.domain.QuerySfWaybillDo;
import com.ruoyi.dec.util.sf.domain.Resp;
import com.ruoyi.dec.util.sf.domain.v2.CreateOrderDTO;
import com.ruoyi.dec.util.sf.domain.v2.QueryFreightDTO;
import org.apache.commons.lang3.RandomUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * for example
 *
 * @author zhangqian
 * @date 2020/9/11
 */
public class MrdsSdkV2Demo {

    private static final Logger logger = LoggerFactory.getLogger(MrdsSdkV2Demo.class);

    /**
     * HOSPITAL_CODE：医院编码；
     * SECRET_KEY ： 密钥；
     * MRDS_HOST： 演示环境的请求地址
     */
    public static final String HOSPITAL_CODE = "YSYY002";
    public static final String SECRET_KEY = "AAAABBBBCCCCDDDD";
    public static final String MRDS_HOST = "http://mrds-admin-ci.sit.sf-express.com:45478/api";


    /**
     * HOSPITAL_CODE：医院编码；
     * SECRET_KEY ： 密钥；
     * MRDS_HOST： 生产环境的请求地址
     */
//      public static final String HOSPITAL_CODE = "BJ1TF48S";
//      public static final String SECRET_KEY = "1HUZ2WSXCD85T45F";
//      public static final String MRDS_HOST = "https://mrds.sf-laas.com/api";


    public static MrdsClientV2 mrdsClient = new MrdsClientV2(MRDS_HOST, HOSPITAL_CODE, SECRET_KEY);

    /*预发货*/
    public static Resp preOrder(DecUserReceiveAddressVo vo) {
        PreOrderDTO preOrderDTO = new PreOrderDTO();
        preOrderDTO.setExpressTypeId("1");
        preOrderDTO.setMonthlyCard("9999999999");

        List<ContactInfoDTO> contactInfoDTOList = new ArrayList<>();
        ContactInfoDTO contactInfoDTO1 = new ContactInfoDTO();
        contactInfoDTO1.setContactType(1);
        contactInfoDTO1.setTel("17562793638");
        contactInfoDTO1.setProvince("山东省");
        contactInfoDTO1.setCity("济宁市");
        contactInfoDTO1.setCounty("金乡县");
        contactInfoDTO1.setAddress("金峰东路117号金乡县人民医院智慧中药房");

        ContactInfoDTO contactInfoDTO2 = new ContactInfoDTO();
        contactInfoDTO2.setContactType(2);
        contactInfoDTO2.setTel(vo.getPhoneNumber());
        contactInfoDTO2.setProvince(vo.getProvince());
        contactInfoDTO2.setCity(vo.getCity());
        contactInfoDTO2.setCounty(vo.getRegion());
        contactInfoDTO2.setAddress(vo.getDetailAddress());

        contactInfoDTOList.add(contactInfoDTO1);
        contactInfoDTOList.add(contactInfoDTO2);

        preOrderDTO.setContactInfoList(contactInfoDTOList);

        String url = MRDS_HOST + ConstantV2.URI_PRE_ORDER;
        Resp resp = mrdsClient.requestMrdsServer(url, preOrderDTO);
        logger.info("createOrder result:{}", JSONObject.toJSONString(resp));
        return resp;
    }

    public static void queryFreight() {
        QueryFreightDTO queryFreightDTO = new QueryFreightDTO();
        queryFreightDTO.setExpressType("1");
        queryFreightDTO.setParcelWeighs("1");
        queryFreightDTO.setSrcProvince("广东省");
        queryFreightDTO.setSrcCity("深圳市");
        queryFreightDTO.setSrcDistrict("南山区");
        queryFreightDTO.setSrcAddress("粤海街道创智大厦B座30楼");

        queryFreightDTO.setDestProvince("湖北省");
        queryFreightDTO.setDestCity("武汉市");
        queryFreightDTO.setDestDistrict("洪山区");
        queryFreightDTO.setDestAddress("光谷创业街66号海达创新广场12楼");


        String url = MRDS_HOST + ConstantV2.URI_FREIGHT_QUERY;
        Resp resp = mrdsClient.requestMrdsServer(url, queryFreightDTO);
        logger.info("createOrder result:{}", JSONObject.toJSONString(resp));
    }

    // 下单
    public static Resp createOrder(DecUserReceiveAddressBo bo) {
        CreateOrderDTO createOrderDTO = new CreateOrderDTO();

        long aa = RandomUtils.nextLong();

        // 客户订单号
        createOrderDTO.setMerchantOrderNo("testV2-" + aa);
        // 快递类型
        createOrderDTO.setExpressType("1");
        // 支付方式 1 寄付 2到付 3寄付转第三方
        createOrderDTO.setPayMethod(1);
        // 月结卡号
        createOrderDTO.setMonthlyCard("9999999999");
        // 是否下call 0:不下call 1:下call
        createOrderDTO.setCallFlag("1");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        sdf.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        String formattedDate = sdf.format(new Date());
        // 预约小哥上门时间
        createOrderDTO.setSendStartTime(formattedDate);
        // 预留运单号
//        createOrderDTO.setMailNo("Sf12093809123");

        // 声明价值 总价
        createOrderDTO.setStatementValue(bo.getTotalAmount().multiply(new BigDecimal(100)).longValue());

        // 保价类型
        createOrderDTO.setInsureType("IN02");

        // 包裹数，一个包裹对应一个运单号；若包裹数大于1，则返回一个母运单号和N-1个子运单号
        createOrderDTO.setPackagesNo(1);

        // 产品Code,病案寄递:MEDICAL_CHART,中药寄递:CHINESE_HERBAL,其他:OTHER
        createOrderDTO.setProductCode("CHINESE_HERBAL");

        // 是否需要交接,0-不需要，1-需要
        createOrderDTO.setNeedHandover(0);

        // 备注
//        createOrderDTO.setRemark("中药处方");

        // 附加数据
//        createOrderDTO.setAttach("运单附加数据测试");

        // 患者信息
        CreateOrderDTO.PatientInfoDTO patientInfo = new CreateOrderDTO.PatientInfoDTO();
        createOrderDTO.setPatientInfo(patientInfo);
        patientInfo.setPatientName(bo.getName());
        patientInfo.setPatientPhone(bo.getPhoneNumber());
//        patientInfo.setPatientIdentityCardNo("身份证号码");
        patientInfo.setPrescriptionNos(bo.getPrescriptionNo());
        patientInfo.setTakeMedicineIdentityName("处方号");
        //取药凭证
        patientInfo.setTakeMedicineIdentityValue(bo.getPrescriptionNo());

        // 收寄人信息
        CreateOrderDTO.ContactInfoDTO contactInfo = new CreateOrderDTO.ContactInfoDTO();
        createOrderDTO.setContactInfo(contactInfo);
        // 寄件人
        contactInfo.setSrcName(bo.getHospitalName());
        contactInfo.setSrcPhone("15806679703");
//        contactInfo.setSrcCompany("");
        contactInfo.setSrcProvince("山东省");
        contactInfo.setSrcCity("济宁市");
        contactInfo.setSrcDistrict("金乡县");
        contactInfo.setSrcAddress("金峰东路117号金乡县人民医院智慧中药房");

        //患者信息 todo1
        contactInfo.setDestName(bo.getName());
        contactInfo.setDestPhone(bo.getPhoneNumber());
        contactInfo.setDestProvince(bo.getProvince());
        contactInfo.setDestCity(bo.getCity());
        contactInfo.setDestDistrict(bo.getRegion());
        contactInfo.setDestAddress(bo.getDetailAddress());

        // 托寄物信息
        CreateOrderDTO.CargoDetailDTO cargoDetail = new CreateOrderDTO.CargoDetailDTO();
        createOrderDTO.setCargoDetail(cargoDetail);
        cargoDetail.setParcelWeighs("1.0");
        cargoDetail.setDepositumInfo("汤药");
        cargoDetail.setDepositumNo(bo.getPairs().toString());

        // 微派相关参数
        CreateOrderDTO.WeiPaiParamsDTO weiPaiParams = new CreateOrderDTO.WeiPaiParamsDTO();
        createOrderDTO.setWeiPaiParams(weiPaiParams);
        weiPaiParams.setOrderTaskFlag(0);
        weiPaiParams.setOrderTaskCode("asdhioas");
        weiPaiParams.setVerifyCode("6666");

        // 服务参数
        CreateOrderDTO.ServiceDTO service = new CreateOrderDTO.ServiceDTO();
        createOrderDTO.setService(service);
        service.setSignFlag(false);
        service.setCollectionNo("9999999999");
        service.setCollectionMoney(10L);
        service.setEsignPictureType(13);
        service.setNeedReturnTrackingNumber("1");
        service.setPackIndividuationMoney(100L);

        logger.info("请求入参 ：{}",createOrderDTO);
        String url = MRDS_HOST + ConstantV2.URI_CREATE_ORDER;
        Resp resp = mrdsClient.requestMrdsServer(url, createOrderDTO);
        logger.info("createOrder result:{}", JSONObject.toJSONString(resp));
        return resp;
    }
    /**
     * 查询物流状态
     * */
    public static Resp queryRoutes(DecUserReceiveAddressVo vo){
        QuerySfWaybillDo querySfWaybillDo = new QuerySfWaybillDo();
        querySfWaybillDo.setTrackingType("1");
        querySfWaybillDo.setTrackingNumber(vo.getWaybillNo());
        setLastFourDigits(querySfWaybillDo,vo);
        String url = MRDS_HOST + ConstantV2.URI_QUERY_ROUTES;
        Resp resp = mrdsClient.requestMrdsServer(url, querySfWaybillDo);
        logger.info("createOrder result:{}", JSONObject.toJSONString(resp));
        return resp;
    }

    public static void setLastFourDigits(QuerySfWaybillDo querySfWaybillDo, DecUserReceiveAddressVo vo) {
        if (vo == null || vo.getPhoneNumber() == null) {
            querySfWaybillDo.setPhone("");
            return;
        }

        String phoneNumber = vo.getPhoneNumber().trim();
        if (phoneNumber.length() >= 4) {
            querySfWaybillDo.setPhone(phoneNumber.substring(phoneNumber.length() - 4));
        } else {
            querySfWaybillDo.setPhone(phoneNumber);
        }
    }

    public static void main(String[] args) {
        // 预下单
//        preOrder();
        // 下单
        createOrder(null);
        // 时效运费查询
//        queryFreight();

    }

}
