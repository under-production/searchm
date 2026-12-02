/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList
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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRst;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTSst
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSst.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctsst44f3type");

    public List<CTRst> getSiList();

    public CTRst[] getSiArray();

    public CTRst getSiArray(int var1);

    public int sizeOfSiArray();

    public void setSiArray(CTRst[] var1);

    public void setSiArray(int var1, CTRst var2);

    public CTRst insertNewSi(int var1);

    public CTRst addNewSi();

    public void removeSi(int var1);

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public long getCount();

    public XmlUnsignedInt xgetCount();

    public boolean isSetCount();

    public void setCount(long var1);

    public void xsetCount(XmlUnsignedInt var1);

    public void unsetCount();

    public long getUniqueCount();

    public XmlUnsignedInt xgetUniqueCount();

    public boolean isSetUniqueCount();

    public void setUniqueCount(long var1);

    public void xsetUniqueCount(XmlUnsignedInt var1);

    public void unsetUniqueCount();

    public static final class Factory {
        public static CTSst newInstance() {
            return (CTSst)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSst newInstance(XmlOptions xmlOptions) {
            return (CTSst)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSst parse(String string) throws XmlException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSst parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSst parse(File file) throws XmlException, IOException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSst parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSst parse(URL uRL) throws XmlException, IOException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSst parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSst parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSst parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSst parse(Reader reader) throws XmlException, IOException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSst parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSst parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSst parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSst parse(Node node) throws XmlException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSst parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSst parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSst parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSst)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

