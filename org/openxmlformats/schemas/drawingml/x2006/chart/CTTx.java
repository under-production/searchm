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
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrRef;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.w3c.dom.Node;

public interface CTTx
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTx.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttx9678type");

    public CTStrRef getStrRef();

    public boolean isSetStrRef();

    public void setStrRef(CTStrRef var1);

    public CTStrRef addNewStrRef();

    public void unsetStrRef();

    public CTTextBody getRich();

    public boolean isSetRich();

    public void setRich(CTTextBody var1);

    public CTTextBody addNewRich();

    public void unsetRich();

    public static final class Factory {
        public static CTTx newInstance() {
            return (CTTx)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTx newInstance(XmlOptions xmlOptions) {
            return (CTTx)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTx parse(String string) throws XmlException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTx parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTx parse(File file) throws XmlException, IOException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTx parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTx parse(URL uRL) throws XmlException, IOException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTx parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTx parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTx parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTx parse(Reader reader) throws XmlException, IOException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTx parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTx parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTx parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTx parse(Node node) throws XmlException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTx parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTx parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTx parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTx)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

