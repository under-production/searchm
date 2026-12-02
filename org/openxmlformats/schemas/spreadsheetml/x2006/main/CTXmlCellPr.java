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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXmlPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STXstring;
import org.w3c.dom.Node;

public interface CTXmlCellPr
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTXmlCellPr.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctxmlcellprf1datype");

    public CTXmlPr getXmlPr();

    public void setXmlPr(CTXmlPr var1);

    public CTXmlPr addNewXmlPr();

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public long getId();

    public XmlUnsignedInt xgetId();

    public void setId(long var1);

    public void xsetId(XmlUnsignedInt var1);

    public String getUniqueName();

    public STXstring xgetUniqueName();

    public boolean isSetUniqueName();

    public void setUniqueName(String var1);

    public void xsetUniqueName(STXstring var1);

    public void unsetUniqueName();

    public static final class Factory {
        public static CTXmlCellPr newInstance() {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTXmlCellPr newInstance(XmlOptions xmlOptions) {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTXmlCellPr parse(String string) throws XmlException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTXmlCellPr parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTXmlCellPr parse(File file) throws XmlException, IOException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTXmlCellPr parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTXmlCellPr parse(URL uRL) throws XmlException, IOException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTXmlCellPr parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTXmlCellPr parse(InputStream inputStream) throws XmlException, IOException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTXmlCellPr parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTXmlCellPr parse(Reader reader) throws XmlException, IOException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTXmlCellPr parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTXmlCellPr parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTXmlCellPr parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTXmlCellPr parse(Node node) throws XmlException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTXmlCellPr parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTXmlCellPr parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTXmlCellPr parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTXmlCellPr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

