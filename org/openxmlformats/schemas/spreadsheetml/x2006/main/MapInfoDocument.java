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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMapInfo;
import org.w3c.dom.Node;

public interface MapInfoDocument
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(MapInfoDocument.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("mapinfo5715doctype");

    public CTMapInfo getMapInfo();

    public void setMapInfo(CTMapInfo var1);

    public CTMapInfo addNewMapInfo();

    public static final class Factory {
        public static MapInfoDocument newInstance() {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static MapInfoDocument newInstance(XmlOptions xmlOptions) {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static MapInfoDocument parse(String string) throws XmlException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static MapInfoDocument parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static MapInfoDocument parse(File file) throws XmlException, IOException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static MapInfoDocument parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static MapInfoDocument parse(URL uRL) throws XmlException, IOException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static MapInfoDocument parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static MapInfoDocument parse(InputStream inputStream) throws XmlException, IOException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static MapInfoDocument parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static MapInfoDocument parse(Reader reader) throws XmlException, IOException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static MapInfoDocument parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static MapInfoDocument parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static MapInfoDocument parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static MapInfoDocument parse(Node node) throws XmlException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static MapInfoDocument parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static MapInfoDocument parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static MapInfoDocument parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (MapInfoDocument)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

