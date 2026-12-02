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
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontCollection;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.w3c.dom.Node;

public interface CTFontScheme
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTFontScheme.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctfontscheme232ftype");

    public CTFontCollection getMajorFont();

    public void setMajorFont(CTFontCollection var1);

    public CTFontCollection addNewMajorFont();

    public CTFontCollection getMinorFont();

    public void setMinorFont(CTFontCollection var1);

    public CTFontCollection addNewMinorFont();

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
        public static CTFontScheme newInstance() {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTFontScheme newInstance(XmlOptions xmlOptions) {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTFontScheme parse(String string) throws XmlException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTFontScheme parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTFontScheme parse(File file) throws XmlException, IOException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTFontScheme parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTFontScheme parse(URL uRL) throws XmlException, IOException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTFontScheme parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTFontScheme parse(InputStream inputStream) throws XmlException, IOException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTFontScheme parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTFontScheme parse(Reader reader) throws XmlException, IOException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTFontScheme parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTFontScheme parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTFontScheme parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTFontScheme parse(Node node) throws XmlException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTFontScheme parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTFontScheme parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTFontScheme parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTFontScheme)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

