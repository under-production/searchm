/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing;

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

public interface CTAnchorClientData
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTAnchorClientData.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctanchorclientdata02betype");

    public boolean getFLocksWithSheet();

    public XmlBoolean xgetFLocksWithSheet();

    public boolean isSetFLocksWithSheet();

    public void setFLocksWithSheet(boolean var1);

    public void xsetFLocksWithSheet(XmlBoolean var1);

    public void unsetFLocksWithSheet();

    public boolean getFPrintsWithSheet();

    public XmlBoolean xgetFPrintsWithSheet();

    public boolean isSetFPrintsWithSheet();

    public void setFPrintsWithSheet(boolean var1);

    public void xsetFPrintsWithSheet(XmlBoolean var1);

    public void unsetFPrintsWithSheet();

    public static final class Factory {
        public static CTAnchorClientData newInstance() {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTAnchorClientData newInstance(XmlOptions xmlOptions) {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTAnchorClientData parse(String string) throws XmlException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTAnchorClientData parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTAnchorClientData parse(File file) throws XmlException, IOException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTAnchorClientData parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTAnchorClientData parse(URL uRL) throws XmlException, IOException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTAnchorClientData parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTAnchorClientData parse(InputStream inputStream) throws XmlException, IOException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTAnchorClientData parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTAnchorClientData parse(Reader reader) throws XmlException, IOException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTAnchorClientData parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTAnchorClientData parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTAnchorClientData parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTAnchorClientData parse(Node node) throws XmlException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTAnchorClientData parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTAnchorClientData parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTAnchorClientData parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTAnchorClientData)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

