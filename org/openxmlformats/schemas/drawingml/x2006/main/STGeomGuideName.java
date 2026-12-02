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
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

public interface STGeomGuideName
extends XmlToken {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STGeomGuideName.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stgeomguidename366ctype");

    public static final class Factory {
        public static STGeomGuideName newValue(Object object) {
            return (STGeomGuideName)type.newValue(object);
        }

        public static STGeomGuideName newInstance() {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STGeomGuideName newInstance(XmlOptions xmlOptions) {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STGeomGuideName parse(String string) throws XmlException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STGeomGuideName parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STGeomGuideName parse(File file) throws XmlException, IOException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STGeomGuideName parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STGeomGuideName parse(URL uRL) throws XmlException, IOException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STGeomGuideName parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STGeomGuideName parse(InputStream inputStream) throws XmlException, IOException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STGeomGuideName parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STGeomGuideName parse(Reader reader) throws XmlException, IOException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STGeomGuideName parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STGeomGuideName parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STGeomGuideName parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STGeomGuideName parse(Node node) throws XmlException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STGeomGuideName parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STGeomGuideName parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STGeomGuideName parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STGeomGuideName)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

