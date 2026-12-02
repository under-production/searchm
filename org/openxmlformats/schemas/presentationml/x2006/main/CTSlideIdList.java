/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdListEntry;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTSlideIdList
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSlideIdList.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctslideidlist70a5type");

    public List<CTSlideIdListEntry> getSldIdList();

    public CTSlideIdListEntry[] getSldIdArray();

    public CTSlideIdListEntry getSldIdArray(int var1);

    public int sizeOfSldIdArray();

    public void setSldIdArray(CTSlideIdListEntry[] var1);

    public void setSldIdArray(int var1, CTSlideIdListEntry var2);

    public CTSlideIdListEntry insertNewSldId(int var1);

    public CTSlideIdListEntry addNewSldId();

    public void removeSldId(int var1);

    public static final class Factory {
        public static CTSlideIdList newInstance() {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSlideIdList newInstance(XmlOptions xmlOptions) {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSlideIdList parse(String string) throws XmlException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSlideIdList parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSlideIdList parse(File file) throws XmlException, IOException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSlideIdList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSlideIdList parse(URL uRL) throws XmlException, IOException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSlideIdList parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSlideIdList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSlideIdList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSlideIdList parse(Reader reader) throws XmlException, IOException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSlideIdList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSlideIdList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSlideIdList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSlideIdList parse(Node node) throws XmlException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSlideIdList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSlideIdList parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSlideIdList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSlideIdList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

