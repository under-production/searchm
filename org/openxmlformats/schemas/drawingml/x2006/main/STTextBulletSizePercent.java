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
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.w3c.dom.Node;

public interface STTextBulletSizePercent
extends STPercentage {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STTextBulletSizePercent.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("sttextbulletsizepercentb516type");

    public static final class Factory {
        public static STTextBulletSizePercent newValue(Object object) {
            return (STTextBulletSizePercent)type.newValue(object);
        }

        public static STTextBulletSizePercent newInstance() {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STTextBulletSizePercent newInstance(XmlOptions xmlOptions) {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STTextBulletSizePercent parse(String string) throws XmlException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STTextBulletSizePercent parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STTextBulletSizePercent parse(File file) throws XmlException, IOException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STTextBulletSizePercent parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STTextBulletSizePercent parse(URL uRL) throws XmlException, IOException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STTextBulletSizePercent parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STTextBulletSizePercent parse(InputStream inputStream) throws XmlException, IOException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STTextBulletSizePercent parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STTextBulletSizePercent parse(Reader reader) throws XmlException, IOException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STTextBulletSizePercent parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STTextBulletSizePercent parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STTextBulletSizePercent parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STTextBulletSizePercent parse(Node node) throws XmlException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STTextBulletSizePercent parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STTextBulletSizePercent parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STTextBulletSizePercent parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STTextBulletSizePercent)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

