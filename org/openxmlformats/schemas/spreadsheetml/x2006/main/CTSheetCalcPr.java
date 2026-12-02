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

public interface CTSheetCalcPr
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSheetCalcPr.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctsheetcalcprc6d5type");

    public boolean getFullCalcOnLoad();

    public XmlBoolean xgetFullCalcOnLoad();

    public boolean isSetFullCalcOnLoad();

    public void setFullCalcOnLoad(boolean var1);

    public void xsetFullCalcOnLoad(XmlBoolean var1);

    public void unsetFullCalcOnLoad();

    public static final class Factory {
        public static CTSheetCalcPr newInstance() {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSheetCalcPr newInstance(XmlOptions xmlOptions) {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSheetCalcPr parse(String string) throws XmlException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSheetCalcPr parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSheetCalcPr parse(File file) throws XmlException, IOException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSheetCalcPr parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSheetCalcPr parse(URL uRL) throws XmlException, IOException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSheetCalcPr parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSheetCalcPr parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSheetCalcPr parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSheetCalcPr parse(Reader reader) throws XmlException, IOException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSheetCalcPr parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSheetCalcPr parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSheetCalcPr parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSheetCalcPr parse(Node node) throws XmlException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSheetCalcPr parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSheetCalcPr parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSheetCalcPr parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSheetCalcPr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

