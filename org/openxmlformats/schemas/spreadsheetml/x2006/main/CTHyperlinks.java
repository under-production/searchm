/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTHyperlink;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTHyperlinks
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTHyperlinks.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cthyperlinks6416type");

    public List<CTHyperlink> getHyperlinkList();

    public CTHyperlink[] getHyperlinkArray();

    public CTHyperlink getHyperlinkArray(int var1);

    public int sizeOfHyperlinkArray();

    public void setHyperlinkArray(CTHyperlink[] var1);

    public void setHyperlinkArray(int var1, CTHyperlink var2);

    public CTHyperlink insertNewHyperlink(int var1);

    public CTHyperlink addNewHyperlink();

    public void removeHyperlink(int var1);

    public static final class Factory {
        public static CTHyperlinks newInstance() {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTHyperlinks newInstance(XmlOptions xmlOptions) {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTHyperlinks parse(String string) throws XmlException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTHyperlinks parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTHyperlinks parse(File file) throws XmlException, IOException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTHyperlinks parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTHyperlinks parse(URL uRL) throws XmlException, IOException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTHyperlinks parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTHyperlinks parse(InputStream inputStream) throws XmlException, IOException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTHyperlinks parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTHyperlinks parse(Reader reader) throws XmlException, IOException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTHyperlinks parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTHyperlinks parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTHyperlinks parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTHyperlinks parse(Node node) throws XmlException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTHyperlinks parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTHyperlinks parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTHyperlinks parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTHyperlinks)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

