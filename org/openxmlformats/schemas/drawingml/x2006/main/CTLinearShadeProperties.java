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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveFixedAngle;
import org.w3c.dom.Node;

public interface CTLinearShadeProperties
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTLinearShadeProperties.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctlinearshadeproperties7f0ctype");

    public int getAng();

    public STPositiveFixedAngle xgetAng();

    public boolean isSetAng();

    public void setAng(int var1);

    public void xsetAng(STPositiveFixedAngle var1);

    public void unsetAng();

    public boolean getScaled();

    public XmlBoolean xgetScaled();

    public boolean isSetScaled();

    public void setScaled(boolean var1);

    public void xsetScaled(XmlBoolean var1);

    public void unsetScaled();

    public static final class Factory {
        public static CTLinearShadeProperties newInstance() {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTLinearShadeProperties newInstance(XmlOptions xmlOptions) {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTLinearShadeProperties parse(String string) throws XmlException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTLinearShadeProperties parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTLinearShadeProperties parse(File file) throws XmlException, IOException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTLinearShadeProperties parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTLinearShadeProperties parse(URL uRL) throws XmlException, IOException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTLinearShadeProperties parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTLinearShadeProperties parse(InputStream inputStream) throws XmlException, IOException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTLinearShadeProperties parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTLinearShadeProperties parse(Reader reader) throws XmlException, IOException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTLinearShadeProperties parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTLinearShadeProperties parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTLinearShadeProperties parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTLinearShadeProperties parse(Node node) throws XmlException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTLinearShadeProperties parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTLinearShadeProperties parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTLinearShadeProperties parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTLinearShadeProperties)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

