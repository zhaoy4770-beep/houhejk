package com.ruoyi.dec.data.service.impl;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.unit.DataUnit;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.service.UserService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.dec.common.constants.ProcessStatus;
import com.ruoyi.dec.data.service.PeopleHospitalHL7Service;
import com.ruoyi.dec.domain.bo.DecPrescriptionDetailBo;
import com.ruoyi.system.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.json.HTTP;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.namespace.NamespaceContext;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Slf4j
@RequiredArgsConstructor
@Service
public class PeopleHospitalHL7ServiceImpl implements PeopleHospitalHL7Service {

    private static final String HL7_NAMESPACE = "urn:hl7-org:v3";
    private static final String XSI_NAMESPACE = "http://www.w3.org/2001/XMLSchema-instance";

    private static final String SOAP_ACTION = "http://goodwillcis.com/JHIPLIB.SOAP.BS.HL7V3Service.HIPMessageServer";
    private static final String SOAP_ENVELOPE =
        "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\"  "
                    + "xmlns:good=\"http://goodwillcis.com\">\n"
            + "   <soapenv:Header/>\n"
            + "   <soapenv:Body>\n"
            + "      <good:HIPMessageServer>\n"
            + "         <Message><![CDATA[%s]]></Message>\n"
            + "      </good:HIPMessageServer>\n"
            + "   </soapenv:Body>\n"
            + "</soapenv:Envelope>";

    public static final int PENDING = 1;
    public static final int CANCELLED = 0;

    private final ISysUserService sysUserService;

    /**
     * 发送数据到rmhis(主入口)
     * @param bo
     * @param b
     * @return
     */
    @Override
    public Boolean writeStatusToRMHIS(DecPrescriptionDetailBo bo, Boolean b) {
        //处理数据
        String xml = handleData(bo);
        //调用集成平台接口发送数据
        return sendData(xml,b);
    }

    /**
     * 调用人民医院集成平台接口发送数据
     * @param xml
     * @param b
     * @return
     */
    private Boolean sendData(String xml, Boolean b) {
        log.info("【处方状态回写人民医院集成平台消息体】:{}",xml);
        String soapRequest = String.format(SOAP_ENVELOPE, xml);
        HttpRequest post = HttpUtil.createPost("http://179.120.121.111:52773/soap/JHIPLIB.SOAP.BS.HL7V3Service.cls?CfgItem=JH0401医嘱执行状态信息更新服务");
        post.header("Content-Type", "text/xml; charset=utf-8");
        post.header("SOAPAction", SOAP_ACTION);
        post.body(soapRequest);
        HttpResponse response = post.execute();
        if (response.isOk()) {
            b = parseSoapResponse(response.body(), b);
        } else {
            throw new ServiceException("处方状态回写人民医院接口请求失败:" + response.getStatus()+ ",请联系管理员检查网络等问题！");
        }
        return b;
    }

    @SneakyThrows
    private Boolean parseSoapResponse(String xml,Boolean b) {
        log.info("【处方状态回写人民医院集成平台响应体】:{}",xml);
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        XPath xpath = XPathFactory.newInstance().newXPath();
        XPathExpression expr = xpath.compile("//*[local-name()='HIPMessageServerResult']");
        Object result = expr.evaluate(doc, XPathConstants.NODESET);
        if (result instanceof NodeList) {
            NodeList nodes = (NodeList) result;
            if (nodes.getLength() == 0) return null;
            Node firstNode = nodes.item(0);
            String cdataContent = firstNode.getTextContent().trim();
            Document innerDoc = builder.parse(new ByteArrayInputStream(cdataContent.getBytes(StandardCharsets.UTF_8)));
            String flag = (String) xpath.compile("//*[local-name()='acknowledgement']/@typeCode").evaluate(innerDoc, XPathConstants.STRING);
            String text = (String) xpath.compile("//*[local-name()='acknowledgementDetail']/*[local-name()='text']").evaluate(innerDoc, XPathConstants.STRING);
            if (StringUtils.isNotBlank(flag) && "AA".equals(flag)) {
                b = true;
                log.info("处方状态回写人民医院成功标志:{},HIS提示内容:{}", flag, text);
            } else if (StringUtils.isNotBlank(text) && text.contains("已有其他用户在执行发药")) {
                log.info("检测到已发药: {}", text);
                b = true;
            } else {
                throw new ServiceException("处方状态回写人民医院失败标志:" + flag + ",HIS提示内容:" + text);
            }
        }
        return b;
    }

    @SneakyThrows
    private String handleData(DecPrescriptionDetailBo bo) {
        InputStream in = getClass().getResourceAsStream("/static/POOR_IN200901UV.xml");
        BufferedReader fileReader = new BufferedReader(new InputStreamReader(in));
        BufferedReader bufferedReader = new BufferedReader(fileReader);
        String line;
        StringBuilder stringBuilder = new StringBuilder();
        while ((line = bufferedReader.readLine()) != null) {
            stringBuilder.append(line);
            stringBuilder.append("\n");
        }
        bufferedReader.close();
        String xml = stringBuilder.toString();

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));

        XPath xpath = XPathFactory.newInstance().newXPath();
        xpath.setNamespaceContext(new  NamespaceContext() {
            public String getNamespaceURI(String prefix) {
                switch (prefix){
                    case "xsi" :
                        return XSI_NAMESPACE;
                    default:
                        return HL7_NAMESPACE;
                }
            }
            public String getPrefix(String namespaceURI) { return null; }
            public java.util.Iterator<String>  getPrefixes(String namespaceURI) { return null; }
        });

        setValue(xpath, doc, "//*[local-name()='id'][@root='2.16.156.10011.0']/@extension", "@"+bo.getId());
        setValue(xpath, doc, "//*[local-name()='creationTime']/@value", DateUtil.format(new Date(), "yyyyMMddHHmmss"));
        setValue(xpath, doc, "//*[local-name()='item'][@root='2.16.156.10011.0.1.2']/@extension", "@8187");
        setValue(xpath, doc, "//*[local-name()='item'][@root='2.16.156.10011.0.2.2']/@extension", bo.getPatientCardId());
        setValue(xpath, doc, "//*[local-name()='time']/*[local-name()='any']/@value", DateUtil.format(new Date(), "yyyyMMdd"));
        setValue(xpath, doc, "//*[local-name()='assignedEntity']/*[local-name()='id']/*[local-name()='item']/@extension", LoginHelper.getUsername());
        setValue(xpath, doc, "//*[local-name()='assignedPerson']/*[local-name()='name']//*[local-name()='part']/@value", sysUserService.selectUserById(LoginHelper.getUserId()).getNickName());
        setValue(xpath, doc, "//*[local-name()='serviceProviderOrganization']/*[local-name()='id']/*[local-name()='item']/@extension", bo.getDeptCode());
        setValue(xpath, doc, "//*[local-name()='serviceProviderOrganization']/*[local-name()='name']//*[local-name()='part']/@value", bo.getDeptName());
        setValue(xpath, doc, "//*[local-name()='observationRequest']/*[local-name()='id']/*[local-name()='item'][1]/@extension", bo.getPrescriptionNo());
        // 之前是传入的部门信息 0住院部  1门诊部 修改后的逻辑 这里传入的是1发药/0退药
        Integer state = PENDING;
        if (ProcessStatus.CANCEL_PHARMACY[1].equals(bo.getCurrentStatusName())) {
            state = CANCELLED;
        }
        setValue(xpath,doc, "//*[local-name()='observationRequest']/*[local-name()='id']/*[local-name()='item'][2]/@extension", String.valueOf(state));
        setValue(xpath,doc, "//*[local-name()='processStep']/*[local-name()='code']/*[local-name()='displayName']/@value", "已发药");
        return documentToString(doc);
    }

    private static void setValue(XPath xpath, Document doc, String expr, String value) throws XPathExpressionException {
        XPathExpression compExpr = xpath.compile(expr);
        Node node = (Node) compExpr.evaluate(doc,  XPathConstants.NODE);
        if (node != null) {
            node.setNodeValue(value);
        }
    }

    private static String documentToString(Document doc) {
        try {
            // 创建带缩进的转换器
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();

            // 设置输出格式参数
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.INDENT,  "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount",  "4");
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION,  "yes");

            // 构建输出对象
            StringWriter writer = new StringWriter();
            StreamResult result = new StreamResult(writer);
            DOMSource source = new DOMSource(doc);

            // 执行转换
            transformer.transform(source, result);

            // 处理缩进异常（IBM JDK兼容方案）
            String formattedXml = writer.toString()
                .replaceAll("\n\\s+\n", "\n")
                .replaceAll("(?m)^\\s+$", "");

            return formattedXml;
        } catch (Exception e) {
            throw new ServiceException("人民医院处方状态回写接口XML转换失败: " +e);
        }
    }
}
