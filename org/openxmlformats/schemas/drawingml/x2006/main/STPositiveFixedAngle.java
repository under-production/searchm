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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.STAngle;
import org.w3c.dom.Node;

public interface STPositiveFixedAngle
extends STAngle {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STPositiveFixedAngle.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stpositivefixedangle2503type");

    public static final class Factory {
        public static STPositiveFixedAngle newValue(Object object) {
            return (STPositiveFixedAngle)type.newValue(object);
        }

        public static STPositiveFixedAngle newInstance() {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STPositiveFixedAngle newInstance(XmlOptions xmlOptions) {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(String string) throws XmlException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STPositiveFixedAngle parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(File file) throws XmlException, IOException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STPositiveFixedAngle parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(URL uRL) throws XmlException, IOException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STPositiveFixedAngle parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(InputStream inputStream) throws XmlException, IOException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STPositiveFixedAngle parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(Reader reader) throws XmlException, IOException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STPositiveFixedAngle parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STPositiveFixedAngle parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(Node node) throws XmlException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STPositiveFixedAngle parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STPositiveFixedAngle parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STPositiveFixedAngle parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STPositiveFixedAngle)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

