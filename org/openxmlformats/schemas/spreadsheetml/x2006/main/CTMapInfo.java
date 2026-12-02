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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMap;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSchema;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTMapInfo
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTMapInfo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctmapinfo1a09type");

    public List<CTSchema> getSchemaList();

    public CTSchema[] getSchemaArray();

    public CTSchema getSchemaArray(int var1);

    public int sizeOfSchemaArray();

    public void setSchemaArray(CTSchema[] var1);

    public void setSchemaArray(int var1, CTSchema var2);

    public CTSchema insertNewSchema(int var1);

    public CTSchema addNewSchema();

    public void removeSchema(int var1);

    public List<CTMap> getMapList();

    public CTMap[] getMapArray();

    public CTMap getMapArray(int var1);

    public int sizeOfMapArray();

    public void setMapArray(CTMap[] var1);

    public void setMapArray(int var1, CTMap var2);

    public CTMap insertNewMap(int var1);

    public CTMap addNewMap();

    public void removeMap(int var1);

    public String getSelectionNamespaces();

    public XmlString xgetSelectionNamespaces();

    public void setSelectionNamespaces(String var1);

    public void xsetSelectionNamespaces(XmlString var1);

    public static final class Factory {
        public static CTMapInfo newInstance() {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTMapInfo newInstance(XmlOptions xmlOptions) {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTMapInfo parse(String string) throws XmlException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTMapInfo parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTMapInfo parse(File file) throws XmlException, IOException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTMapInfo parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTMapInfo parse(URL uRL) throws XmlException, IOException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTMapInfo parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTMapInfo parse(InputStream inputStream) throws XmlException, IOException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTMapInfo parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTMapInfo parse(Reader reader) throws XmlException, IOException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTMapInfo parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTMapInfo parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTMapInfo parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTMapInfo parse(Node node) throws XmlException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTMapInfo parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTMapInfo parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTMapInfo parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTMapInfo)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

