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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

public interface STGeomGuideFormula
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STGeomGuideFormula.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stgeomguideformula4b51type");

    public static final class Factory {
        public static STGeomGuideFormula newValue(Object object) {
            return (STGeomGuideFormula)type.newValue(object);
        }

        public static STGeomGuideFormula newInstance() {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STGeomGuideFormula newInstance(XmlOptions xmlOptions) {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STGeomGuideFormula parse(String string) throws XmlException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STGeomGuideFormula parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STGeomGuideFormula parse(File file) throws XmlException, IOException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STGeomGuideFormula parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STGeomGuideFormula parse(URL uRL) throws XmlException, IOException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STGeomGuideFormula parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STGeomGuideFormula parse(InputStream inputStream) throws XmlException, IOException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STGeomGuideFormula parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STGeomGuideFormula parse(Reader reader) throws XmlException, IOException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STGeomGuideFormula parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STGeomGuideFormula parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STGeomGuideFormula parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STGeomGuideFormula parse(Node node) throws XmlException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STGeomGuideFormula parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STGeomGuideFormula parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STGeomGuideFormula parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STGeomGuideFormula)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

