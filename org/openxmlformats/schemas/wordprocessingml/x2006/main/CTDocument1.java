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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBody;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocumentBase;
import org.w3c.dom.Node;

public interface CTDocument1
extends CTDocumentBase {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTDocument1.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctdocument64adtype");

    public CTBody getBody();

    public boolean isSetBody();

    public void setBody(CTBody var1);

    public CTBody addNewBody();

    public void unsetBody();

    public static final class Factory {
        public static CTDocument1 newInstance() {
            return (CTDocument1)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTDocument1 newInstance(XmlOptions xmlOptions) {
            return (CTDocument1)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTDocument1 parse(String string) throws XmlException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTDocument1 parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTDocument1 parse(File file) throws XmlException, IOException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTDocument1 parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTDocument1 parse(URL uRL) throws XmlException, IOException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTDocument1 parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTDocument1 parse(InputStream inputStream) throws XmlException, IOException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTDocument1 parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTDocument1 parse(Reader reader) throws XmlException, IOException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTDocument1 parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTDocument1 parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTDocument1 parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTDocument1 parse(Node node) throws XmlException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTDocument1 parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTDocument1 parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTDocument1 parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTDocument1)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

