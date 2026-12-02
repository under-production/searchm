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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCol;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTCols
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTCols.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctcols627ctype");

    public List<CTCol> getColList();

    public CTCol[] getColArray();

    public CTCol getColArray(int var1);

    public int sizeOfColArray();

    public void setColArray(CTCol[] var1);

    public void setColArray(int var1, CTCol var2);

    public CTCol insertNewCol(int var1);

    public CTCol addNewCol();

    public void removeCol(int var1);

    public static final class Factory {
        public static CTCols newInstance() {
            return (CTCols)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTCols newInstance(XmlOptions xmlOptions) {
            return (CTCols)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTCols parse(String string) throws XmlException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTCols parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTCols parse(File file) throws XmlException, IOException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTCols parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTCols parse(URL uRL) throws XmlException, IOException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTCols parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTCols parse(InputStream inputStream) throws XmlException, IOException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTCols parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTCols parse(Reader reader) throws XmlException, IOException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTCols parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTCols parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTCols parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTCols parse(Node node) throws XmlException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTCols parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTCols parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTCols parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTCols)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

