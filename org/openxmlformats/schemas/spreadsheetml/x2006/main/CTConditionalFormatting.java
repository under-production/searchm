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
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfRule;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSqref;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTConditionalFormatting
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTConditionalFormatting.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctconditionalformatting0deatype");

    public List<CTCfRule> getCfRuleList();

    public CTCfRule[] getCfRuleArray();

    public CTCfRule getCfRuleArray(int var1);

    public int sizeOfCfRuleArray();

    public void setCfRuleArray(CTCfRule[] var1);

    public void setCfRuleArray(int var1, CTCfRule var2);

    public CTCfRule insertNewCfRule(int var1);

    public CTCfRule addNewCfRule();

    public void removeCfRule(int var1);

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public boolean getPivot();

    public XmlBoolean xgetPivot();

    public boolean isSetPivot();

    public void setPivot(boolean var1);

    public void xsetPivot(XmlBoolean var1);

    public void unsetPivot();

    public List getSqref();

    public STSqref xgetSqref();

    public boolean isSetSqref();

    public void setSqref(List var1);

    public void xsetSqref(STSqref var1);

    public void unsetSqref();

    public static final class Factory {
        public static CTConditionalFormatting newInstance() {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTConditionalFormatting newInstance(XmlOptions xmlOptions) {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTConditionalFormatting parse(String string) throws XmlException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTConditionalFormatting parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTConditionalFormatting parse(File file) throws XmlException, IOException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTConditionalFormatting parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTConditionalFormatting parse(URL uRL) throws XmlException, IOException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTConditionalFormatting parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTConditionalFormatting parse(InputStream inputStream) throws XmlException, IOException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTConditionalFormatting parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTConditionalFormatting parse(Reader reader) throws XmlException, IOException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTConditionalFormatting parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTConditionalFormatting parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTConditionalFormatting parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTConditionalFormatting parse(Node node) throws XmlException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTConditionalFormatting parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTConditionalFormatting parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTConditionalFormatting parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTConditionalFormatting)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

