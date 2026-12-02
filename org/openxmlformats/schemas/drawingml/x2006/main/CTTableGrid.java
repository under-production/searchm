/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCol;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTTableGrid
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTableGrid.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttablegrid69a5type");

    public List<CTTableCol> getGridColList();

    public CTTableCol[] getGridColArray();

    public CTTableCol getGridColArray(int var1);

    public int sizeOfGridColArray();

    public void setGridColArray(CTTableCol[] var1);

    public void setGridColArray(int var1, CTTableCol var2);

    public CTTableCol insertNewGridCol(int var1);

    public CTTableCol addNewGridCol();

    public void removeGridCol(int var1);

    public static final class Factory {
        public static CTTableGrid newInstance() {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTableGrid newInstance(XmlOptions xmlOptions) {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTableGrid parse(String string) throws XmlException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTableGrid parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTableGrid parse(File file) throws XmlException, IOException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTableGrid parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTableGrid parse(URL uRL) throws XmlException, IOException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTableGrid parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTableGrid parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTableGrid parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTableGrid parse(Reader reader) throws XmlException, IOException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTableGrid parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTableGrid parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTableGrid parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTableGrid parse(Node node) throws XmlException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTableGrid parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTableGrid parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTableGrid parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTableGrid)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

