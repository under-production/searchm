/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.main;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

public interface STTextIndentLevelType
extends XmlInt {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STTextIndentLevelType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("sttextindentleveltypeaf86type");

    public static final class Factory {
        public static STTextIndentLevelType newValue(Object object) {
            return (STTextIndentLevelType)type.newValue(object);
        }

        public static STTextIndentLevelType newInstance() {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STTextIndentLevelType newInstance(XmlOptions xmlOptions) {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STTextIndentLevelType parse(String string) throws XmlException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STTextIndentLevelType parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STTextIndentLevelType parse(File file) throws XmlException, IOException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STTextIndentLevelType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STTextIndentLevelType parse(URL uRL) throws XmlException, IOException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STTextIndentLevelType parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STTextIndentLevelType parse(InputStream inputStream) throws XmlException, IOException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STTextIndentLevelType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STTextIndentLevelType parse(Reader reader) throws XmlException, IOException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STTextIndentLevelType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STTextIndentLevelType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STTextIndentLevelType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STTextIndentLevelType parse(Node node) throws XmlException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STTextIndentLevelType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STTextIndentLevelType parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STTextIndentLevelType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STTextIndentLevelType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

