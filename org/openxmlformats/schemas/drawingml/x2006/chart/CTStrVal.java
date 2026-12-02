/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.chart;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.chart.STXstring;
import org.w3c.dom.Node;

public interface CTStrVal
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTStrVal.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctstrval86cctype");

    public String getV();

    public STXstring xgetV();

    public void setV(String var1);

    public void xsetV(STXstring var1);

    public long getIdx();

    public XmlUnsignedInt xgetIdx();

    public void setIdx(long var1);

    public void xsetIdx(XmlUnsignedInt var1);

    public static final class Factory {
        public static CTStrVal newInstance() {
            return (CTStrVal)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTStrVal newInstance(XmlOptions xmlOptions) {
            return (CTStrVal)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTStrVal parse(String string) throws XmlException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTStrVal parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTStrVal parse(File file) throws XmlException, IOException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTStrVal parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTStrVal parse(URL uRL) throws XmlException, IOException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTStrVal parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTStrVal parse(InputStream inputStream) throws XmlException, IOException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTStrVal parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTStrVal parse(Reader reader) throws XmlException, IOException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTStrVal parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTStrVal parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTStrVal parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTStrVal parse(Node node) throws XmlException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTStrVal parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTStrVal parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTStrVal parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTStrVal)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

