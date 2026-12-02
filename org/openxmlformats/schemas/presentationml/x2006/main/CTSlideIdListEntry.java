/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList
 */
package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.presentationml.x2006.main.STSlideId;
import org.w3c.dom.Node;

public interface CTSlideIdListEntry
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSlideIdListEntry.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctslideidlistentry427dtype");

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public long getId();

    public STSlideId xgetId();

    public void setId(long var1);

    public void xsetId(STSlideId var1);

    public String getId2();

    public STRelationshipId xgetId2();

    public void setId2(String var1);

    public void xsetId2(STRelationshipId var1);

    public static final class Factory {
        public static CTSlideIdListEntry newInstance() {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSlideIdListEntry newInstance(XmlOptions xmlOptions) {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSlideIdListEntry parse(String string) throws XmlException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSlideIdListEntry parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSlideIdListEntry parse(File file) throws XmlException, IOException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSlideIdListEntry parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSlideIdListEntry parse(URL uRL) throws XmlException, IOException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSlideIdListEntry parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSlideIdListEntry parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSlideIdListEntry parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSlideIdListEntry parse(Reader reader) throws XmlException, IOException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSlideIdListEntry parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSlideIdListEntry parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSlideIdListEntry parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSlideIdListEntry parse(Node node) throws XmlException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSlideIdListEntry parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSlideIdListEntry parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSlideIdListEntry parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSlideIdListEntry)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

