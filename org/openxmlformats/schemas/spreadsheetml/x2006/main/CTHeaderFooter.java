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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STXstring;
import org.w3c.dom.Node;

public interface CTHeaderFooter
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTHeaderFooter.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctheaderfooter90d1type");

    public String getOddHeader();

    public STXstring xgetOddHeader();

    public boolean isSetOddHeader();

    public void setOddHeader(String var1);

    public void xsetOddHeader(STXstring var1);

    public void unsetOddHeader();

    public String getOddFooter();

    public STXstring xgetOddFooter();

    public boolean isSetOddFooter();

    public void setOddFooter(String var1);

    public void xsetOddFooter(STXstring var1);

    public void unsetOddFooter();

    public String getEvenHeader();

    public STXstring xgetEvenHeader();

    public boolean isSetEvenHeader();

    public void setEvenHeader(String var1);

    public void xsetEvenHeader(STXstring var1);

    public void unsetEvenHeader();

    public String getEvenFooter();

    public STXstring xgetEvenFooter();

    public boolean isSetEvenFooter();

    public void setEvenFooter(String var1);

    public void xsetEvenFooter(STXstring var1);

    public void unsetEvenFooter();

    public String getFirstHeader();

    public STXstring xgetFirstHeader();

    public boolean isSetFirstHeader();

    public void setFirstHeader(String var1);

    public void xsetFirstHeader(STXstring var1);

    public void unsetFirstHeader();

    public String getFirstFooter();

    public STXstring xgetFirstFooter();

    public boolean isSetFirstFooter();

    public void setFirstFooter(String var1);

    public void xsetFirstFooter(STXstring var1);

    public void unsetFirstFooter();

    public boolean getDifferentOddEven();

    public XmlBoolean xgetDifferentOddEven();

    public boolean isSetDifferentOddEven();

    public void setDifferentOddEven(boolean var1);

    public void xsetDifferentOddEven(XmlBoolean var1);

    public void unsetDifferentOddEven();

    public boolean getDifferentFirst();

    public XmlBoolean xgetDifferentFirst();

    public boolean isSetDifferentFirst();

    public void setDifferentFirst(boolean var1);

    public void xsetDifferentFirst(XmlBoolean var1);

    public void unsetDifferentFirst();

    public boolean getScaleWithDoc();

    public XmlBoolean xgetScaleWithDoc();

    public boolean isSetScaleWithDoc();

    public void setScaleWithDoc(boolean var1);

    public void xsetScaleWithDoc(XmlBoolean var1);

    public void unsetScaleWithDoc();

    public boolean getAlignWithMargins();

    public XmlBoolean xgetAlignWithMargins();

    public boolean isSetAlignWithMargins();

    public void setAlignWithMargins(boolean var1);

    public void xsetAlignWithMargins(XmlBoolean var1);

    public void unsetAlignWithMargins();

    public static final class Factory {
        public static CTHeaderFooter newInstance() {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTHeaderFooter newInstance(XmlOptions xmlOptions) {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTHeaderFooter parse(String string) throws XmlException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTHeaderFooter parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTHeaderFooter parse(File file) throws XmlException, IOException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTHeaderFooter parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTHeaderFooter parse(URL uRL) throws XmlException, IOException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTHeaderFooter parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTHeaderFooter parse(InputStream inputStream) throws XmlException, IOException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTHeaderFooter parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTHeaderFooter parse(Reader reader) throws XmlException, IOException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTHeaderFooter parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTHeaderFooter parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTHeaderFooter parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTHeaderFooter parse(Node node) throws XmlException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTHeaderFooter parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTHeaderFooter parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTHeaderFooter parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTHeaderFooter)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

