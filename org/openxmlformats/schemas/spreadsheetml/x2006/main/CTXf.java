/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList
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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellAlignment;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellProtection;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STBorderId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellStyleXfId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFillId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFontId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STNumFmtId;
import org.w3c.dom.Node;

public interface CTXf
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTXf.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctxf97f7type");

    public CTCellAlignment getAlignment();

    public boolean isSetAlignment();

    public void setAlignment(CTCellAlignment var1);

    public CTCellAlignment addNewAlignment();

    public void unsetAlignment();

    public CTCellProtection getProtection();

    public boolean isSetProtection();

    public void setProtection(CTCellProtection var1);

    public CTCellProtection addNewProtection();

    public void unsetProtection();

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public long getNumFmtId();

    public STNumFmtId xgetNumFmtId();

    public boolean isSetNumFmtId();

    public void setNumFmtId(long var1);

    public void xsetNumFmtId(STNumFmtId var1);

    public void unsetNumFmtId();

    public long getFontId();

    public STFontId xgetFontId();

    public boolean isSetFontId();

    public void setFontId(long var1);

    public void xsetFontId(STFontId var1);

    public void unsetFontId();

    public long getFillId();

    public STFillId xgetFillId();

    public boolean isSetFillId();

    public void setFillId(long var1);

    public void xsetFillId(STFillId var1);

    public void unsetFillId();

    public long getBorderId();

    public STBorderId xgetBorderId();

    public boolean isSetBorderId();

    public void setBorderId(long var1);

    public void xsetBorderId(STBorderId var1);

    public void unsetBorderId();

    public long getXfId();

    public STCellStyleXfId xgetXfId();

    public boolean isSetXfId();

    public void setXfId(long var1);

    public void xsetXfId(STCellStyleXfId var1);

    public void unsetXfId();

    public boolean getQuotePrefix();

    public XmlBoolean xgetQuotePrefix();

    public boolean isSetQuotePrefix();

    public void setQuotePrefix(boolean var1);

    public void xsetQuotePrefix(XmlBoolean var1);

    public void unsetQuotePrefix();

    public boolean getPivotButton();

    public XmlBoolean xgetPivotButton();

    public boolean isSetPivotButton();

    public void setPivotButton(boolean var1);

    public void xsetPivotButton(XmlBoolean var1);

    public void unsetPivotButton();

    public boolean getApplyNumberFormat();

    public XmlBoolean xgetApplyNumberFormat();

    public boolean isSetApplyNumberFormat();

    public void setApplyNumberFormat(boolean var1);

    public void xsetApplyNumberFormat(XmlBoolean var1);

    public void unsetApplyNumberFormat();

    public boolean getApplyFont();

    public XmlBoolean xgetApplyFont();

    public boolean isSetApplyFont();

    public void setApplyFont(boolean var1);

    public void xsetApplyFont(XmlBoolean var1);

    public void unsetApplyFont();

    public boolean getApplyFill();

    public XmlBoolean xgetApplyFill();

    public boolean isSetApplyFill();

    public void setApplyFill(boolean var1);

    public void xsetApplyFill(XmlBoolean var1);

    public void unsetApplyFill();

    public boolean getApplyBorder();

    public XmlBoolean xgetApplyBorder();

    public boolean isSetApplyBorder();

    public void setApplyBorder(boolean var1);

    public void xsetApplyBorder(XmlBoolean var1);

    public void unsetApplyBorder();

    public boolean getApplyAlignment();

    public XmlBoolean xgetApplyAlignment();

    public boolean isSetApplyAlignment();

    public void setApplyAlignment(boolean var1);

    public void xsetApplyAlignment(XmlBoolean var1);

    public void unsetApplyAlignment();

    public boolean getApplyProtection();

    public XmlBoolean xgetApplyProtection();

    public boolean isSetApplyProtection();

    public void setApplyProtection(boolean var1);

    public void xsetApplyProtection(XmlBoolean var1);

    public void unsetApplyProtection();

    public static final class Factory {
        public static CTXf newInstance() {
            return (CTXf)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTXf newInstance(XmlOptions xmlOptions) {
            return (CTXf)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTXf parse(String string) throws XmlException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTXf parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTXf parse(File file) throws XmlException, IOException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTXf parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTXf parse(URL uRL) throws XmlException, IOException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTXf parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTXf parse(InputStream inputStream) throws XmlException, IOException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTXf parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTXf parse(Reader reader) throws XmlException, IOException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTXf parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTXf parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTXf parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTXf parse(Node node) throws XmlException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTXf parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTXf parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTXf parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTXf)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

