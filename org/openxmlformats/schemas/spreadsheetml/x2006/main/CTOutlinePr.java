/*
 * Decompiled with CFR 0.152.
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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

public interface CTOutlinePr
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTOutlinePr.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctoutlineprc483type");

    public boolean getApplyStyles();

    public XmlBoolean xgetApplyStyles();

    public boolean isSetApplyStyles();

    public void setApplyStyles(boolean var1);

    public void xsetApplyStyles(XmlBoolean var1);

    public void unsetApplyStyles();

    public boolean getSummaryBelow();

    public XmlBoolean xgetSummaryBelow();

    public boolean isSetSummaryBelow();

    public void setSummaryBelow(boolean var1);

    public void xsetSummaryBelow(XmlBoolean var1);

    public void unsetSummaryBelow();

    public boolean getSummaryRight();

    public XmlBoolean xgetSummaryRight();

    public boolean isSetSummaryRight();

    public void setSummaryRight(boolean var1);

    public void xsetSummaryRight(XmlBoolean var1);

    public void unsetSummaryRight();

    public boolean getShowOutlineSymbols();

    public XmlBoolean xgetShowOutlineSymbols();

    public boolean isSetShowOutlineSymbols();

    public void setShowOutlineSymbols(boolean var1);

    public void xsetShowOutlineSymbols(XmlBoolean var1);

    public void unsetShowOutlineSymbols();

    public static final class Factory {
        public static CTOutlinePr newInstance() {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTOutlinePr newInstance(XmlOptions xmlOptions) {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTOutlinePr parse(String string) throws XmlException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTOutlinePr parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTOutlinePr parse(File file) throws XmlException, IOException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTOutlinePr parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTOutlinePr parse(URL uRL) throws XmlException, IOException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTOutlinePr parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTOutlinePr parse(InputStream inputStream) throws XmlException, IOException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTOutlinePr parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTOutlinePr parse(Reader reader) throws XmlException, IOException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTOutlinePr parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTOutlinePr parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTOutlinePr parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTOutlinePr parse(Node node) throws XmlException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTOutlinePr parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTOutlinePr parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTOutlinePr parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTOutlinePr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

