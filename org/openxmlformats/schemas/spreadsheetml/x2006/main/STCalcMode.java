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

public interface STCalcMode
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STCalcMode.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stcalcmode5e71type");
    public static final Enum MANUAL = Enum.forString("manual");
    public static final Enum AUTO = Enum.forString("auto");
    public static final Enum AUTO_NO_TABLE = Enum.forString("autoNoTable");
    public static final int INT_MANUAL = 1;
    public static final int INT_AUTO = 2;
    public static final int INT_AUTO_NO_TABLE = 3;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STCalcMode newValue(Object object) {
            return (STCalcMode)type.newValue(object);
        }

        public static STCalcMode newInstance() {
            return (STCalcMode)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STCalcMode newInstance(XmlOptions xmlOptions) {
            return (STCalcMode)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STCalcMode parse(String string) throws XmlException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STCalcMode parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STCalcMode parse(File file) throws XmlException, IOException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STCalcMode parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STCalcMode parse(URL uRL) throws XmlException, IOException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STCalcMode parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STCalcMode parse(InputStream inputStream) throws XmlException, IOException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STCalcMode parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STCalcMode parse(Reader reader) throws XmlException, IOException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STCalcMode parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STCalcMode parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STCalcMode parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STCalcMode parse(Node node) throws XmlException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STCalcMode parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STCalcMode parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STCalcMode parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STCalcMode)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_MANUAL = 1;
        static final int INT_AUTO = 2;
        static final int INT_AUTO_NO_TABLE = 3;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("manual", 1), new Enum("auto", 2), new Enum("autoNoTable", 3)});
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

