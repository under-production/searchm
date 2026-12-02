/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

public interface CTPageMargins
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTPageMargins.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctpagemargins5455type");

    public double getLeft();

    public XmlDouble xgetLeft();

    public void setLeft(double var1);

    public void xsetLeft(XmlDouble var1);

    public double getRight();

    public XmlDouble xgetRight();

    public void setRight(double var1);

    public void xsetRight(XmlDouble var1);

    public double getTop();

    public XmlDouble xgetTop();

    public void setTop(double var1);

    public void xsetTop(XmlDouble var1);

    public double getBottom();

    public XmlDouble xgetBottom();

    public void setBottom(double var1);

    public void xsetBottom(XmlDouble var1);

    public double getHeader();

    public XmlDouble xgetHeader();

    public void setHeader(double var1);

    public void xsetHeader(XmlDouble var1);

    public double getFooter();

    public XmlDouble xgetFooter();

    public void setFooter(double var1);

    public void xsetFooter(XmlDouble var1);

    public static final class Factory {
        public static CTPageMargins newInstance() {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTPageMargins newInstance(XmlOptions xmlOptions) {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTPageMargins parse(String string) throws XmlException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTPageMargins parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTPageMargins parse(File file) throws XmlException, IOException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTPageMargins parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTPageMargins parse(URL uRL) throws XmlException, IOException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTPageMargins parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTPageMargins parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTPageMargins parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTPageMargins parse(Reader reader) throws XmlException, IOException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTPageMargins parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTPageMargins parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTPageMargins parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTPageMargins parse(Node node) throws XmlException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTPageMargins parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTPageMargins parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTPageMargins parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTPageMargins)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

