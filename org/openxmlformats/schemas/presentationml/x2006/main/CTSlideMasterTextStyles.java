/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList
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
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextListStyle;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
import org.w3c.dom.Node;

public interface CTSlideMasterTextStyles
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSlideMasterTextStyles.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctslidemastertextstylesb48dtype");

    public CTTextListStyle getTitleStyle();

    public boolean isSetTitleStyle();

    public void setTitleStyle(CTTextListStyle var1);

    public CTTextListStyle addNewTitleStyle();

    public void unsetTitleStyle();

    public CTTextListStyle getBodyStyle();

    public boolean isSetBodyStyle();

    public void setBodyStyle(CTTextListStyle var1);

    public CTTextListStyle addNewBodyStyle();

    public void unsetBodyStyle();

    public CTTextListStyle getOtherStyle();

    public boolean isSetOtherStyle();

    public void setOtherStyle(CTTextListStyle var1);

    public CTTextListStyle addNewOtherStyle();

    public void unsetOtherStyle();

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public static final class Factory {
        public static CTSlideMasterTextStyles newInstance() {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSlideMasterTextStyles newInstance(XmlOptions xmlOptions) {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSlideMasterTextStyles parse(String string) throws XmlException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSlideMasterTextStyles parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSlideMasterTextStyles parse(File file) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSlideMasterTextStyles parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSlideMasterTextStyles parse(URL uRL) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSlideMasterTextStyles parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSlideMasterTextStyles parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSlideMasterTextStyles parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSlideMasterTextStyles parse(Reader reader) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSlideMasterTextStyles parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSlideMasterTextStyles parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSlideMasterTextStyles parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSlideMasterTextStyles parse(Node node) throws XmlException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSlideMasterTextStyles parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSlideMasterTextStyles parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSlideMasterTextStyles parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSlideMasterTextStyles)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

