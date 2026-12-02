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

public interface STOnOff
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STOnOff.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stonofffcd2type");
    public static final Enum TRUE = Enum.forString("true");
    public static final Enum FALSE = Enum.forString("false");
    public static final Enum ON = Enum.forString("on");
    public static final Enum OFF = Enum.forString("off");
    public static final Enum X_0 = Enum.forString("0");
    public static final Enum X_1 = Enum.forString("1");
    public static final int INT_TRUE = 1;
    public static final int INT_FALSE = 2;
    public static final int INT_ON = 3;
    public static final int INT_OFF = 4;
    public static final int INT_X_0 = 5;
    public static final int INT_X_1 = 6;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STOnOff newValue(Object object) {
            return (STOnOff)type.newValue(object);
        }

        public static STOnOff newInstance() {
            return (STOnOff)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STOnOff newInstance(XmlOptions xmlOptions) {
            return (STOnOff)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STOnOff parse(String string) throws XmlException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STOnOff parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STOnOff parse(File file) throws XmlException, IOException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STOnOff parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STOnOff parse(URL uRL) throws XmlException, IOException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STOnOff parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STOnOff parse(InputStream inputStream) throws XmlException, IOException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STOnOff parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STOnOff parse(Reader reader) throws XmlException, IOException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STOnOff parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STOnOff parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STOnOff parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STOnOff parse(Node node) throws XmlException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STOnOff parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STOnOff parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STOnOff parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STOnOff)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_TRUE = 1;
        static final int INT_FALSE = 2;
        static final int INT_ON = 3;
        static final int INT_OFF = 4;
        static final int INT_X_0 = 5;
        static final int INT_X_1 = 6;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("true", 1), new Enum("false", 2), new Enum("on", 3), new Enum("off", 4), new Enum("0", 5), new Enum("1", 6)});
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

