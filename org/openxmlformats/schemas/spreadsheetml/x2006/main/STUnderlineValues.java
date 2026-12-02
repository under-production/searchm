/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface STUnderlineValues
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STUnderlineValues.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stunderlinevaluesb6ddtype");
    public static final Enum SINGLE = Enum.forString("single");
    public static final Enum DOUBLE = Enum.forString("double");
    public static final Enum SINGLE_ACCOUNTING = Enum.forString("singleAccounting");
    public static final Enum DOUBLE_ACCOUNTING = Enum.forString("doubleAccounting");
    public static final Enum NONE = Enum.forString("none");
    public static final int INT_SINGLE = 1;
    public static final int INT_DOUBLE = 2;
    public static final int INT_SINGLE_ACCOUNTING = 3;
    public static final int INT_DOUBLE_ACCOUNTING = 4;
    public static final int INT_NONE = 5;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STUnderlineValues newValue(Object object) {
            return (STUnderlineValues)type.newValue(object);
        }

        public static STUnderlineValues newInstance() {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STUnderlineValues newInstance(XmlOptions xmlOptions) {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STUnderlineValues parse(String string) throws XmlException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STUnderlineValues parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STUnderlineValues parse(File file) throws XmlException, IOException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STUnderlineValues parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STUnderlineValues parse(URL uRL) throws XmlException, IOException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STUnderlineValues parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STUnderlineValues parse(InputStream inputStream) throws XmlException, IOException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STUnderlineValues parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STUnderlineValues parse(Reader reader) throws XmlException, IOException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STUnderlineValues parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STUnderlineValues parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STUnderlineValues parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STUnderlineValues parse(Node node) throws XmlException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STUnderlineValues parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STUnderlineValues parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STUnderlineValues parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STUnderlineValues)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_SINGLE = 1;
        static final int INT_DOUBLE = 2;
        static final int INT_SINGLE_ACCOUNTING = 3;
        static final int INT_DOUBLE_ACCOUNTING = 4;
        static final int INT_NONE = 5;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("single", 1), new Enum("double", 2), new Enum("singleAccounting", 3), new Enum("doubleAccounting", 4), new Enum("none", 5)});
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

