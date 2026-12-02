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
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocument1;
import org.w3c.dom.Node;

public interface DocumentDocument
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(DocumentDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("document2bd9doctype");

    public CTDocument1 getDocument();

    public void setDocument(CTDocument1 var1);

    public CTDocument1 addNewDocument();

    public static final class Factory {
        public static DocumentDocument newInstance() {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static DocumentDocument newInstance(XmlOptions xmlOptions) {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static DocumentDocument parse(String string) throws XmlException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static DocumentDocument parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static DocumentDocument parse(File file) throws XmlException, IOException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static DocumentDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static DocumentDocument parse(URL uRL) throws XmlException, IOException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static DocumentDocument parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static DocumentDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static DocumentDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static DocumentDocument parse(Reader reader) throws XmlException, IOException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static DocumentDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static DocumentDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static DocumentDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static DocumentDocument parse(Node node) throws XmlException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static DocumentDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static DocumentDocument parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static DocumentDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (DocumentDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

