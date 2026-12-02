/*
 * Decompiled with CFR 0.152.
 */
package schemasMicrosoftComOfficeOffice;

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

public interface STConnectType
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STConnectType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stconnecttype97adtype");
    public static final Enum NONE = Enum.forString("none");
    public static final Enum RECT = Enum.forString("rect");
    public static final Enum SEGMENTS = Enum.forString("segments");
    public static final Enum CUSTOM = Enum.forString("custom");
    public static final int INT_NONE = 1;
    public static final int INT_RECT = 2;
    public static final int INT_SEGMENTS = 3;
    public static final int INT_CUSTOM = 4;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STConnectType newValue(Object object) {
            return (STConnectType)type.newValue(object);
        }

        public static STConnectType newInstance() {
            return (STConnectType)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STConnectType newInstance(XmlOptions xmlOptions) {
            return (STConnectType)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STConnectType parse(String string) throws XmlException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STConnectType parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STConnectType parse(File file) throws XmlException, IOException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STConnectType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STConnectType parse(URL uRL) throws XmlException, IOException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STConnectType parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STConnectType parse(InputStream inputStream) throws XmlException, IOException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STConnectType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STConnectType parse(Reader reader) throws XmlException, IOException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STConnectType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STConnectType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STConnectType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STConnectType parse(Node node) throws XmlException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STConnectType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STConnectType parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STConnectType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STConnectType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_NONE = 1;
        static final int INT_RECT = 2;
        static final int INT_SEGMENTS = 3;
        static final int INT_CUSTOM = 4;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("none", 1), new Enum("rect", 2), new Enum("segments", 3), new Enum("custom", 4)});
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

