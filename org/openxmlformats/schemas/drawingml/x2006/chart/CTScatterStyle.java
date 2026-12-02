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
import org.openxmlformats.schemas.drawingml.x2006.chart.STScatterStyle;
import org.w3c.dom.Node;

public interface CTScatterStyle
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTScatterStyle.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctscatterstyle94c9type");

    public STScatterStyle.Enum getVal();

    public STScatterStyle xgetVal();

    public boolean isSetVal();

    public void setVal(STScatterStyle.Enum var1);

    public void xsetVal(STScatterStyle var1);

    public void unsetVal();

    public static final class Factory {
        public static CTScatterStyle newInstance() {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTScatterStyle newInstance(XmlOptions xmlOptions) {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTScatterStyle parse(String string) throws XmlException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTScatterStyle parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTScatterStyle parse(File file) throws XmlException, IOException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTScatterStyle parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTScatterStyle parse(URL uRL) throws XmlException, IOException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTScatterStyle parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTScatterStyle parse(InputStream inputStream) throws XmlException, IOException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTScatterStyle parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTScatterStyle parse(Reader reader) throws XmlException, IOException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTScatterStyle parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTScatterStyle parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTScatterStyle parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTScatterStyle parse(Node node) throws XmlException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTScatterStyle parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTScatterStyle parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTScatterStyle parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTScatterStyle)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

