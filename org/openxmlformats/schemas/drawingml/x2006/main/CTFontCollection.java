/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTSupplementalFont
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
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSupplementalFont;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextFont;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTFontCollection
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTFontCollection.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctfontcollectiondd68type");

    public CTTextFont getLatin();

    public void setLatin(CTTextFont var1);

    public CTTextFont addNewLatin();

    public CTTextFont getEa();

    public void setEa(CTTextFont var1);

    public CTTextFont addNewEa();

    public CTTextFont getCs();

    public void setCs(CTTextFont var1);

    public CTTextFont addNewCs();

    public List<CTSupplementalFont> getFontList();

    public CTSupplementalFont[] getFontArray();

    public CTSupplementalFont getFontArray(int var1);

    public int sizeOfFontArray();

    public void setFontArray(CTSupplementalFont[] var1);

    public void setFontArray(int var1, CTSupplementalFont var2);

    public CTSupplementalFont insertNewFont(int var1);

    public CTSupplementalFont addNewFont();

    public void removeFont(int var1);

    public CTOfficeArtExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTOfficeArtExtensionList var1);

    public CTOfficeArtExtensionList addNewExtLst();

    public void unsetExtLst();

    public static final class Factory {
        public static CTFontCollection newInstance() {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTFontCollection newInstance(XmlOptions xmlOptions) {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTFontCollection parse(String string) throws XmlException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTFontCollection parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTFontCollection parse(File file) throws XmlException, IOException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTFontCollection parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTFontCollection parse(URL uRL) throws XmlException, IOException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTFontCollection parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTFontCollection parse(InputStream inputStream) throws XmlException, IOException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTFontCollection parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTFontCollection parse(Reader reader) throws XmlException, IOException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTFontCollection parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTFontCollection parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTFontCollection parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTFontCollection parse(Node node) throws XmlException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTFontCollection parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTFontCollection parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTFontCollection parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTFontCollection)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

