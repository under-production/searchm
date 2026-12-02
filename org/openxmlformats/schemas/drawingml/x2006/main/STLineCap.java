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

public interface STLineCap
extends XmlToken {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STLineCap.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stlinecapcddftype");
    public static final Enum RND = Enum.forString("rnd");
    public static final Enum SQ = Enum.forString("sq");
    public static final Enum FLAT = Enum.forString("flat");
    public static final int INT_RND = 1;
    public static final int INT_SQ = 2;
    public static final int INT_FLAT = 3;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STLineCap newValue(Object object) {
            return (STLineCap)type.newValue(object);
        }

        public static STLineCap newInstance() {
            return (STLineCap)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STLineCap newInstance(XmlOptions xmlOptions) {
            return (STLineCap)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STLineCap parse(String string) throws XmlException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STLineCap parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STLineCap parse(File file) throws XmlException, IOException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STLineCap parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STLineCap parse(URL uRL) throws XmlException, IOException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STLineCap parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STLineCap parse(InputStream inputStream) throws XmlException, IOException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STLineCap parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STLineCap parse(Reader reader) throws XmlException, IOException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STLineCap parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STLineCap parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STLineCap parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STLineCap parse(Node node) throws XmlException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STLineCap parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STLineCap parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STLineCap parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STLineCap)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_RND = 1;
        static final int INT_SQ = 2;
        static final int INT_FLAT = 3;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("rnd", 1), new Enum("sq", 2), new Enum("flat", 3)});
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

