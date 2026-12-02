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
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

public interface STPathShadeType
extends XmlToken {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STPathShadeType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stpathshadetype93c3type");
    public static final Enum SHAPE = Enum.forString("shape");
    public static final Enum CIRCLE = Enum.forString("circle");
    public static final Enum RECT = Enum.forString("rect");
    public static final int INT_SHAPE = 1;
    public static final int INT_CIRCLE = 2;
    public static final int INT_RECT = 3;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STPathShadeType newValue(Object object) {
            return (STPathShadeType)type.newValue(object);
        }

        public static STPathShadeType newInstance() {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STPathShadeType newInstance(XmlOptions xmlOptions) {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STPathShadeType parse(String string) throws XmlException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STPathShadeType parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STPathShadeType parse(File file) throws XmlException, IOException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STPathShadeType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STPathShadeType parse(URL uRL) throws XmlException, IOException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STPathShadeType parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STPathShadeType parse(InputStream inputStream) throws XmlException, IOException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STPathShadeType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STPathShadeType parse(Reader reader) throws XmlException, IOException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STPathShadeType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STPathShadeType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STPathShadeType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STPathShadeType parse(Node node) throws XmlException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STPathShadeType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STPathShadeType parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STPathShadeType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STPathShadeType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_SHAPE = 1;
        static final int INT_CIRCLE = 2;
        static final int INT_RECT = 3;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("shape", 1), new Enum("circle", 2), new Enum("rect", 3)});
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

