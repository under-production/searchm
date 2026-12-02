/*
 * Decompiled with CFR 0.152.
 */
package schemasMicrosoftComVml;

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

public interface STTrueFalse
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STTrueFalse.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("sttruefalse4ab9type");
    public static final Enum T = Enum.forString("t");
    public static final Enum F = Enum.forString("f");
    public static final Enum TRUE = Enum.forString("true");
    public static final Enum FALSE = Enum.forString("false");
    public static final int INT_T = 1;
    public static final int INT_F = 2;
    public static final int INT_TRUE = 3;
    public static final int INT_FALSE = 4;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STTrueFalse newValue(Object object) {
            return (STTrueFalse)type.newValue(object);
        }

        public static STTrueFalse newInstance() {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STTrueFalse newInstance(XmlOptions xmlOptions) {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STTrueFalse parse(String string) throws XmlException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STTrueFalse parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STTrueFalse parse(File file) throws XmlException, IOException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STTrueFalse parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STTrueFalse parse(URL uRL) throws XmlException, IOException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STTrueFalse parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STTrueFalse parse(InputStream inputStream) throws XmlException, IOException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STTrueFalse parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STTrueFalse parse(Reader reader) throws XmlException, IOException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STTrueFalse parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STTrueFalse parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STTrueFalse parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STTrueFalse parse(Node node) throws XmlException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STTrueFalse parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STTrueFalse parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STTrueFalse parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STTrueFalse)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_T = 1;
        static final int INT_F = 2;
        static final int INT_TRUE = 3;
        static final int INT_FALSE = 4;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("t", 1), new Enum("f", 2), new Enum("true", 3), new Enum("false", 4)});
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

