/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.STTextTabAlignType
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
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate32;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextTabAlignType;
import org.w3c.dom.Node;

public interface CTTextTabStop
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTextTabStop.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttexttabstopb57btype");

    public int getPos();

    public STCoordinate32 xgetPos();

    public boolean isSetPos();

    public void setPos(int var1);

    public void xsetPos(STCoordinate32 var1);

    public void unsetPos();

    public STTextTabAlignType.Enum getAlgn();

    public STTextTabAlignType xgetAlgn();

    public boolean isSetAlgn();

    public void setAlgn(STTextTabAlignType.Enum var1);

    public void xsetAlgn(STTextTabAlignType var1);

    public void unsetAlgn();

    public static final class Factory {
        public static CTTextTabStop newInstance() {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTextTabStop newInstance(XmlOptions xmlOptions) {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTextTabStop parse(String string) throws XmlException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTextTabStop parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTextTabStop parse(File file) throws XmlException, IOException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTextTabStop parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTextTabStop parse(URL uRL) throws XmlException, IOException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTextTabStop parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTextTabStop parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTextTabStop parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTextTabStop parse(Reader reader) throws XmlException, IOException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTextTabStop parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTextTabStop parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTextTabStop parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTextTabStop parse(Node node) throws XmlException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTextTabStop parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTextTabStop parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTextTabStop parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTextTabStop)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

