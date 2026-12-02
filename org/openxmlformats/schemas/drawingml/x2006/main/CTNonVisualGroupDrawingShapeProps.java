/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTGroupLocking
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
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupLocking;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.w3c.dom.Node;

public interface CTNonVisualGroupDrawingShapeProps
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTNonVisualGroupDrawingShapeProps.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctnonvisualgroupdrawingshapeprops610ctype");

    public CTGroupLocking getGrpSpLocks();

    public boolean isSetGrpSpLocks();

    public void setGrpSpLocks(CTGroupLocking var1);

    public CTGroupLocking addNewGrpSpLocks();

    public void unsetGrpSpLocks();

    public CTOfficeArtExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTOfficeArtExtensionList var1);

    public CTOfficeArtExtensionList addNewExtLst();

    public void unsetExtLst();

    public static final class Factory {
        public static CTNonVisualGroupDrawingShapeProps newInstance() {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTNonVisualGroupDrawingShapeProps newInstance(XmlOptions xmlOptions) {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(String string) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(File file) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(URL uRL) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(InputStream inputStream) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(Reader reader) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(Node node) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTNonVisualGroupDrawingShapeProps parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTNonVisualGroupDrawingShapeProps)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

