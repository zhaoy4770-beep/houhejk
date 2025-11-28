/*
package com.ruoyi.test;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.helper.LoginHelper;
import com.ruoyi.common.utils.StringUtils;
import jdk.internal.org.xml.sax.InputSource;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.w3c.dom.Document;

import javax.xml.namespace.NamespaceContext;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.*;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.*;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

*/
/**
 * 单元测试案例
 *
 * @author Lion Li
 *//*

@Slf4j
@SpringBootTest // 此注解只能在 springboot 主包下使用 需包含 main 方法与 yml 配置文件
@DisplayName("单元测试案例")
public class DemoUnitTest {

    @Autowired
    private RuoYiConfig ruoYiConfig;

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
    private static final String SOAP_ENVELOPE2 =
        "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n"+
            "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\n"
            + "   <soap:Body>\n"
            + "      <s0:HIPMessageServer xmlns=\"http://goodwillcis.com\">\n"
            + "         <s0:Message><![CDATA[%s]]></s0:Message>\n"
            + "      </s0:HIPMessageServer>\n"
            + "   </soap:Body>\n"
            + "</soap:Envelope>";

    @DisplayName("测试 @SpringBootTest @Test @DisplayName 注解")
    @Test
    public void testTest() throws Exception {
        //        String xml = "上述完整的HL7 V3 XML内容";
        //读取本地文件 C:\Users\11615\Desktop\Test\POOR_IN200901UV.xml
//        String xml = FileUtil.readString("src/main/resources/static/POOR_IN200901UV.xml", StandardCharsets.UTF_8);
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

        // 1. 构建DOM文档
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));

        // 2. 创建XPath处理器（带命名空间处理）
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

*/
/*        // 可封装字段映射关系进行批量处理
        Map<String, String> fieldMapping = new HashMap<>();
        fieldMapping.put(" 患者ID", "//*[local-name()='item'][@root='2.16.156.10011.0.2.2']/@extension");
        fieldMapping.forEach((k,v)  -> setValue(xpath, doc, v, getValueFromDB(k)));*//*


        // 3. 数据赋值逻辑
        // 消息头部分
        setValue(xpath, doc, "//*[local-name()='id'][@root='2.16.156.10011.0']/@extension", "GUID_"+"id123123");
//        setValue(xpath, doc, "//ns:id/@extension", "GUID_123456789");
//        setValue(xpath, doc, "/POOR_IN200901UV/id/@extension", "GUID_123456789");
        //消息创建时间
        setValue(xpath, doc, "//*[local-name()='creationTime']/@value", DateUtil.format(new Date(), "yyyyMMddHHmmss"));
        //发送者ID
        setValue(xpath, doc, "//*[local-name()='item'][@root='2.16.156.10011.0.1.2']/@extension", "@123");
        //患者信息
//        setValue(xpath, doc, "//*[local-name()='item'][@root='1.2.156.112606.1.2.1.2']/@extension", "");
        setValue(xpath, doc, "//*[local-name()='item'][@root='2.16.156.10011.0.2.2']/@extension", "123456");

        // 操作人信息-->发药人
        setValue(xpath, doc, "//*[local-name()='time']/*[local-name()='any']/@value", DateUtil.format(new Date(), "yyyyMMdd"));
        setValue(xpath, doc, "//*[local-name()='assignedEntity']/*[local-name()='id']/*[local-name()='item']/@extension", "admin1");
        setValue(xpath, doc, "//*[local-name()='assignedPerson']/*[local-name()='name']//*[local-name()='part']/@value", "测试用户");

        // 执行科室
        setValue(xpath, doc, "//*[local-name()='serviceProviderOrganization']/*[local-name()='id']/*[local-name()='item']/@extension", "code123");
        setValue(xpath, doc, "//*[local-name()='serviceProviderOrganization']/*[local-name()='name']//*[local-name()='part']/@value", "测试科室");

        // 医嘱信息
        // 医嘱ID-->处方号
        setValue(xpath, doc, "//*[local-name()='observationRequest']/*[local-name()='id']/*[local-name()='item'][1]/@extension", "NO123");
        // 申请单号-->处方类型	0:住院、1:门诊
        setValue(xpath,doc, "//*[local-name()='observationRequest']/*[local-name()='id']/*[local-name()='item'][2]/@extension", "测试处方类型");


        // 医嘱执行状态名称-->处方状态名称
        setValue(xpath,doc, "//*[local-name()='processStep']/*[local-name()='code']/*[local-name()='displayName']/@value", "测试状态名称");

*/
/*        setTranslationValue(xpath, doc, "计划执行时间", "2025-03-13 19:00:00");
        setTranslationValue(xpath, doc, "核对护士ID", "NURSE_001");
        setTranslationValue(xpath, doc, "执行护士姓名", "李护士");
        setTranslationValue(xpath, doc, "医嘱名称", "阿司匹林肠溶片");
        setTranslationValue(xpath, doc, "总剂量", "100");
        setTranslationValue(xpath, doc, "剂量单位", "mg");*//*


        // 4. 输出修改后的XML
        System.out.println(documentToString(doc));
        String soapRequest = String.format(SOAP_ENVELOPE,  documentToString(doc));
        log.info(soapRequest);
    }


    @Test
    public void test2() throws Exception {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n" +
            "<SOAP-ENV:Envelope xmlns:SOAP-ENV='http://schemas.xmlsoap.org/soap/envelope/' xmlns:xsi='http://www.w3.org/2001/XMLSchema-instance' xmlns:s='http://www.w3.org/2001/XMLSchema'>\n" +
            "    <SOAP-ENV:Body>\n" +
            "        <HIPMessageServerResponse xmlns=\"http://goodwillcis.com\">\n" +
            "            <HIPMessageServerResult>\n" +
            "                <![CDATA[<MCCI_IN000002UV01><id extension=\"2B17F789-B9D9-4247-AC54-A27D13BEE991\"/><creationTime value=\"20250321095416\"/><acknowledgement typeCode=\"AA\"><targetMessage><id extension=\"@GUID_id123456 \"/></targetMessage><acknowledgementDetail><text>集成平台成功接收JH0401医嘱执行状态信息更新服务事件</text></acknowledgementDetail></acknowledgement></MCCI_IN000002UV01>]]>\n" +
            "</HIPMessageServerResult>\n" +
            "</HIPMessageServerResponse>\n" +
            "</SOAP-ENV:Body>\n" +
            "</SOAP-ENV:Envelope>";

        String xml2 = "<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n" +
            "<SOAP-ENV:Envelope xmlns:SOAP-ENV='http://schemas.xmlsoap.org/soap/envelope/' xmlns:xsi='http://www.w3.org/2001/XMLSchema-instance' xmlns:s='http://www.w3.org/2001/XMLSchema'>\n" +
            "    <SOAP-ENV:Body>\n" +
            "        <HIPMessageServerResponse xmlns=\"http://goodwillcis.com\">\n" +
            "            <HIPMessageServerResult>\n" +
            "                <![CDATA[<MCCI_IN000002UV01><id extension=\"EE354FE6-6D62-4534-BBEA-94B9549971CC\"/><creationTime value=\"20250321095823\"/><acknowledgement><acknowledgementDetail><text>平台接收的JH0401医嘱执行状态信息更新服务事件的消息内容不能转化为XML，请核对！</text></acknowledgementDetail></acknowledgement></MCCI_IN000002UV01>]]>\n" +
            "    </HIPMessageServerResult>\n" +
            "</HIPMessageServerResponse>\n" +
            "</SOAP-ENV:Body>\n" +
            "</SOAP-ENV:Envelope>";
//        String value = getValue( xml, "//*[local-name()='HIPMessageServerResult']");
        System.out.println(parseSoapResponse(xml2, false));
    }


    // 通用设置值方法
    private static void setValue(XPath xpath, Document doc, String expr, String value) throws XPathExpressionException {
        XPathExpression compExpr = xpath.compile(expr);
        Node node = (Node) compExpr.evaluate(doc,  XPathConstants.NODE);
        if (node != null) {
            node.setNodeValue(value);
        }
    }

    // 处理translation节点的特殊设置
    private static void setTranslationValue(XPath xpath, Document doc, String flavorId, String value) throws Exception {
        String expr = String.format("//*[local-name()='translation'][@flavorId='%s']/text()",  flavorId);
        Node node = (Node) xpath.compile(expr).evaluate(doc,  XPathConstants.NODE);
        if (node != null) {
            node.setNodeValue(value);
        }
    }

    // 将Document对象转换为格式化的XML字符串
    private static String documentToString(Document doc) throws Exception {
        try {
            // 创建带缩进的转换器
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();

            // 设置输出格式参数
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");// 强制UTF-8编码
            transformer.setOutputProperty(OutputKeys.INDENT,  "yes");  // 启用缩进
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount",  "4"); // 4空格缩进
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION,  "yes"); // 禁用<?xml>声明

            // 构建输出对象
            StringWriter writer = new StringWriter();
            StreamResult result = new StreamResult(writer);
            DOMSource source = new DOMSource(doc);

            // 执行转换
            transformer.transform(source, result);

            // 处理缩进异常（IBM JDK兼容方案）
            String formattedXml = writer.toString()
                .replaceAll("\n\\s+\n", "\n")  // 清理空行缩进
                .replaceAll("(?m)^\\s+$", ""); // 清理纯空白行

            return formattedXml;
        } catch (Exception e) {
            throw new RuntimeException("XML转换失败: " + e.getMessage(), e);
        }
    }


    */
/**
     * 通用XML节点取值方法（支持元素内容、属性值、CDATA等场景）
     * @param xpath 预配置命名空间的XPath对象
     * @param doc XML文档对象
     * @param expr XPath定位表达式
     * @return 节点值（未找到返回null，多节点返回首个匹配值）
     *//*

    @SneakyThrows
    public static String getValue(String xml, String expr) {
        Boolean handleFlag = false;
        if (StringUtils.isBlank(xml)) return null;
        if (StringUtils.isBlank(expr)) return null;

        // 1. 构建DOM文档
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        XPath newXPath = XPathFactory.newInstance().newXPath();

        // 预编译提升性能（2025年JVM优化后编译耗时可忽略）
        XPathExpression compiledExpr = newXPath.compile(expr);

        // 支持多种返回类型（节点集、单节点、原子值）
        Object result = compiledExpr.evaluate(doc,  XPathConstants.NODESET);



        if (result instanceof NodeList) {
            NodeList nodes = (NodeList) result;
            if (nodes.getLength()  == 0) return null;
            // 智能类型识别（优先属性值>文本内容）
            Node firstNode = nodes.item(0);
            String cdataContent = firstNode.getTextContent().trim();

*/
/*            switch (firstNode.getNodeType()){
                case Node.ATTRIBUTE_NODE:
                case Node.CDATA_SECTION_NODE:
                    cdataContent =  firstNode.getNodeValue();
                case Node.ELEMENT_NODE:
                    cdataContent =  firstNode.getTextContent().trim();
                default:
                    return null;
            }*//*


            // 解析CDATA中的XML内容
            Document innerDoc = builder.parse(new ByteArrayInputStream(cdataContent.getBytes(StandardCharsets.UTF_8)));
            String flag = (String)newXPath.compile("//*[local-name()='acknowledgement']/@typeCode").evaluate(innerDoc, XPathConstants.STRING);
            if (StringUtils.isNotBlank(flag)){
                log.info("成功标志,{}", flag);
            }else{
                log.info("失败标志");
            }

            String text = (String)newXPath.compile("//*[local-name()='acknowledgementDetail']/*[local-name()='text']").evaluate(innerDoc, XPathConstants.STRING);
            log.info("提示内容,{}", text);


*/
/*            Element root = innerDoc.getDocumentElement(); // 根元素通常是MCCI_IN000002UV01

            // 解析acknowledgement节点
            NodeList ackNodes = root.getElementsByTagName("acknowledgement");
            if (ackNodes.getLength() == 0) {
                return "未找到acknowledgement节点";
            }
            Element ackElement = (Element) ackNodes.item(0);
            String typeCode = ackElement.getAttribute("typeCode"); // 可能为空

            // 解析text内容
            String message = "";
            NodeList textNodes = ackElement.getElementsByTagName("text");
            if (textNodes.getLength() > 0) {
                message = textNodes.item(0).getTextContent();
            }

            // 根据typeCode判断结果
            if ("AA".equals(typeCode)) {
                return String.format("成功: %s", message);
            } else {
                return String.format("失败: %s", message);
            }*//*

        }
        // 处理直接返回字符串的情况（如count()函数）
        else if (result instanceof String) {
            return (String) result;
        }

        return null;
    }




    */
/**
     * 解析SOAP响应，提取HIPMessageServerResult节点的值并判断成功标志
     * @param xml
     * @return
     *//*

    @SneakyThrows
    private Boolean parseSoapResponse(String xml,Boolean b) {
        //使用XPath解析XML
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
            XPath xpath = XPathFactory.newInstance().newXPath();
            XPathExpression expr = xpath.compile("//*[local-name()='HIPMessageServerResult']");
            // 支持多种返回类型（节点集、单节点、原子值）
            Object result = expr.evaluate(doc, XPathConstants.NODESET);
            if (result instanceof NodeList) {
                NodeList nodes = (NodeList) result;
                if (nodes.getLength() == 0) return null;
                // 智能类型识别（优先属性值>文本内容）
                Node firstNode = nodes.item(0);
                String cdataContent = firstNode.getTextContent().trim();
                // 解析CDATA中的XML内容
                Document innerDoc = builder.parse(new ByteArrayInputStream(cdataContent.getBytes(StandardCharsets.UTF_8)));
                String flag = (String)xpath.compile("//*[local-name()='acknowledgement']/@typeCode").evaluate(innerDoc, XPathConstants.STRING);
                String text = (String)xpath.compile("//*[local-name()='acknowledgementDetail']/*[local-name()='text']").evaluate(innerDoc, XPathConstants.STRING);
                if (StringUtils.isNotBlank(flag) && "AA".equals(flag)){
                    b = true;
                    log.info("发送成功标志:{},内容:{}", flag, text);
                }else{
                    b = false;
                    log.info("发送失败标志:{},内容:{}", flag, text);
                }
            }
        } catch (Exception e) {
            log.error("解析人民医院处方状态回写接口响应数据报错:{}", e);
            e.printStackTrace();
        }
        return b;
    }



    @Disabled
    @DisplayName("测试 @Disabled 注解")
    @Test
    public void testDisabled() {
        System.out.println(ruoYiConfig);
    }

    @Timeout(value = 2L, unit = TimeUnit.SECONDS)
    @DisplayName("测试 @Timeout 注解")
    @Test
    public void testTimeout() throws InterruptedException {
        Thread.sleep(3000);
        System.out.println(ruoYiConfig);
    }


    @DisplayName("测试 @RepeatedTest 注解")
    @RepeatedTest(3)
    public void testRepeatedTest() {
        System.out.println(666);
    }

    @BeforeAll
    public static void testBeforeAll() {
        System.out.println("@BeforeAll ==================");
    }

    @BeforeEach
    public void testBeforeEach() {
        System.out.println("@BeforeEach ==================");
    }

    @AfterEach
    public void testAfterEach() {
        System.out.println("@AfterEach ==================");
    }

    @AfterAll
    public static void testAfterAll() {
        System.out.println("@AfterAll ==================");
    }

}
*/
