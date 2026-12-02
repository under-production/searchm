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

public interface STCellFormulaType
extends XmlString {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(STCellFormulaType.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("stcellformulatypee2cdtype");
    public static final Enum NORMAL = Enum.forString("normal");
    public static final Enum ARRAY = Enum.forString("array");
    public static final Enum DATA_TABLE = Enum.forString("dataTable");
    public static final Enum SHARED = Enum.forString("shared");
    public static final int INT_NORMAL = 1;
    public static final int INT_ARRAY = 2;
    public static final int INT_DATA_TABLE = 3;
    public static final int INT_SHARED = 4;

    public StringEnumAbstractBase enumValue();

    public void set(StringEnumAbstractBase var1);

    public static final class Factory {
        public static STCellFormulaType newValue(Object object) {
            return (STCellFormulaType)type.newValue(object);
        }

        public static STCellFormulaType newInstance() {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static STCellFormulaType newInstance(XmlOptions xmlOptions) {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static STCellFormulaType parse(String string) throws XmlException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static STCellFormulaType parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static STCellFormulaType parse(File file) throws XmlException, IOException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static STCellFormulaType parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static STCellFormulaType parse(URL uRL) throws XmlException, IOException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static STCellFormulaType parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static STCellFormulaType parse(InputStream inputStream) throws XmlException, IOException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static STCellFormulaType parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static STCellFormulaType parse(Reader reader) throws XmlException, IOException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static STCellFormulaType parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static STCellFormulaType parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static STCellFormulaType parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static STCellFormulaType parse(Node node) throws XmlException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static STCellFormulaType parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static STCellFormulaType parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static STCellFormulaType parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (STCellFormulaType)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
        static final int INT_NORMAL = 1;
        static final int INT_ARRAY = 2;
        static final int INT_DATA_TABLE = 3;
        static final int INT_SHARED = 4;
        public static final StringEnumAbstractBase.Table table = new StringEnumAbstractBase.Table(new Enum[]{new Enum("normal", 1), new Enum("array", 2), new Enum("dataTable", 3), new Enum("shared", 4)});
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

