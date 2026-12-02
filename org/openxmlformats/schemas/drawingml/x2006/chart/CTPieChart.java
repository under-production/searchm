/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTFirstSliceAng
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
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTFirstSliceAng;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPieSer;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTPieChart
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTPieChart.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctpiechartd34atype");

    public CTBoolean getVaryColors();

    public boolean isSetVaryColors();

    public void setVaryColors(CTBoolean var1);

    public CTBoolean addNewVaryColors();

    public void unsetVaryColors();

    public List<CTPieSer> getSerList();

    public CTPieSer[] getSerArray();

    public CTPieSer getSerArray(int var1);

    public int sizeOfSerArray();

    public void setSerArray(CTPieSer[] var1);

    public void setSerArray(int var1, CTPieSer var2);

    public CTPieSer insertNewSer(int var1);

    public CTPieSer addNewSer();

    public void removeSer(int var1);

    public CTDLbls getDLbls();

    public boolean isSetDLbls();

    public void setDLbls(CTDLbls var1);

    public CTDLbls addNewDLbls();

    public void unsetDLbls();

    public CTFirstSliceAng getFirstSliceAng();

    public boolean isSetFirstSliceAng();

    public void setFirstSliceAng(CTFirstSliceAng var1);

    public CTFirstSliceAng addNewFirstSliceAng();

    public void unsetFirstSliceAng();

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public static final class Factory {
        public static CTPieChart newInstance() {
            return (CTPieChart)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTPieChart newInstance(XmlOptions xmlOptions) {
            return (CTPieChart)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTPieChart parse(String string) throws XmlException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTPieChart parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTPieChart parse(File file) throws XmlException, IOException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTPieChart parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTPieChart parse(URL uRL) throws XmlException, IOException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTPieChart parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTPieChart parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTPieChart parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTPieChart parse(Reader reader) throws XmlException, IOException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTPieChart parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTPieChart parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTPieChart parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTPieChart parse(Node node) throws XmlException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTPieChart parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTPieChart parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTPieChart parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTPieChart)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

