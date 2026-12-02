/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList
 */
package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate;
import org.w3c.dom.Node;

public interface CTTableCol
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTableCol.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttablecol19edtype");

    public CTOfficeArtExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTOfficeArtExtensionList var1);

    public CTOfficeArtExtensionList addNewExtLst();

    public void unsetExtLst();

    public long getW();

    public STCoordinate xgetW();

    public void setW(long var1);

    public void xsetW(STCoordinate var1);

    public static final class Factory {
        public static CTTableCol newInstance() {
            return (CTTableCol)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTableCol newInstance(XmlOptions xmlOptions) {
            return (CTTableCol)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTableCol parse(String string) throws XmlException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTableCol parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTableCol parse(File file) throws XmlException, IOException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTableCol parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTableCol parse(URL uRL) throws XmlException, IOException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTableCol parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTableCol parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTableCol parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTableCol parse(Reader reader) throws XmlException, IOException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTableCol parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTableCol parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTableCol parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTableCol parse(Node node) throws XmlException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTableCol parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTableCol parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTableCol parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTableCol)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

