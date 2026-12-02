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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHdrFtr;
import org.w3c.dom.Node;

public interface HdrDocument
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(HdrDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("hdra530doctype");

    public CTHdrFtr getHdr();

    public void setHdr(CTHdrFtr var1);

    public CTHdrFtr addNewHdr();

    public static final class Factory {
        public static HdrDocument newInstance() {
            return (HdrDocument)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static HdrDocument newInstance(XmlOptions xmlOptions) {
            return (HdrDocument)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static HdrDocument parse(String string) throws XmlException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static HdrDocument parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static HdrDocument parse(File file) throws XmlException, IOException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static HdrDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static HdrDocument parse(URL uRL) throws XmlException, IOException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static HdrDocument parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static HdrDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static HdrDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static HdrDocument parse(Reader reader) throws XmlException, IOException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static HdrDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static HdrDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static HdrDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static HdrDocument parse(Node node) throws XmlException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static HdrDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static HdrDocument parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static HdrDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (HdrDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

