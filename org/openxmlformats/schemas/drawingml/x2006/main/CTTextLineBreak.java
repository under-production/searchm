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
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.w3c.dom.Node;

public interface CTTextLineBreak
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTextLineBreak.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttextlinebreak932ftype");

    public CTTextCharacterProperties getRPr();

    public boolean isSetRPr();

    public void setRPr(CTTextCharacterProperties var1);

    public CTTextCharacterProperties addNewRPr();

    public void unsetRPr();

    public static final class Factory {
        public static CTTextLineBreak newInstance() {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTextLineBreak newInstance(XmlOptions xmlOptions) {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTextLineBreak parse(String string) throws XmlException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTextLineBreak parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTextLineBreak parse(File file) throws XmlException, IOException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTextLineBreak parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTextLineBreak parse(URL uRL) throws XmlException, IOException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTextLineBreak parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTextLineBreak parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTextLineBreak parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTextLineBreak parse(Reader reader) throws XmlException, IOException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTextLineBreak parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTextLineBreak parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTextLineBreak parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTextLineBreak parse(Node node) throws XmlException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTextLineBreak parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTextLineBreak parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTextLineBreak parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTextLineBreak)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

