/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAttr
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAttr;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTSmartTagPr
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSmartTagPr.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctsmarttagprf715type");

    public List<CTAttr> getAttrList();

    public CTAttr[] getAttrArray();

    public CTAttr getAttrArray(int var1);

    public int sizeOfAttrArray();

    public void setAttrArray(CTAttr[] var1);

    public void setAttrArray(int var1, CTAttr var2);

    public CTAttr insertNewAttr(int var1);

    public CTAttr addNewAttr();

    public void removeAttr(int var1);

    public static final class Factory {
        public static CTSmartTagPr newInstance() {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSmartTagPr newInstance(XmlOptions xmlOptions) {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSmartTagPr parse(String string) throws XmlException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSmartTagPr parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSmartTagPr parse(File file) throws XmlException, IOException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSmartTagPr parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSmartTagPr parse(URL uRL) throws XmlException, IOException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSmartTagPr parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSmartTagPr parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSmartTagPr parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSmartTagPr parse(Reader reader) throws XmlException, IOException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSmartTagPr parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSmartTagPr parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSmartTagPr parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSmartTagPr parse(Node node) throws XmlException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSmartTagPr parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSmartTagPr parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSmartTagPr parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSmartTagPr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

