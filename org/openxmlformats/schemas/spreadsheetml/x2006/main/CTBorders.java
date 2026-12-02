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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorder;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTBorders
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTBorders.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctborders0d66type");

    public List<CTBorder> getBorderList();

    public CTBorder[] getBorderArray();

    public CTBorder getBorderArray(int var1);

    public int sizeOfBorderArray();

    public void setBorderArray(CTBorder[] var1);

    public void setBorderArray(int var1, CTBorder var2);

    public CTBorder insertNewBorder(int var1);

    public CTBorder addNewBorder();

    public void removeBorder(int var1);

    public long getCount();

    public XmlUnsignedInt xgetCount();

    public boolean isSetCount();

    public void setCount(long var1);

    public void xsetCount(XmlUnsignedInt var1);

    public void unsetCount();

    public static final class Factory {
        public static CTBorders newInstance() {
            return (CTBorders)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTBorders newInstance(XmlOptions xmlOptions) {
            return (CTBorders)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTBorders parse(String string) throws XmlException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTBorders parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTBorders parse(File file) throws XmlException, IOException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTBorders parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTBorders parse(URL uRL) throws XmlException, IOException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTBorders parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTBorders parse(InputStream inputStream) throws XmlException, IOException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTBorders parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTBorders parse(Reader reader) throws XmlException, IOException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTBorders parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTBorders parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTBorders parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTBorders parse(Node node) throws XmlException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTBorders parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTBorders parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTBorders parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTBorders)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

