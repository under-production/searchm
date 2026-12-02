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
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGraphicFrameProperties;
import org.openxmlformats.schemas.presentationml.x2006.main.CTApplicationNonVisualDrawingProps;
import org.w3c.dom.Node;

public interface CTGraphicalObjectFrameNonVisual
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTGraphicalObjectFrameNonVisual.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctgraphicalobjectframenonvisual257dtype");

    public CTNonVisualDrawingProps getCNvPr();

    public void setCNvPr(CTNonVisualDrawingProps var1);

    public CTNonVisualDrawingProps addNewCNvPr();

    public CTNonVisualGraphicFrameProperties getCNvGraphicFramePr();

    public void setCNvGraphicFramePr(CTNonVisualGraphicFrameProperties var1);

    public CTNonVisualGraphicFrameProperties addNewCNvGraphicFramePr();

    public CTApplicationNonVisualDrawingProps getNvPr();

    public void setNvPr(CTApplicationNonVisualDrawingProps var1);

    public CTApplicationNonVisualDrawingProps addNewNvPr();

    public static final class Factory {
        public static CTGraphicalObjectFrameNonVisual newInstance() {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTGraphicalObjectFrameNonVisual newInstance(XmlOptions xmlOptions) {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTGraphicalObjectFrameNonVisual parse(String string) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTGraphicalObjectFrameNonVisual parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTGraphicalObjectFrameNonVisual parse(File file) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTGraphicalObjectFrameNonVisual parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTGraphicalObjectFrameNonVisual parse(URL uRL) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTGraphicalObjectFrameNonVisual parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTGraphicalObjectFrameNonVisual parse(InputStream inputStream) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTGraphicalObjectFrameNonVisual parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTGraphicalObjectFrameNonVisual parse(Reader reader) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTGraphicalObjectFrameNonVisual parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTGraphicalObjectFrameNonVisual parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTGraphicalObjectFrameNonVisual parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTGraphicalObjectFrameNonVisual parse(Node node) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTGraphicalObjectFrameNonVisual parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTGraphicalObjectFrameNonVisual parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTGraphicalObjectFrameNonVisual parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTGraphicalObjectFrameNonVisual)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

