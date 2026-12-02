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
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrVal;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTStrData
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTStrData.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctstrdatad58btype");

    public CTUnsignedInt getPtCount();

    public boolean isSetPtCount();

    public void setPtCount(CTUnsignedInt var1);

    public CTUnsignedInt addNewPtCount();

    public void unsetPtCount();

    public List<CTStrVal> getPtList();

    public CTStrVal[] getPtArray();

    public CTStrVal getPtArray(int var1);

    public int sizeOfPtArray();

    public void setPtArray(CTStrVal[] var1);

    public void setPtArray(int var1, CTStrVal var2);

    public CTStrVal insertNewPt(int var1);

    public CTStrVal addNewPt();

    public void removePt(int var1);

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public static final class Factory {
        public static CTStrData newInstance() {
            return (CTStrData)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTStrData newInstance(XmlOptions xmlOptions) {
            return (CTStrData)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTStrData parse(String string) throws XmlException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTStrData parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTStrData parse(File file) throws XmlException, IOException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTStrData parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTStrData parse(URL uRL) throws XmlException, IOException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTStrData parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTStrData parse(InputStream inputStream) throws XmlException, IOException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTStrData parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTStrData parse(Reader reader) throws XmlException, IOException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTStrData parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTStrData parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTStrData parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTStrData parse(Node node) throws XmlException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTStrData parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTStrData parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTStrData parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTStrData)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

