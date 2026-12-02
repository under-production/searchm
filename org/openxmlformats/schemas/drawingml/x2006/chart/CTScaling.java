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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDouble;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLogBase;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTOrientation;
import org.w3c.dom.Node;

public interface CTScaling
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTScaling.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctscaling1dfftype");

    public CTLogBase getLogBase();

    public boolean isSetLogBase();

    public void setLogBase(CTLogBase var1);

    public CTLogBase addNewLogBase();

    public void unsetLogBase();

    public CTOrientation getOrientation();

    public boolean isSetOrientation();

    public void setOrientation(CTOrientation var1);

    public CTOrientation addNewOrientation();

    public void unsetOrientation();

    public CTDouble getMax();

    public boolean isSetMax();

    public void setMax(CTDouble var1);

    public CTDouble addNewMax();

    public void unsetMax();

    public CTDouble getMin();

    public boolean isSetMin();

    public void setMin(CTDouble var1);

    public CTDouble addNewMin();

    public void unsetMin();

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public static final class Factory {
        public static CTScaling newInstance() {
            return (CTScaling)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTScaling newInstance(XmlOptions xmlOptions) {
            return (CTScaling)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTScaling parse(String string) throws XmlException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTScaling parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTScaling parse(File file) throws XmlException, IOException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTScaling parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTScaling parse(URL uRL) throws XmlException, IOException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTScaling parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTScaling parse(InputStream inputStream) throws XmlException, IOException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTScaling parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTScaling parse(Reader reader) throws XmlException, IOException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTScaling parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTScaling parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTScaling parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTScaling parse(Node node) throws XmlException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTScaling parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTScaling parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTScaling parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTScaling)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

