/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideMaster;
import org.w3c.dom.Node;

public interface SldMasterDocument
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(SldMasterDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("sldmaster5156doctype");

    public CTSlideMaster getSldMaster();

    public void setSldMaster(CTSlideMaster var1);

    public CTSlideMaster addNewSldMaster();

    public static final class Factory {
        public static SldMasterDocument newInstance() {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static SldMasterDocument newInstance(XmlOptions xmlOptions) {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static SldMasterDocument parse(String string) throws XmlException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static SldMasterDocument parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static SldMasterDocument parse(File file) throws XmlException, IOException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static SldMasterDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static SldMasterDocument parse(URL uRL) throws XmlException, IOException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static SldMasterDocument parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static SldMasterDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static SldMasterDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static SldMasterDocument parse(Reader reader) throws XmlException, IOException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static SldMasterDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static SldMasterDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static SldMasterDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static SldMasterDocument parse(Node node) throws XmlException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static SldMasterDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static SldMasterDocument parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static SldMasterDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (SldMasterDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

