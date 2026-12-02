/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STVerticalJc;
import org.w3c.dom.Node;

public interface CTVerticalJc
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTVerticalJc.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctverticaljca439type");

    public STVerticalJc.Enum getVal();

    public STVerticalJc xgetVal();

    public void setVal(STVerticalJc.Enum var1);

    public void xsetVal(STVerticalJc var1);

    public static final class Factory {
        public static CTVerticalJc newInstance() {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTVerticalJc newInstance(XmlOptions xmlOptions) {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTVerticalJc parse(String string) throws XmlException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTVerticalJc parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTVerticalJc parse(File file) throws XmlException, IOException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTVerticalJc parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTVerticalJc parse(URL uRL) throws XmlException, IOException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTVerticalJc parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTVerticalJc parse(InputStream inputStream) throws XmlException, IOException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTVerticalJc parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTVerticalJc parse(Reader reader) throws XmlException, IOException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTVerticalJc parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTVerticalJc parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTVerticalJc parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTVerticalJc parse(Node node) throws XmlException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTVerticalJc parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTVerticalJc parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTVerticalJc parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTVerticalJc)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

