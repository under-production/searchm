/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList
 */
package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.w3c.dom.Node;

public interface CTColorScheme
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTColorScheme.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctcolorscheme0e99type");

    public CTColor getDk1();

    public void setDk1(CTColor var1);

    public CTColor addNewDk1();

    public CTColor getLt1();

    public void setLt1(CTColor var1);

    public CTColor addNewLt1();

    public CTColor getDk2();

    public void setDk2(CTColor var1);

    public CTColor addNewDk2();

    public CTColor getLt2();

    public void setLt2(CTColor var1);

    public CTColor addNewLt2();

    public CTColor getAccent1();

    public void setAccent1(CTColor var1);

    public CTColor addNewAccent1();

    public CTColor getAccent2();

    public void setAccent2(CTColor var1);

    public CTColor addNewAccent2();

    public CTColor getAccent3();

    public void setAccent3(CTColor var1);

    public CTColor addNewAccent3();

    public CTColor getAccent4();

    public void setAccent4(CTColor var1);

    public CTColor addNewAccent4();

    public CTColor getAccent5();

    public void setAccent5(CTColor var1);

    public CTColor addNewAccent5();

    public CTColor getAccent6();

    public void setAccent6(CTColor var1);

    public CTColor addNewAccent6();

    public CTColor getHlink();

    public void setHlink(CTColor var1);

    public CTColor addNewHlink();

    public CTColor getFolHlink();

    public void setFolHlink(CTColor var1);

    public CTColor addNewFolHlink();

    public CTOfficeArtExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTOfficeArtExtensionList var1);

    public CTOfficeArtExtensionList addNewExtLst();

    public void unsetExtLst();

    public String getName();

    public XmlString xgetName();

    public void setName(String var1);

    public void xsetName(XmlString var1);

    public static final class Factory {
        public static CTColorScheme newInstance() {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTColorScheme newInstance(XmlOptions xmlOptions) {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTColorScheme parse(String string) throws XmlException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTColorScheme parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTColorScheme parse(File file) throws XmlException, IOException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTColorScheme parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTColorScheme parse(URL uRL) throws XmlException, IOException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTColorScheme parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTColorScheme parse(InputStream inputStream) throws XmlException, IOException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTColorScheme parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTColorScheme parse(Reader reader) throws XmlException, IOException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTColorScheme parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTColorScheme parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTColorScheme parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTColorScheme parse(Node node) throws XmlException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTColorScheme parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTColorScheme parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTColorScheme parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTColorScheme)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

