/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigInteger;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedHpsMeasure;
import org.w3c.dom.Node;

public interface CTSignedHpsMeasure
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSignedHpsMeasure.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctsignedhpsmeasure3099type");

    public BigInteger getVal();

    public STSignedHpsMeasure xgetVal();

    public void setVal(BigInteger var1);

    public void xsetVal(STSignedHpsMeasure var1);

    public static final class Factory {
        public static CTSignedHpsMeasure newInstance() {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSignedHpsMeasure newInstance(XmlOptions xmlOptions) {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSignedHpsMeasure parse(String string) throws XmlException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSignedHpsMeasure parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSignedHpsMeasure parse(File file) throws XmlException, IOException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSignedHpsMeasure parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSignedHpsMeasure parse(URL uRL) throws XmlException, IOException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSignedHpsMeasure parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSignedHpsMeasure parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSignedHpsMeasure parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSignedHpsMeasure parse(Reader reader) throws XmlException, IOException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSignedHpsMeasure parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSignedHpsMeasure parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSignedHpsMeasure parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSignedHpsMeasure parse(Node node) throws XmlException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSignedHpsMeasure parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSignedHpsMeasure parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSignedHpsMeasure parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSignedHpsMeasure)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
        }

        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, type, null);
        }

        public static XMLInputStream newValidatingXMLInputStream(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return XmlBeans.getContextTypeLoader().newValidatingXMLInputStream(xMLInputStream, type, xmlOptions);
        }

        private Factory() {
        }
    }
}

