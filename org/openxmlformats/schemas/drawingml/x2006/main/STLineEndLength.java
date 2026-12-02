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

public interface STLineEndLength
extends XmlToken {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STLineEndLength.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stlineendlength3f2etype");
    public static final Enum SM = Enum.forString("sm");
    public static final Enum MED = Enum.forString("med");
    public static final Enum LG = Enum.forString("lg");
    public static final int INT_SM = 1;
    public static final int INT_MED = 2;
    public static final int INT_LG = 3;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STLineEndLength newValue(Object object) {
            return (STLineEndLength)type.newValue(object);
        }

        public static STLineEndLength newInstance() {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STLineEndLength newInstance(XmlOptions xmlOptions) {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STLineEndLength parse(String string) throws XmlException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STLineEndLength parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STLineEndLength parse(File file) throws XmlException, IOException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STLineEndLength parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STLineEndLength parse(URL uRL) throws XmlException, IOException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STLineEndLength parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STLineEndLength parse(InputStream inputStream) throws XmlException, IOException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STLineEndLength parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STLineEndLength parse(Reader reader) throws XmlException, IOException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STLineEndLength parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STLineEndLength parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STLineEndLength parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STLineEndLength parse(Node node) throws XmlException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STLineEndLength parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STLineEndLength parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STLineEndLength parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STLineEndLength)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_SM = 1;
        static final int INT_MED = 2;
        static final int INT_LG = 3;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("sm", 1), new Enum("med", 2), new Enum("lg", 3)});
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

