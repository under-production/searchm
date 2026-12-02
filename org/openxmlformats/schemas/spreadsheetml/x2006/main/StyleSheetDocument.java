/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTStylesheet;
import org.w3c.dom.Node;

public interface StyleSheetDocument
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(StyleSheetDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stylesheet5d8bdoctype");

    public CTStylesheet getStyleSheet();

    public void setStyleSheet(CTStylesheet var1);

    public CTStylesheet addNewStyleSheet();

    public static final class Factory {
        public static StyleSheetDocument newInstance() {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static StyleSheetDocument newInstance(XmlOptions xmlOptions) {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static StyleSheetDocument parse(String string) throws XmlException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static StyleSheetDocument parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static StyleSheetDocument parse(File file) throws XmlException, IOException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static StyleSheetDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static StyleSheetDocument parse(URL uRL) throws XmlException, IOException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static StyleSheetDocument parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static StyleSheetDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static StyleSheetDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static StyleSheetDocument parse(Reader reader) throws XmlException, IOException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static StyleSheetDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static StyleSheetDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static StyleSheetDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static StyleSheetDocument parse(Node node) throws XmlException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static StyleSheetDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static StyleSheetDocument parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static StyleSheetDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (StyleSheetDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

