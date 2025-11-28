package com.ruoyi.dec.util;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.UUID;
import com.ruoyi.common.exception.ServiceException;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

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

@Component
public class AckXmlBuilder {

    @SneakyThrows
    public String buildAck(String flag,String requestMsgId, String message) {
        InputStream in = getClass().getResourceAsStream("/static/MCCI_IN000002UV01.xml");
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
        setValue(xpath, doc, "//*[local-name()='id'][@root='2.16.156.10011.0']/@extension", UUID.randomUUID().toString());
        setValue(xpath, doc, "//*[local-name()='creationTime']/@value", DateUtil.format(new Date(), "yyyyMMddHHmmss"));
        setValue(xpath, doc, "//*[local-name()='acknowledgement']/@typeCode", flag);
        setValue(xpath, doc, "//*[local-name()='acknowledgement']/*[local-name()='targetMessage']/*[local-name()='id']/@extension", requestMsgId);
        setValue(xpath, doc, "//*[local-name()='acknowledgement']/*[local-name()='acknowledgementDetail']/text()", message);
        return documentToString(doc);
    }


    private static void setValue(XPath xpath, Document doc, String expr, String value) throws XPathExpressionException {
        XPathExpression compExpr = xpath.compile(expr);
        Node node = (Node) compExpr.evaluate(doc,  XPathConstants.NODE);
        if (node != null) {
            node.setNodeValue(value);
        }
    }

    @SneakyThrows
    private static String documentToString(Document doc) {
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
        }
}
