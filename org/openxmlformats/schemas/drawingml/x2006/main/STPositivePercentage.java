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
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.w3c.dom.Node;

public interface STPositivePercentage
extends STPercentage {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STPositivePercentage.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stpositivepercentagedb9etype");

    public static final class Factory {
        public static STPositivePercentage newValue(Object object) {
            return (STPositivePercentage)type.newValue(object);
        }

        public static STPositivePercentage newInstance() {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STPositivePercentage newInstance(XmlOptions xmlOptions) {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STPositivePercentage parse(String string) throws XmlException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STPositivePercentage parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STPositivePercentage parse(File file) throws XmlException, IOException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STPositivePercentage parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STPositivePercentage parse(URL uRL) throws XmlException, IOException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STPositivePercentage parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STPositivePercentage parse(InputStream inputStream) throws XmlException, IOException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STPositivePercentage parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STPositivePercentage parse(Reader reader) throws XmlException, IOException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STPositivePercentage parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STPositivePercentage parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STPositivePercentage parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STPositivePercentage parse(Node node) throws XmlException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STPositivePercentage parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STPositivePercentage parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STPositivePercentage parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STPositivePercentage)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

