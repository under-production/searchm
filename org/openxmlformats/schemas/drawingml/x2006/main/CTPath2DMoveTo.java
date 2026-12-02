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
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjPoint2D;
import org.w3c.dom.Node;

public interface CTPath2DMoveTo
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTPath2DMoveTo.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctpath2dmovetoa01etype");

    public CTAdjPoint2D getPt();

    public void setPt(CTAdjPoint2D var1);

    public CTAdjPoint2D addNewPt();

    public static final class Factory {
        public static CTPath2DMoveTo newInstance() {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTPath2DMoveTo newInstance(XmlOptions xmlOptions) {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTPath2DMoveTo parse(String string) throws XmlException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTPath2DMoveTo parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTPath2DMoveTo parse(File file) throws XmlException, IOException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTPath2DMoveTo parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTPath2DMoveTo parse(URL uRL) throws XmlException, IOException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTPath2DMoveTo parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTPath2DMoveTo parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTPath2DMoveTo parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTPath2DMoveTo parse(Reader reader) throws XmlException, IOException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTPath2DMoveTo parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTPath2DMoveTo parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTPath2DMoveTo parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTPath2DMoveTo parse(Node node) throws XmlException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTPath2DMoveTo parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTPath2DMoveTo parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTPath2DMoveTo parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTPath2DMoveTo)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

