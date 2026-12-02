/*
 * Decompiled with CFR 0.152.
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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.w3c.dom.Node;

public interface CTRegularTextRun
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTRegularTextRun.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctregulartextrun7e3dtype");

    public CTTextCharacterProperties getRPr();

    public boolean isSetRPr();

    public void setRPr(CTTextCharacterProperties var1);

    public CTTextCharacterProperties addNewRPr();

    public void unsetRPr();

    public String getT();

    public XmlString xgetT();

    public void setT(String var1);

    public void xsetT(XmlString var1);

    public static final class Factory {
        public static CTRegularTextRun newInstance() {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTRegularTextRun newInstance(XmlOptions xmlOptions) {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTRegularTextRun parse(String string) throws XmlException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTRegularTextRun parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTRegularTextRun parse(File file) throws XmlException, IOException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTRegularTextRun parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTRegularTextRun parse(URL uRL) throws XmlException, IOException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTRegularTextRun parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTRegularTextRun parse(InputStream inputStream) throws XmlException, IOException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTRegularTextRun parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTRegularTextRun parse(Reader reader) throws XmlException, IOException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTRegularTextRun parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTRegularTextRun parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTRegularTextRun parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTRegularTextRun parse(Node node) throws XmlException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTRegularTextRun parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTRegularTextRun parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTRegularTextRun parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTRegularTextRun)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

