/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveCoordinate32;
import org.w3c.dom.Node;

public interface STSlideSizeCoordinate
extends STPositiveCoordinate32 {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STSlideSizeCoordinate.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stslidesizecoordinate24b5type");

    public static final class Factory {
        public static STSlideSizeCoordinate newValue(Object object) {
            return (STSlideSizeCoordinate)type.newValue(object);
        }

        public static STSlideSizeCoordinate newInstance() {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STSlideSizeCoordinate newInstance(XmlOptions xmlOptions) {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STSlideSizeCoordinate parse(String string) throws XmlException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STSlideSizeCoordinate parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STSlideSizeCoordinate parse(File file) throws XmlException, IOException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STSlideSizeCoordinate parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STSlideSizeCoordinate parse(URL uRL) throws XmlException, IOException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STSlideSizeCoordinate parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STSlideSizeCoordinate parse(InputStream inputStream) throws XmlException, IOException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STSlideSizeCoordinate parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STSlideSizeCoordinate parse(Reader reader) throws XmlException, IOException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STSlideSizeCoordinate parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STSlideSizeCoordinate parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STSlideSizeCoordinate parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STSlideSizeCoordinate parse(Node node) throws XmlException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STSlideSizeCoordinate parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STSlideSizeCoordinate parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STSlideSizeCoordinate parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STSlideSizeCoordinate)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

