/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList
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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumData;
import org.w3c.dom.Node;

public interface CTNumRef
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTNumRef.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctnumref062ftype");

    public String getF();

    public XmlString xgetF();

    public void setF(String var1);

    public void xsetF(XmlString var1);

    public CTNumData getNumCache();

    public boolean isSetNumCache();

    public void setNumCache(CTNumData var1);

    public CTNumData addNewNumCache();

    public void unsetNumCache();

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public static final class Factory {
        public static CTNumRef newInstance() {
            return (CTNumRef)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTNumRef newInstance(XmlOptions xmlOptions) {
            return (CTNumRef)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTNumRef parse(String string) throws XmlException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTNumRef parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTNumRef parse(File file) throws XmlException, IOException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTNumRef parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTNumRef parse(URL uRL) throws XmlException, IOException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTNumRef parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTNumRef parse(InputStream inputStream) throws XmlException, IOException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTNumRef parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTNumRef parse(Reader reader) throws XmlException, IOException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTNumRef parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTNumRef parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTNumRef parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTNumRef parse(Node node) throws XmlException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTNumRef parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTNumRef parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTNumRef parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTNumRef)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

