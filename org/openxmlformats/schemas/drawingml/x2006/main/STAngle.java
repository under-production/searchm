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

public interface STAngle
extends XmlInt {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STAngle.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stangle8074type");

    public static final class Factory {
        public static STAngle newValue(Object object) {
            return (STAngle)type.newValue(object);
        }

        public static STAngle newInstance() {
            return (STAngle)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STAngle newInstance(XmlOptions xmlOptions) {
            return (STAngle)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STAngle parse(String string) throws XmlException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STAngle parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STAngle parse(File file) throws XmlException, IOException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STAngle parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STAngle parse(URL uRL) throws XmlException, IOException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STAngle parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STAngle parse(InputStream inputStream) throws XmlException, IOException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STAngle parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STAngle parse(Reader reader) throws XmlException, IOException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STAngle parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STAngle parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STAngle parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STAngle parse(Node node) throws XmlException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STAngle parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STAngle parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STAngle parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STAngle)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

