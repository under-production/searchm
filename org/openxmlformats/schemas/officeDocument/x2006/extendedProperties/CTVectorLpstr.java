/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties;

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
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTVector;
import org.w3c.dom.Node;

public interface CTVectorLpstr
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTVectorLpstr.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctvectorlpstr9b1dtype");

    public CTVector getVector();

    public void setVector(CTVector var1);

    public CTVector addNewVector();

    public static final class Factory {
        public static CTVectorLpstr newInstance() {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTVectorLpstr newInstance(XmlOptions xmlOptions) {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTVectorLpstr parse(String string) throws XmlException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTVectorLpstr parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTVectorLpstr parse(File file) throws XmlException, IOException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTVectorLpstr parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTVectorLpstr parse(URL uRL) throws XmlException, IOException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTVectorLpstr parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTVectorLpstr parse(InputStream inputStream) throws XmlException, IOException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTVectorLpstr parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTVectorLpstr parse(Reader reader) throws XmlException, IOException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTVectorLpstr parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTVectorLpstr parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTVectorLpstr parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTVectorLpstr parse(Node node) throws XmlException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTVectorLpstr parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTVectorLpstr parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTVectorLpstr parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTVectorLpstr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

