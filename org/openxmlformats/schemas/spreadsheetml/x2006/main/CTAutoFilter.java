/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFilterColumn
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSortState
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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFilterColumn;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSortState;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTAutoFilter
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTAutoFilter.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctautofiltera8d0type");

    public List<CTFilterColumn> getFilterColumnList();

    public CTFilterColumn[] getFilterColumnArray();

    public CTFilterColumn getFilterColumnArray(int var1);

    public int sizeOfFilterColumnArray();

    public void setFilterColumnArray(CTFilterColumn[] var1);

    public void setFilterColumnArray(int var1, CTFilterColumn var2);

    public CTFilterColumn insertNewFilterColumn(int var1);

    public CTFilterColumn addNewFilterColumn();

    public void removeFilterColumn(int var1);

    public CTSortState getSortState();

    public boolean isSetSortState();

    public void setSortState(CTSortState var1);

    public CTSortState addNewSortState();

    public void unsetSortState();

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public String getRef();

    public STRef xgetRef();

    public boolean isSetRef();

    public void setRef(String var1);

    public void xsetRef(STRef var1);

    public void unsetRef();

    public static final class Factory {
        public static CTAutoFilter newInstance() {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTAutoFilter newInstance(XmlOptions xmlOptions) {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTAutoFilter parse(String string) throws XmlException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTAutoFilter parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTAutoFilter parse(File file) throws XmlException, IOException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTAutoFilter parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTAutoFilter parse(URL uRL) throws XmlException, IOException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTAutoFilter parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTAutoFilter parse(InputStream inputStream) throws XmlException, IOException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTAutoFilter parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTAutoFilter parse(Reader reader) throws XmlException, IOException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTAutoFilter parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTAutoFilter parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTAutoFilter parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTAutoFilter parse(Node node) throws XmlException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTAutoFilter parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTAutoFilter parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTAutoFilter parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTAutoFilter)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

