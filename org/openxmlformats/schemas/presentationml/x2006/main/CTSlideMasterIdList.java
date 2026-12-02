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
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideMasterIdListEntry;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTSlideMasterIdList
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSlideMasterIdList.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctslidemasteridlist0b63type");

    public List<CTSlideMasterIdListEntry> getSldMasterIdList();

    public CTSlideMasterIdListEntry[] getSldMasterIdArray();

    public CTSlideMasterIdListEntry getSldMasterIdArray(int var1);

    public int sizeOfSldMasterIdArray();

    public void setSldMasterIdArray(CTSlideMasterIdListEntry[] var1);

    public void setSldMasterIdArray(int var1, CTSlideMasterIdListEntry var2);

    public CTSlideMasterIdListEntry insertNewSldMasterId(int var1);

    public CTSlideMasterIdListEntry addNewSldMasterId();

    public void removeSldMasterId(int var1);

    public static final class Factory {
        public static CTSlideMasterIdList newInstance() {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSlideMasterIdList newInstance(XmlOptions xmlOptions) {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSlideMasterIdList parse(String string) throws XmlException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSlideMasterIdList parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSlideMasterIdList parse(File file) throws XmlException, IOException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSlideMasterIdList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSlideMasterIdList parse(URL uRL) throws XmlException, IOException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSlideMasterIdList parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSlideMasterIdList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSlideMasterIdList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSlideMasterIdList parse(Reader reader) throws XmlException, IOException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSlideMasterIdList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSlideMasterIdList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSlideMasterIdList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSlideMasterIdList parse(Node node) throws XmlException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSlideMasterIdList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSlideMasterIdList parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSlideMasterIdList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSlideMasterIdList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

