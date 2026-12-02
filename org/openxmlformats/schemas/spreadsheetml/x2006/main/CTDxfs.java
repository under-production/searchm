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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDxf;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTDxfs
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTDxfs.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctdxfsb26atype");

    public List<CTDxf> getDxfList();

    public CTDxf[] getDxfArray();

    public CTDxf getDxfArray(int var1);

    public int sizeOfDxfArray();

    public void setDxfArray(CTDxf[] var1);

    public void setDxfArray(int var1, CTDxf var2);

    public CTDxf insertNewDxf(int var1);

    public CTDxf addNewDxf();

    public void removeDxf(int var1);

    public long getCount();

    public XmlUnsignedInt xgetCount();

    public boolean isSetCount();

    public void setCount(long var1);

    public void xsetCount(XmlUnsignedInt var1);

    public void unsetCount();

    public static final class Factory {
        public static CTDxfs newInstance() {
            return (CTDxfs)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTDxfs newInstance(XmlOptions xmlOptions) {
            return (CTDxfs)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTDxfs parse(String string) throws XmlException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTDxfs parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTDxfs parse(File file) throws XmlException, IOException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTDxfs parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTDxfs parse(URL uRL) throws XmlException, IOException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTDxfs parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTDxfs parse(InputStream inputStream) throws XmlException, IOException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTDxfs parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTDxfs parse(Reader reader) throws XmlException, IOException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTDxfs parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTDxfs parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTDxfs parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTDxfs parse(Node node) throws XmlException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTDxfs parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTDxfs parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTDxfs parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTDxfs)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

