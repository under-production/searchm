/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBase64Binary;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

public interface CTDigSigBlob
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTDigSigBlob.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctdigsigblob73c9type");

    public byte[] getBlob();

    public XmlBase64Binary xgetBlob();

    public void setBlob(byte[] var1);

    public void xsetBlob(XmlBase64Binary var1);

    public static final class Factory {
        public static CTDigSigBlob newInstance() {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTDigSigBlob newInstance(XmlOptions xmlOptions) {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTDigSigBlob parse(String string) throws XmlException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTDigSigBlob parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTDigSigBlob parse(File file) throws XmlException, IOException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTDigSigBlob parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTDigSigBlob parse(URL uRL) throws XmlException, IOException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTDigSigBlob parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTDigSigBlob parse(InputStream inputStream) throws XmlException, IOException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTDigSigBlob parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTDigSigBlob parse(Reader reader) throws XmlException, IOException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTDigSigBlob parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTDigSigBlob parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTDigSigBlob parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTDigSigBlob parse(Node node) throws XmlException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTDigSigBlob parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTDigSigBlob parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTDigSigBlob parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTDigSigBlob)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

