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
import org.openxmlformats.schemas.drawingml.x2006.main.STTextFontSize;
import org.w3c.dom.Node;

public interface CTTextBulletSizePoint
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTextBulletSizePoint.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttextbulletsizepointe4f1type");

    public int getVal();

    public STTextFontSize xgetVal();

    public boolean isSetVal();

    public void setVal(int var1);

    public void xsetVal(STTextFontSize var1);

    public void unsetVal();

    public static final class Factory {
        public static CTTextBulletSizePoint newInstance() {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTextBulletSizePoint newInstance(XmlOptions xmlOptions) {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTextBulletSizePoint parse(String string) throws XmlException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTextBulletSizePoint parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTextBulletSizePoint parse(File file) throws XmlException, IOException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTextBulletSizePoint parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTextBulletSizePoint parse(URL uRL) throws XmlException, IOException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTextBulletSizePoint parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTextBulletSizePoint parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTextBulletSizePoint parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTextBulletSizePoint parse(Reader reader) throws XmlException, IOException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTextBulletSizePoint parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTextBulletSizePoint parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTextBulletSizePoint parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTextBulletSizePoint parse(Node node) throws XmlException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTextBulletSizePoint parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTextBulletSizePoint parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTextBulletSizePoint parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTextBulletSizePoint)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

