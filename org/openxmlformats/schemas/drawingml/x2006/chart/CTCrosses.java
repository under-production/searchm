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
import org.openxmlformats.schemas.drawingml.x2006.chart.STCrosses;
import org.w3c.dom.Node;

public interface CTCrosses
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTCrosses.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctcrossesbcb8type");

    public STCrosses.Enum getVal();

    public STCrosses xgetVal();

    public void setVal(STCrosses.Enum var1);

    public void xsetVal(STCrosses var1);

    public static final class Factory {
        public static CTCrosses newInstance() {
            return (CTCrosses)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTCrosses newInstance(XmlOptions xmlOptions) {
            return (CTCrosses)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTCrosses parse(String string) throws XmlException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTCrosses parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTCrosses parse(File file) throws XmlException, IOException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTCrosses parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTCrosses parse(URL uRL) throws XmlException, IOException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTCrosses parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTCrosses parse(InputStream inputStream) throws XmlException, IOException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTCrosses parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTCrosses parse(Reader reader) throws XmlException, IOException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTCrosses parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTCrosses parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTCrosses parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTCrosses parse(Node node) throws XmlException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTCrosses parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTCrosses parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTCrosses parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTCrosses)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

