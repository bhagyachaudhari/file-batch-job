package com.example.batch;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamReader;
import javax.xml.transform.stax.StAXSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.InputStream;

public class XmlValidator {
    private final Schema schema;

    public XmlValidator(InputStream xsdStream) throws Exception {
        SchemaFactory sf = SchemaFactory.newInstance(javax.xml.XMLConstants.W3C_XML_SCHEMA_NS_URI);
        this.schema = sf.newSchema(new javax.xml.transform.stream.StreamSource(xsdStream));
    }

    public void validate(InputStream xmlStream) throws Exception {
        XMLInputFactory factory = XMLInputFactory.newFactory();
        XMLStreamReader reader = factory.createXMLStreamReader(xmlStream);
        StAXSource source = new StAXSource(reader);

        Validator v = schema.newValidator();
        v.validate(source);
        reader.close();
    }
}
