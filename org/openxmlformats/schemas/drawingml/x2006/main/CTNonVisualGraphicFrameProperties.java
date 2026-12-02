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
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObjectFrameLocking;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.w3c.dom.Node;

public interface CTNonVisualGraphicFrameProperties
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTNonVisualGraphicFrameProperties.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctnonvisualgraphicframeproperties43b6type");

    public CTGraphicalObjectFrameLocking getGraphicFrameLocks();

    public boolean isSetGraphicFrameLocks();

    public void setGraphicFrameLocks(CTGraphicalObjectFrameLocking var1);

    public CTGraphicalObjectFrameLocking addNewGraphicFrameLocks();

    public void unsetGraphicFrameLocks();

    public CTOfficeArtExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTOfficeArtExtensionList var1);

    public CTOfficeArtExtensionList addNewExtLst();

    public void unsetExtLst();

    public static final class Factory {
        public static CTNonVisualGraphicFrameProperties newInstance() {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTNonVisualGraphicFrameProperties newInstance(XmlOptions xmlOptions) {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTNonVisualGraphicFrameProperties parse(String string) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTNonVisualGraphicFrameProperties parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTNonVisualGraphicFrameProperties parse(File file) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTNonVisualGraphicFrameProperties parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTNonVisualGraphicFrameProperties parse(URL uRL) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTNonVisualGraphicFrameProperties parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTNonVisualGraphicFrameProperties parse(InputStream inputStream) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTNonVisualGraphicFrameProperties parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTNonVisualGraphicFrameProperties parse(Reader reader) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTNonVisualGraphicFrameProperties parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTNonVisualGraphicFrameProperties parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTNonVisualGraphicFrameProperties parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTNonVisualGraphicFrameProperties parse(Node node) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTNonVisualGraphicFrameProperties parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTNonVisualGraphicFrameProperties parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTNonVisualGraphicFrameProperties parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTNonVisualGraphicFrameProperties)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

