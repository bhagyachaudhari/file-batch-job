package com.example.batch;

import com.example.batch.model.Order;
import jakarta.xml.bind.JAXBContext;
import org.springframework.batch.item.ItemProcessor;

import javax.xml.transform.*;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.*;

public class XmlToJsonProcessor implements ItemProcessor<Order, String> {
    private final Templates xsltTemplate;

    public XmlToJsonProcessor(Templates xsltTemplate) {
        this.xsltTemplate = xsltTemplate;
    }

    @Override
    public String process(Order order) throws Exception {
        // Marshal Order back to XML (JAXB), validate, then apply XSLT
        StringWriter xml = new StringWriter();
        JAXBContext ctx = JAXBContext.newInstance(Order.class);
        ctx.createMarshaller().marshal(order, xml);

        // validate
        try (InputStream xsd = getClass().getResourceAsStream("/schema.xsd")) {
            new XmlValidator(xsd).validate(
                    new ByteArrayInputStream(xml.toString().getBytes())
            );
        }

        // transform
        StringWriter jsonWriter = new StringWriter();
        Transformer transformer = xsltTemplate.newTransformer();
        transformer.transform(new StreamSource(new StringReader(xml.toString())),
                new StreamResult(jsonWriter));

        return jsonWriter.toString();
    }
}

