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

public interface STPercentage
extends XmlInt {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STPercentage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stpercentage0a85type");

    public static final class Factory {
        public static STPercentage newValue(Object object) {
            return (STPercentage)type.newValue(object);
        }

        public static STPercentage newInstance() {
            return (STPercentage)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STPercentage newInstance(XmlOptions xmlOptions) {
            return (STPercentage)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STPercentage parse(String string) throws XmlException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STPercentage parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STPercentage parse(File file) throws XmlException, IOException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STPercentage parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STPercentage parse(URL uRL) throws XmlException, IOException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STPercentage parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STPercentage parse(InputStream inputStream) throws XmlException, IOException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STPercentage parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STPercentage parse(Reader reader) throws XmlException, IOException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STPercentage parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STPercentage parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STPercentage parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STPercentage parse(Node node) throws XmlException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STPercentage parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STPercentage parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STPercentage parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STPercentage)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

