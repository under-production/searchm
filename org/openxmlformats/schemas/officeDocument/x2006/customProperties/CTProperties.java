/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.officeDocument.x2006.customProperties;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.officeDocument.x2006.customProperties.CTProperty;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTProperties
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTProperties.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctproperties2c18type");

    public List<CTProperty> getPropertyList();

    public CTProperty[] getPropertyArray();

    public CTProperty getPropertyArray(int var1);

    public int sizeOfPropertyArray();

    public void setPropertyArray(CTProperty[] var1);

    public void setPropertyArray(int var1, CTProperty var2);

    public CTProperty insertNewProperty(int var1);

    public CTProperty addNewProperty();

    public void removeProperty(int var1);

    public static final class Factory {
        public static CTProperties newInstance() {
            return (CTProperties)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTProperties newInstance(XmlOptions xmlOptions) {
            return (CTProperties)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTProperties parse(String string) throws XmlException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTProperties parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTProperties parse(File file) throws XmlException, IOException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTProperties parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTProperties parse(URL uRL) throws XmlException, IOException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTProperties parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTProperties parse(InputStream inputStream) throws XmlException, IOException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTProperties parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTProperties parse(Reader reader) throws XmlException, IOException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTProperties parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTProperties parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTProperties parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTProperties parse(Node node) throws XmlException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTProperties parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTProperties parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTProperties parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTProperties)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

