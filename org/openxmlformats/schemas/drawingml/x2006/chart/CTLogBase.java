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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.chart.STLogBase;
import org.w3c.dom.Node;

public interface CTLogBase
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTLogBase.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctlogbase9191type");

    public double getVal();

    public STLogBase xgetVal();

    public void setVal(double var1);

    public void xsetVal(STLogBase var1);

    public static final class Factory {
        public static CTLogBase newInstance() {
            return (CTLogBase)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTLogBase newInstance(XmlOptions xmlOptions) {
            return (CTLogBase)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTLogBase parse(String string) throws XmlException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTLogBase parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTLogBase parse(File file) throws XmlException, IOException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTLogBase parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTLogBase parse(URL uRL) throws XmlException, IOException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTLogBase parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTLogBase parse(InputStream inputStream) throws XmlException, IOException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTLogBase parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTLogBase parse(Reader reader) throws XmlException, IOException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTLogBase parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTLogBase parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTLogBase parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTLogBase parse(Node node) throws XmlException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTLogBase parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTLogBase parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTLogBase parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTLogBase)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

