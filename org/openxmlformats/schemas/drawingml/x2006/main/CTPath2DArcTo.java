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
import org.openxmlformats.schemas.drawingml.x2006.main.STAdjAngle;
import org.openxmlformats.schemas.drawingml.x2006.main.STAdjCoordinate;
import org.w3c.dom.Node;

public interface CTPath2DArcTo
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTPath2DArcTo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctpath2darctodaa7type");

    public Object getWR();

    public STAdjCoordinate xgetWR();

    public void setWR(Object var1);

    public void xsetWR(STAdjCoordinate var1);

    public Object getHR();

    public STAdjCoordinate xgetHR();

    public void setHR(Object var1);

    public void xsetHR(STAdjCoordinate var1);

    public Object getStAng();

    public STAdjAngle xgetStAng();

    public void setStAng(Object var1);

    public void xsetStAng(STAdjAngle var1);

    public Object getSwAng();

    public STAdjAngle xgetSwAng();

    public void setSwAng(Object var1);

    public void xsetSwAng(STAdjAngle var1);

    public static final class Factory {
        public static CTPath2DArcTo newInstance() {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTPath2DArcTo newInstance(XmlOptions xmlOptions) {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTPath2DArcTo parse(String string) throws XmlException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTPath2DArcTo parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTPath2DArcTo parse(File file) throws XmlException, IOException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTPath2DArcTo parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTPath2DArcTo parse(URL uRL) throws XmlException, IOException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTPath2DArcTo parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTPath2DArcTo parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTPath2DArcTo parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTPath2DArcTo parse(Reader reader) throws XmlException, IOException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTPath2DArcTo parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTPath2DArcTo parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTPath2DArcTo parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTPath2DArcTo parse(Node node) throws XmlException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTPath2DArcTo parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTPath2DArcTo parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTPath2DArcTo parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTPath2DArcTo)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

