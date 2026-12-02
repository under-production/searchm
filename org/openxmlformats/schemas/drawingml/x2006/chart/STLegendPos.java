/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.chart;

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

public interface STLegendPos
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STLegendPos.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stlegendposc14ftype");
    public static final Enum B = Enum.forString("b");
    public static final Enum TR = Enum.forString("tr");
    public static final Enum L = Enum.forString("l");
    public static final Enum R = Enum.forString("r");
    public static final Enum T = Enum.forString("t");
    public static final int INT_B = 1;
    public static final int INT_TR = 2;
    public static final int INT_L = 3;
    public static final int INT_R = 4;
    public static final int INT_T = 5;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STLegendPos newValue(Object object) {
            return (STLegendPos)type.newValue(object);
        }

        public static STLegendPos newInstance() {
            return (STLegendPos)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STLegendPos newInstance(XmlOptions xmlOptions) {
            return (STLegendPos)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STLegendPos parse(String string) throws XmlException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STLegendPos parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STLegendPos parse(File file) throws XmlException, IOException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STLegendPos parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STLegendPos parse(URL uRL) throws XmlException, IOException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STLegendPos parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STLegendPos parse(InputStream inputStream) throws XmlException, IOException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STLegendPos parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STLegendPos parse(Reader reader) throws XmlException, IOException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STLegendPos parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STLegendPos parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STLegendPos parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STLegendPos parse(Node node) throws XmlException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STLegendPos parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STLegendPos parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STLegendPos parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STLegendPos)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_B = 1;
        static final int INT_TR = 2;
        static final int INT_L = 3;
        static final int INT_R = 4;
        static final int INT_T = 5;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("b", 1), new Enum("tr", 2), new Enum("l", 3), new Enum("r", 4), new Enum("t", 5)});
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

