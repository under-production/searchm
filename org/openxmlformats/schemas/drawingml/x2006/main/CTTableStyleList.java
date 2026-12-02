/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.STGuid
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
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.STGuid;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTTableStyleList
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTableStyleList.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttablestylelist4bdctype");

    public List<CTTableStyle> getTblStyleList();

    public CTTableStyle[] getTblStyleArray();

    public CTTableStyle getTblStyleArray(int var1);

    public int sizeOfTblStyleArray();

    public void setTblStyleArray(CTTableStyle[] var1);

    public void setTblStyleArray(int var1, CTTableStyle var2);

    public CTTableStyle insertNewTblStyle(int var1);

    public CTTableStyle addNewTblStyle();

    public void removeTblStyle(int var1);

    public String getDef();

    public STGuid xgetDef();

    public void setDef(String var1);

    public void xsetDef(STGuid var1);

    public static final class Factory {
        public static CTTableStyleList newInstance() {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTableStyleList newInstance(XmlOptions xmlOptions) {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTableStyleList parse(String string) throws XmlException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTableStyleList parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTableStyleList parse(File file) throws XmlException, IOException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTableStyleList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTableStyleList parse(URL uRL) throws XmlException, IOException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTableStyleList parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTableStyleList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTableStyleList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTableStyleList parse(Reader reader) throws XmlException, IOException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTableStyleList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTableStyleList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTableStyleList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTableStyleList parse(Node node) throws XmlException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTableStyleList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTableStyleList parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTableStyleList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTableStyleList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

