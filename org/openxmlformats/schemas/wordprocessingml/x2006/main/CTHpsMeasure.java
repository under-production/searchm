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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHpsMeasure;
import org.w3c.dom.Node;

public interface CTHpsMeasure
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTHpsMeasure.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cthpsmeasure3795type");

    public BigInteger getVal();

    public STHpsMeasure xgetVal();

    public void setVal(BigInteger var1);

    public void xsetVal(STHpsMeasure var1);

    public static final class Factory {
        public static CTHpsMeasure newInstance() {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTHpsMeasure newInstance(XmlOptions xmlOptions) {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTHpsMeasure parse(String string) throws XmlException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTHpsMeasure parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTHpsMeasure parse(File file) throws XmlException, IOException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTHpsMeasure parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTHpsMeasure parse(URL uRL) throws XmlException, IOException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTHpsMeasure parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTHpsMeasure parse(InputStream inputStream) throws XmlException, IOException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTHpsMeasure parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTHpsMeasure parse(Reader reader) throws XmlException, IOException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTHpsMeasure parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTHpsMeasure parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTHpsMeasure parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTHpsMeasure parse(Node node) throws XmlException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTHpsMeasure parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTHpsMeasure parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTHpsMeasure parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTHpsMeasure)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

