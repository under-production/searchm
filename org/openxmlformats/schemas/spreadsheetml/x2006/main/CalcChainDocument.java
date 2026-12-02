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
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalcChain;
import org.w3c.dom.Node;

public interface CalcChainDocument
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CalcChainDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("calcchainfc37doctype");

    public CTCalcChain getCalcChain();

    public void setCalcChain(CTCalcChain var1);

    public CTCalcChain addNewCalcChain();

    public static final class Factory {
        public static CalcChainDocument newInstance() {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CalcChainDocument newInstance(XmlOptions xmlOptions) {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CalcChainDocument parse(String string) throws XmlException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CalcChainDocument parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CalcChainDocument parse(File file) throws XmlException, IOException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CalcChainDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CalcChainDocument parse(URL uRL) throws XmlException, IOException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CalcChainDocument parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CalcChainDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CalcChainDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CalcChainDocument parse(Reader reader) throws XmlException, IOException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CalcChainDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CalcChainDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CalcChainDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CalcChainDocument parse(Node node) throws XmlException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CalcChainDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CalcChainDocument parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CalcChainDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CalcChainDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

