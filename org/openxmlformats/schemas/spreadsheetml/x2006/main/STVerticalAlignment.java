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

public interface STVerticalAlignment
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STVerticalAlignment.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stverticalalignmentd35ctype");
    public static final Enum TOP = Enum.forString("top");
    public static final Enum CENTER = Enum.forString("center");
    public static final Enum BOTTOM = Enum.forString("bottom");
    public static final Enum JUSTIFY = Enum.forString("justify");
    public static final Enum DISTRIBUTED = Enum.forString("distributed");
    public static final int INT_TOP = 1;
    public static final int INT_CENTER = 2;
    public static final int INT_BOTTOM = 3;
    public static final int INT_JUSTIFY = 4;
    public static final int INT_DISTRIBUTED = 5;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STVerticalAlignment newValue(Object object) {
            return (STVerticalAlignment)type.newValue(object);
        }

        public static STVerticalAlignment newInstance() {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STVerticalAlignment newInstance(XmlOptions xmlOptions) {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STVerticalAlignment parse(String string) throws XmlException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STVerticalAlignment parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STVerticalAlignment parse(File file) throws XmlException, IOException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STVerticalAlignment parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STVerticalAlignment parse(URL uRL) throws XmlException, IOException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STVerticalAlignment parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STVerticalAlignment parse(InputStream inputStream) throws XmlException, IOException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STVerticalAlignment parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STVerticalAlignment parse(Reader reader) throws XmlException, IOException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STVerticalAlignment parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STVerticalAlignment parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STVerticalAlignment parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STVerticalAlignment parse(Node node) throws XmlException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STVerticalAlignment parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STVerticalAlignment parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STVerticalAlignment parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STVerticalAlignment)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_BOTTOM = 3;
        static final int INT_JUSTIFY = 4;
        static final int INT_DISTRIBUTED = 5;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("top", 1), new Enum("center", 2), new Enum("bottom", 3), new Enum("justify", 4), new Enum("distributed", 5)});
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

