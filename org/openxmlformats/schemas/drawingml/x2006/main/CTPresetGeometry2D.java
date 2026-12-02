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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomGuideList;
import org.openxmlformats.schemas.drawingml.x2006.main.STShapeType;
import org.w3c.dom.Node;

public interface CTPresetGeometry2D
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTPresetGeometry2D.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctpresetgeometry2db1detype");

    public CTGeomGuideList getAvLst();

    public boolean isSetAvLst();

    public void setAvLst(CTGeomGuideList var1);

    public CTGeomGuideList addNewAvLst();

    public void unsetAvLst();

    public STShapeType.Enum getPrst();

    public STShapeType xgetPrst();

    public void setPrst(STShapeType.Enum var1);

    public void xsetPrst(STShapeType var1);

    public static final class Factory {
        public static CTPresetGeometry2D newInstance() {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTPresetGeometry2D newInstance(XmlOptions xmlOptions) {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTPresetGeometry2D parse(String string) throws XmlException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTPresetGeometry2D parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTPresetGeometry2D parse(File file) throws XmlException, IOException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTPresetGeometry2D parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTPresetGeometry2D parse(URL uRL) throws XmlException, IOException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTPresetGeometry2D parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTPresetGeometry2D parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTPresetGeometry2D parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTPresetGeometry2D parse(Reader reader) throws XmlException, IOException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTPresetGeometry2D parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTPresetGeometry2D parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTPresetGeometry2D parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTPresetGeometry2D parse(Node node) throws XmlException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTPresetGeometry2D parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTPresetGeometry2D parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTPresetGeometry2D parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTPresetGeometry2D)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

