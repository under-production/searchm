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
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualPictureProperties;
import org.openxmlformats.schemas.presentationml.x2006.main.CTApplicationNonVisualDrawingProps;
import org.w3c.dom.Node;

public interface CTPictureNonVisual
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTPictureNonVisual.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctpicturenonvisualb236type");

    public CTNonVisualDrawingProps getCNvPr();

    public void setCNvPr(CTNonVisualDrawingProps var1);

    public CTNonVisualDrawingProps addNewCNvPr();

    public CTNonVisualPictureProperties getCNvPicPr();

    public void setCNvPicPr(CTNonVisualPictureProperties var1);

    public CTNonVisualPictureProperties addNewCNvPicPr();

    public CTApplicationNonVisualDrawingProps getNvPr();

    public void setNvPr(CTApplicationNonVisualDrawingProps var1);

    public CTApplicationNonVisualDrawingProps addNewNvPr();

    public static final class Factory {
        public static CTPictureNonVisual newInstance() {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTPictureNonVisual newInstance(XmlOptions xmlOptions) {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTPictureNonVisual parse(String string) throws XmlException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTPictureNonVisual parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTPictureNonVisual parse(File file) throws XmlException, IOException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTPictureNonVisual parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTPictureNonVisual parse(URL uRL) throws XmlException, IOException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTPictureNonVisual parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTPictureNonVisual parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTPictureNonVisual parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTPictureNonVisual parse(Reader reader) throws XmlException, IOException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTPictureNonVisual parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTPictureNonVisual parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTPictureNonVisual parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTPictureNonVisual parse(Node node) throws XmlException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTPictureNonVisual parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTPictureNonVisual parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTPictureNonVisual parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTPictureNonVisual)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

