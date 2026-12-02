/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.chart;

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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.chart.STXstring;
import org.w3c.dom.Node;

public interface CTNumVal
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTNumVal.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctnumval2fe1type");

    public String getV();

    public STXstring xgetV();

    public void setV(String var1);

    public void xsetV(STXstring var1);

    public long getIdx();

    public XmlUnsignedInt xgetIdx();

    public void setIdx(long var1);

    public void xsetIdx(XmlUnsignedInt var1);

    public String getFormatCode();

    public STXstring xgetFormatCode();

    public boolean isSetFormatCode();

    public void setFormatCode(String var1);

    public void xsetFormatCode(STXstring var1);

    public void unsetFormatCode();

    public static final class Factory {
        public static CTNumVal newInstance() {
            return (CTNumVal)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTNumVal newInstance(XmlOptions xmlOptions) {
            return (CTNumVal)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTNumVal parse(String string) throws XmlException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTNumVal parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTNumVal parse(File file) throws XmlException, IOException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTNumVal parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTNumVal parse(URL uRL) throws XmlException, IOException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTNumVal parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTNumVal parse(InputStream inputStream) throws XmlException, IOException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTNumVal parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTNumVal parse(Reader reader) throws XmlException, IOException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTNumVal parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTNumVal parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTNumVal parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTNumVal parse(Node node) throws XmlException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTNumVal parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTNumVal parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTNumVal parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTNumVal)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

