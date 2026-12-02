/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualConnectorProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.presentationml.x2006.main.CTApplicationNonVisualDrawingProps;
import org.w3c.dom.Node;

public interface CTConnectorNonVisual
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTConnectorNonVisual.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctconnectornonvisual0f45type");

    public CTNonVisualDrawingProps getCNvPr();

    public void setCNvPr(CTNonVisualDrawingProps var1);

    public CTNonVisualDrawingProps addNewCNvPr();

    public CTNonVisualConnectorProperties getCNvCxnSpPr();

    public void setCNvCxnSpPr(CTNonVisualConnectorProperties var1);

    public CTNonVisualConnectorProperties addNewCNvCxnSpPr();

    public CTApplicationNonVisualDrawingProps getNvPr();

    public void setNvPr(CTApplicationNonVisualDrawingProps var1);

    public CTApplicationNonVisualDrawingProps addNewNvPr();

    public static final class Factory {
        public static CTConnectorNonVisual newInstance() {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTConnectorNonVisual newInstance(XmlOptions xmlOptions) {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTConnectorNonVisual parse(String string) throws XmlException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTConnectorNonVisual parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTConnectorNonVisual parse(File file) throws XmlException, IOException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTConnectorNonVisual parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTConnectorNonVisual parse(URL uRL) throws XmlException, IOException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTConnectorNonVisual parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTConnectorNonVisual parse(InputStream inputStream) throws XmlException, IOException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTConnectorNonVisual parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTConnectorNonVisual parse(Reader reader) throws XmlException, IOException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTConnectorNonVisual parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTConnectorNonVisual parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTConnectorNonVisual parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTConnectorNonVisual parse(Node node) throws XmlException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTConnectorNonVisual parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTConnectorNonVisual parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTConnectorNonVisual parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTConnectorNonVisual)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

