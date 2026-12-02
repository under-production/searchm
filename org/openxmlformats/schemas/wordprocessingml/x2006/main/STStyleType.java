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

public interface STStyleType
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STStyleType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ststyletypec2b7type");
    public static final Enum PARAGRAPH = Enum.forString("paragraph");
    public static final Enum CHARACTER = Enum.forString("character");
    public static final Enum TABLE = Enum.forString("table");
    public static final Enum NUMBERING = Enum.forString("numbering");
    public static final int INT_PARAGRAPH = 1;
    public static final int INT_CHARACTER = 2;
    public static final int INT_TABLE = 3;
    public static final int INT_NUMBERING = 4;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STStyleType newValue(Object object) {
            return (STStyleType)type.newValue(object);
        }

        public static STStyleType newInstance() {
            return (STStyleType)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STStyleType newInstance(XmlOptions xmlOptions) {
            return (STStyleType)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STStyleType parse(String string) throws XmlException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STStyleType parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STStyleType parse(File file) throws XmlException, IOException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STStyleType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STStyleType parse(URL uRL) throws XmlException, IOException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STStyleType parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STStyleType parse(InputStream inputStream) throws XmlException, IOException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STStyleType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STStyleType parse(Reader reader) throws XmlException, IOException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STStyleType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STStyleType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STStyleType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STStyleType parse(Node node) throws XmlException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STStyleType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STStyleType parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STStyleType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STStyleType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_PARAGRAPH = 1;
        static final int INT_CHARACTER = 2;
        static final int INT_TABLE = 3;
        static final int INT_NUMBERING = 4;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("paragraph", 1), new Enum("character", 2), new Enum("table", 3), new Enum("numbering", 4)});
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

