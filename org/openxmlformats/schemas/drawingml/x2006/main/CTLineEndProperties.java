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
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineEndLength;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineEndType;
import org.openxmlformats.schemas.drawingml.x2006.main.STLineEndWidth;
import org.w3c.dom.Node;

public interface CTLineEndProperties
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTLineEndProperties.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctlineendproperties8acbtype");

    public STLineEndType.Enum getType();

    public STLineEndType xgetType();

    public boolean isSetType();

    public void setType(STLineEndType.Enum var1);

    public void xsetType(STLineEndType var1);

    public void unsetType();

    public STLineEndWidth.Enum getW();

    public STLineEndWidth xgetW();

    public boolean isSetW();

    public void setW(STLineEndWidth.Enum var1);

    public void xsetW(STLineEndWidth var1);

    public void unsetW();

    public STLineEndLength.Enum getLen();

    public STLineEndLength xgetLen();

    public boolean isSetLen();

    public void setLen(STLineEndLength.Enum var1);

    public void xsetLen(STLineEndLength var1);

    public void unsetLen();

    public static final class Factory {
        public static CTLineEndProperties newInstance() {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTLineEndProperties newInstance(XmlOptions xmlOptions) {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTLineEndProperties parse(String string) throws XmlException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTLineEndProperties parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTLineEndProperties parse(File file) throws XmlException, IOException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTLineEndProperties parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTLineEndProperties parse(URL uRL) throws XmlException, IOException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTLineEndProperties parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTLineEndProperties parse(InputStream inputStream) throws XmlException, IOException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTLineEndProperties parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTLineEndProperties parse(Reader reader) throws XmlException, IOException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTLineEndProperties parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTLineEndProperties parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTLineEndProperties parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTLineEndProperties parse(Node node) throws XmlException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTLineEndProperties parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTLineEndProperties parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTLineEndProperties parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTLineEndProperties)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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
}

