/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTPolarAdjustHandle
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTXYAdjustHandle
 */
package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTPolarAdjustHandle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTXYAdjustHandle;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTAdjustHandleList
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTAdjustHandleList.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctadjusthandlelistfdb0type");

    public List<CTXYAdjustHandle> getAhXYList();

    public CTXYAdjustHandle[] getAhXYArray();

    public CTXYAdjustHandle getAhXYArray(int var1);

    public int sizeOfAhXYArray();

    public void setAhXYArray(CTXYAdjustHandle[] var1);

    public void setAhXYArray(int var1, CTXYAdjustHandle var2);

    public CTXYAdjustHandle insertNewAhXY(int var1);

    public CTXYAdjustHandle addNewAhXY();

    public void removeAhXY(int var1);

    public List<CTPolarAdjustHandle> getAhPolarList();

    public CTPolarAdjustHandle[] getAhPolarArray();

    public CTPolarAdjustHandle getAhPolarArray(int var1);

    public int sizeOfAhPolarArray();

    public void setAhPolarArray(CTPolarAdjustHandle[] var1);

    public void setAhPolarArray(int var1, CTPolarAdjustHandle var2);

    public CTPolarAdjustHandle insertNewAhPolar(int var1);

    public CTPolarAdjustHandle addNewAhPolar();

    public void removeAhPolar(int var1);

    public static final class Factory {
        public static CTAdjustHandleList newInstance() {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTAdjustHandleList newInstance(XmlOptions xmlOptions) {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTAdjustHandleList parse(String string) throws XmlException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTAdjustHandleList parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTAdjustHandleList parse(File file) throws XmlException, IOException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTAdjustHandleList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTAdjustHandleList parse(URL uRL) throws XmlException, IOException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTAdjustHandleList parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTAdjustHandleList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTAdjustHandleList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTAdjustHandleList parse(Reader reader) throws XmlException, IOException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTAdjustHandleList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTAdjustHandleList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTAdjustHandleList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTAdjustHandleList parse(Node node) throws XmlException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTAdjustHandleList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTAdjustHandleList parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTAdjustHandleList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTAdjustHandleList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

