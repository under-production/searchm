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
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STUnsignedDecimalNumber;
import org.w3c.dom.Node;

public interface STEighthPointMeasure
extends STUnsignedDecimalNumber {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STEighthPointMeasure.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("steighthpointmeasure3371type");

    public static final class Factory {
        public static STEighthPointMeasure newValue(Object object) {
            return (STEighthPointMeasure)type.newValue(object);
        }

        public static STEighthPointMeasure newInstance() {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STEighthPointMeasure newInstance(XmlOptions xmlOptions) {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STEighthPointMeasure parse(String string) throws XmlException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STEighthPointMeasure parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STEighthPointMeasure parse(File file) throws XmlException, IOException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STEighthPointMeasure parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STEighthPointMeasure parse(URL uRL) throws XmlException, IOException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STEighthPointMeasure parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STEighthPointMeasure parse(InputStream inputStream) throws XmlException, IOException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STEighthPointMeasure parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STEighthPointMeasure parse(Reader reader) throws XmlException, IOException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STEighthPointMeasure parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STEighthPointMeasure parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STEighthPointMeasure parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STEighthPointMeasure parse(Node node) throws XmlException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STEighthPointMeasure parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STEighthPointMeasure parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STEighthPointMeasure parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STEighthPointMeasure)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

