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
import org.openxmlformats.schemas.drawingml.x2006.main.CTRelativeRect;
import org.openxmlformats.schemas.drawingml.x2006.main.STPathShadeType;
import org.w3c.dom.Node;

public interface CTPathShadeProperties
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTPathShadeProperties.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctpathshadeproperties7ccctype");

    public CTRelativeRect getFillToRect();

    public boolean isSetFillToRect();

    public void setFillToRect(CTRelativeRect var1);

    public CTRelativeRect addNewFillToRect();

    public void unsetFillToRect();

    public STPathShadeType.Enum getPath();

    public STPathShadeType xgetPath();

    public boolean isSetPath();

    public void setPath(STPathShadeType.Enum var1);

    public void xsetPath(STPathShadeType var1);

    public void unsetPath();

    public static final class Factory {
        public static CTPathShadeProperties newInstance() {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTPathShadeProperties newInstance(XmlOptions xmlOptions) {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTPathShadeProperties parse(String string) throws XmlException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTPathShadeProperties parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTPathShadeProperties parse(File file) throws XmlException, IOException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTPathShadeProperties parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTPathShadeProperties parse(URL uRL) throws XmlException, IOException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTPathShadeProperties parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTPathShadeProperties parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTPathShadeProperties parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTPathShadeProperties parse(Reader reader) throws XmlException, IOException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTPathShadeProperties parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTPathShadeProperties parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTPathShadeProperties parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTPathShadeProperties parse(Node node) throws XmlException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTPathShadeProperties parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTPathShadeProperties parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTPathShadeProperties parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTPathShadeProperties)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

