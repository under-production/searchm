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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTablePart;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTTableParts
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTableParts.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttablepartsf6bbtype");

    public List<CTTablePart> getTablePartList();

    public CTTablePart[] getTablePartArray();

    public CTTablePart getTablePartArray(int var1);

    public int sizeOfTablePartArray();

    public void setTablePartArray(CTTablePart[] var1);

    public void setTablePartArray(int var1, CTTablePart var2);

    public CTTablePart insertNewTablePart(int var1);

    public CTTablePart addNewTablePart();

    public void removeTablePart(int var1);

    public long getCount();

    public XmlUnsignedInt xgetCount();

    public boolean isSetCount();

    public void setCount(long var1);

    public void xsetCount(XmlUnsignedInt var1);

    public void unsetCount();

    public static final class Factory {
        public static CTTableParts newInstance() {
            return (CTTableParts)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTableParts newInstance(XmlOptions xmlOptions) {
            return (CTTableParts)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTableParts parse(String string) throws XmlException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTableParts parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTableParts parse(File file) throws XmlException, IOException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTableParts parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTableParts parse(URL uRL) throws XmlException, IOException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTableParts parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTableParts parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTableParts parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTableParts parse(Reader reader) throws XmlException, IOException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTableParts parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTableParts parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTableParts parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTableParts parse(Node node) throws XmlException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTableParts parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTableParts parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTableParts parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTableParts)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

