/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

public interface STBrType
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STBrType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stbrtypeb52etype");
    public static final Enum PAGE = Enum.forString("page");
    public static final Enum COLUMN = Enum.forString("column");
    public static final Enum TEXT_WRAPPING = Enum.forString("textWrapping");
    public static final int INT_PAGE = 1;
    public static final int INT_COLUMN = 2;
    public static final int INT_TEXT_WRAPPING = 3;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STBrType newValue(Object object) {
            return (STBrType)type.newValue(object);
        }

        public static STBrType newInstance() {
            return (STBrType)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STBrType newInstance(XmlOptions xmlOptions) {
            return (STBrType)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STBrType parse(String string) throws XmlException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STBrType parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STBrType parse(File file) throws XmlException, IOException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STBrType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STBrType parse(URL uRL) throws XmlException, IOException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STBrType parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STBrType parse(InputStream inputStream) throws XmlException, IOException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STBrType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STBrType parse(Reader reader) throws XmlException, IOException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STBrType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STBrType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STBrType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STBrType parse(Node node) throws XmlException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STBrType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STBrType parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STBrType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STBrType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

    public static final class Enum
    extends StringEnumAbstractBase {
        static final int INT_PAGE = 1;
        static final int INT_COLUMN = 2;
        static final int INT_TEXT_WRAPPING = 3;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("page", 1), new Enum("column", 2), new Enum("textWrapping", 3)});
        private static final long serialVersionUID = 1L;

        public static Enum forString(String string) {
            return (Enum)table.forString(string);
        }

        public static Enum forInt(int n) {
            return (Enum)table.forInt(n);
        }

        private Enum(String string, int n) {
            super(string, n);
        }

        private Object readResolve() {
            return Enum.forInt(this.intValue());
        }
    }
}

