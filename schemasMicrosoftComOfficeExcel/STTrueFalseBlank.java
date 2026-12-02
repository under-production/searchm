/*
 * Decompiled with CFR 0.152.
 */
package schemasMicrosoftComOfficeExcel;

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

public interface STTrueFalseBlank
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STTrueFalseBlank.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("sttruefalseblanka061type");
    public static final Enum TRUE = Enum.forString("True");
    public static final Enum T = Enum.forString("t");
    public static final Enum FALSE = Enum.forString("False");
    public static final Enum F = Enum.forString("f");
    public static final Enum X = Enum.forString("");
    public static final int INT_TRUE = 1;
    public static final int INT_T = 2;
    public static final int INT_FALSE = 3;
    public static final int INT_F = 4;
    public static final int INT_X = 5;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STTrueFalseBlank newValue(Object object) {
            return (STTrueFalseBlank)type.newValue(object);
        }

        public static STTrueFalseBlank newInstance() {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STTrueFalseBlank newInstance(XmlOptions xmlOptions) {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STTrueFalseBlank parse(String string) throws XmlException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STTrueFalseBlank parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STTrueFalseBlank parse(File file) throws XmlException, IOException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STTrueFalseBlank parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STTrueFalseBlank parse(URL uRL) throws XmlException, IOException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STTrueFalseBlank parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STTrueFalseBlank parse(InputStream inputStream) throws XmlException, IOException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STTrueFalseBlank parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STTrueFalseBlank parse(Reader reader) throws XmlException, IOException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STTrueFalseBlank parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STTrueFalseBlank parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STTrueFalseBlank parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STTrueFalseBlank parse(Node node) throws XmlException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STTrueFalseBlank parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STTrueFalseBlank parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STTrueFalseBlank parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STTrueFalseBlank)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_T = 2;
        static final int INT_FALSE = 3;
        static final int INT_F = 4;
        static final int INT_X = 5;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("True", 1), new Enum("t", 2), new Enum("False", 3), new Enum("f", 4), new Enum("", 5)});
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

