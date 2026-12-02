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

public interface STTextAlignment
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STTextAlignment.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("sttextalignment316ctype");
    public static final Enum TOP = Enum.forString("top");
    public static final Enum CENTER = Enum.forString("center");
    public static final Enum BASELINE = Enum.forString("baseline");
    public static final Enum BOTTOM = Enum.forString("bottom");
    public static final Enum AUTO = Enum.forString("auto");
    public static final int INT_TOP = 1;
    public static final int INT_CENTER = 2;
    public static final int INT_BASELINE = 3;
    public static final int INT_BOTTOM = 4;
    public static final int INT_AUTO = 5;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STTextAlignment newValue(Object object) {
            return (STTextAlignment)type.newValue(object);
        }

        public static STTextAlignment newInstance() {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STTextAlignment newInstance(XmlOptions xmlOptions) {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STTextAlignment parse(String string) throws XmlException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STTextAlignment parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STTextAlignment parse(File file) throws XmlException, IOException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STTextAlignment parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STTextAlignment parse(URL uRL) throws XmlException, IOException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STTextAlignment parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STTextAlignment parse(InputStream inputStream) throws XmlException, IOException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STTextAlignment parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STTextAlignment parse(Reader reader) throws XmlException, IOException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STTextAlignment parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STTextAlignment parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STTextAlignment parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STTextAlignment parse(Node node) throws XmlException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STTextAlignment parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STTextAlignment parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STTextAlignment parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STTextAlignment)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_TOP = 1;
        static final int INT_CENTER = 2;
        static final int INT_BASELINE = 3;
        static final int INT_BOTTOM = 4;
        static final int INT_AUTO = 5;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("top", 1), new Enum("center", 2), new Enum("baseline", 3), new Enum("bottom", 4), new Enum("auto", 5)});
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

