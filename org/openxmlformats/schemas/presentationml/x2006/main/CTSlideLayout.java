/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify
 *  org.openxmlformats.schemas.presentationml.x2006.main.CTHeaderFooter
 *  org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTiming
 *  org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTransition
 */
package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMappingOverride;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommonSlideData;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.presentationml.x2006.main.CTHeaderFooter;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTiming;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideTransition;
import org.openxmlformats.schemas.presentationml.x2006.main.STSlideLayoutType;
import org.w3c.dom.Node;

public interface CTSlideLayout
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSlideLayout.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctslidelayouteb34type");

    public CTCommonSlideData getCSld();

    public void setCSld(CTCommonSlideData var1);

    public CTCommonSlideData addNewCSld();

    public CTColorMappingOverride getClrMapOvr();

    public boolean isSetClrMapOvr();

    public void setClrMapOvr(CTColorMappingOverride var1);

    public CTColorMappingOverride addNewClrMapOvr();

    public void unsetClrMapOvr();

    public CTSlideTransition getTransition();

    public boolean isSetTransition();

    public void setTransition(CTSlideTransition var1);

    public CTSlideTransition addNewTransition();

    public void unsetTransition();

    public CTSlideTiming getTiming();

    public boolean isSetTiming();

    public void setTiming(CTSlideTiming var1);

    public CTSlideTiming addNewTiming();

    public void unsetTiming();

    public CTHeaderFooter getHf();

    public boolean isSetHf();

    public void setHf(CTHeaderFooter var1);

    public CTHeaderFooter addNewHf();

    public void unsetHf();

    public CTExtensionListModify getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionListModify var1);

    public CTExtensionListModify addNewExtLst();

    public void unsetExtLst();

    public boolean getShowMasterSp();

    public XmlBoolean xgetShowMasterSp();

    public boolean isSetShowMasterSp();

    public void setShowMasterSp(boolean var1);

    public void xsetShowMasterSp(XmlBoolean var1);

    public void unsetShowMasterSp();

    public boolean getShowMasterPhAnim();

    public XmlBoolean xgetShowMasterPhAnim();

    public boolean isSetShowMasterPhAnim();

    public void setShowMasterPhAnim(boolean var1);

    public void xsetShowMasterPhAnim(XmlBoolean var1);

    public void unsetShowMasterPhAnim();

    public String getMatchingName();

    public XmlString xgetMatchingName();

    public boolean isSetMatchingName();

    public void setMatchingName(String var1);

    public void xsetMatchingName(XmlString var1);

    public void unsetMatchingName();

    public STSlideLayoutType.Enum getType();

    public STSlideLayoutType xgetType();

    public boolean isSetType();

    public void setType(STSlideLayoutType.Enum var1);

    public void xsetType(STSlideLayoutType var1);

    public void unsetType();

    public boolean getPreserve();

    public XmlBoolean xgetPreserve();

    public boolean isSetPreserve();

    public void setPreserve(boolean var1);

    public void xsetPreserve(XmlBoolean var1);

    public void unsetPreserve();

    public boolean getUserDrawn();

    public XmlBoolean xgetUserDrawn();

    public boolean isSetUserDrawn();

    public void setUserDrawn(boolean var1);

    public void xsetUserDrawn(XmlBoolean var1);

    public void unsetUserDrawn();

    public static final class Factory {
        public static CTSlideLayout newInstance() {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSlideLayout newInstance(XmlOptions xmlOptions) {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSlideLayout parse(String string) throws XmlException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSlideLayout parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSlideLayout parse(File file) throws XmlException, IOException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSlideLayout parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSlideLayout parse(URL uRL) throws XmlException, IOException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSlideLayout parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSlideLayout parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSlideLayout parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSlideLayout parse(Reader reader) throws XmlException, IOException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSlideLayout parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSlideLayout parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSlideLayout parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSlideLayout parse(Node node) throws XmlException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSlideLayout parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSlideLayout parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSlideLayout parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSlideLayout)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

