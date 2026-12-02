/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBreak;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTPageBreak
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTPageBreak.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctpagebreakeb4ftype");

    public List<CTBreak> getBrkList();

    public CTBreak[] getBrkArray();

    public CTBreak getBrkArray(int var1);

    public int sizeOfBrkArray();

    public void setBrkArray(CTBreak[] var1);

    public void setBrkArray(int var1, CTBreak var2);

    public CTBreak insertNewBrk(int var1);

    public CTBreak addNewBrk();

    public void removeBrk(int var1);

    public long getCount();

    public XmlUnsignedInt xgetCount();

    public boolean isSetCount();

    public void setCount(long var1);

    public void xsetCount(XmlUnsignedInt var1);

    public void unsetCount();

    public long getManualBreakCount();

    public XmlUnsignedInt xgetManualBreakCount();

    public boolean isSetManualBreakCount();

    public void setManualBreakCount(long var1);

    public void xsetManualBreakCount(XmlUnsignedInt var1);

    public void unsetManualBreakCount();

    public static final class Factory {
        public static CTPageBreak newInstance() {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTPageBreak newInstance(XmlOptions xmlOptions) {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTPageBreak parse(String string) throws XmlException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTPageBreak parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTPageBreak parse(File file) throws XmlException, IOException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTPageBreak parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTPageBreak parse(URL uRL) throws XmlException, IOException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTPageBreak parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTPageBreak parse(InputStream inputStream) throws XmlException, IOException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTPageBreak parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTPageBreak parse(Reader reader) throws XmlException, IOException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTPageBreak parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTPageBreak parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTPageBreak parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTPageBreak parse(Node node) throws XmlException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTPageBreak parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTPageBreak parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTPageBreak parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTPageBreak)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

