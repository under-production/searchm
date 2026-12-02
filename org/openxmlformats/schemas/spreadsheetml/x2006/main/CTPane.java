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
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellRef;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPane;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPaneState;
import org.w3c.dom.Node;

public interface CTPane
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTPane.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctpaneaab1type");

    public double getXSplit();

    public XmlDouble xgetXSplit();

    public boolean isSetXSplit();

    public void setXSplit(double var1);

    public void xsetXSplit(XmlDouble var1);

    public void unsetXSplit();

    public double getYSplit();

    public XmlDouble xgetYSplit();

    public boolean isSetYSplit();

    public void setYSplit(double var1);

    public void xsetYSplit(XmlDouble var1);

    public void unsetYSplit();

    public String getTopLeftCell();

    public STCellRef xgetTopLeftCell();

    public boolean isSetTopLeftCell();

    public void setTopLeftCell(String var1);

    public void xsetTopLeftCell(STCellRef var1);

    public void unsetTopLeftCell();

    public STPane.Enum getActivePane();

    public STPane xgetActivePane();

    public boolean isSetActivePane();

    public void setActivePane(STPane.Enum var1);

    public void xsetActivePane(STPane var1);

    public void unsetActivePane();

    public STPaneState.Enum getState();

    public STPaneState xgetState();

    public boolean isSetState();

    public void setState(STPaneState.Enum var1);

    public void xsetState(STPaneState var1);

    public void unsetState();

    public static final class Factory {
        public static CTPane newInstance() {
            return (CTPane)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTPane newInstance(XmlOptions xmlOptions) {
            return (CTPane)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTPane parse(String string) throws XmlException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTPane parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTPane parse(File file) throws XmlException, IOException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTPane parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTPane parse(URL uRL) throws XmlException, IOException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTPane parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTPane parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTPane parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTPane parse(Reader reader) throws XmlException, IOException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTPane parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTPane parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTPane parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTPane parse(Node node) throws XmlException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTPane parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTPane parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTPane parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTPane)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

