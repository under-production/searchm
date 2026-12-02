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
import org.apache.xmlbeans.XmlLong;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

public interface STCoordinate
extends XmlLong {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STCoordinate.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stcoordinatefae3type");

    public static final class Factory {
        public static STCoordinate newValue(Object object) {
            return (STCoordinate)type.newValue(object);
        }

        public static STCoordinate newInstance() {
            return (STCoordinate)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STCoordinate newInstance(XmlOptions xmlOptions) {
            return (STCoordinate)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STCoordinate parse(String string) throws XmlException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STCoordinate parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STCoordinate parse(File file) throws XmlException, IOException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STCoordinate parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STCoordinate parse(URL uRL) throws XmlException, IOException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STCoordinate parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STCoordinate parse(InputStream inputStream) throws XmlException, IOException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STCoordinate parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STCoordinate parse(Reader reader) throws XmlException, IOException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STCoordinate parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STCoordinate parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STCoordinate parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STCoordinate parse(Node node) throws XmlException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STCoordinate parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STCoordinate parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STCoordinate parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STCoordinate)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

