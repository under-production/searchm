/*
 * Decompiled with CFR 0.152.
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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHslColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSystemColor;
import org.openxmlformats.schemas.drawingml.x2006.main.STFontCollectionIndex;
import org.w3c.dom.Node;

public interface CTFontReference
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTFontReference.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctfontreferencef5adtype");

    public CTScRgbColor getScrgbClr();

    public boolean isSetScrgbClr();

    public void setScrgbClr(CTScRgbColor var1);

    public CTScRgbColor addNewScrgbClr();

    public void unsetScrgbClr();

    public CTSRgbColor getSrgbClr();

    public boolean isSetSrgbClr();

    public void setSrgbClr(CTSRgbColor var1);

    public CTSRgbColor addNewSrgbClr();

    public void unsetSrgbClr();

    public CTHslColor getHslClr();

    public boolean isSetHslClr();

    public void setHslClr(CTHslColor var1);

    public CTHslColor addNewHslClr();

    public void unsetHslClr();

    public CTSystemColor getSysClr();

    public boolean isSetSysClr();

    public void setSysClr(CTSystemColor var1);

    public CTSystemColor addNewSysClr();

    public void unsetSysClr();

    public CTSchemeColor getSchemeClr();

    public boolean isSetSchemeClr();

    public void setSchemeClr(CTSchemeColor var1);

    public CTSchemeColor addNewSchemeClr();

    public void unsetSchemeClr();

    public CTPresetColor getPrstClr();

    public boolean isSetPrstClr();

    public void setPrstClr(CTPresetColor var1);

    public CTPresetColor addNewPrstClr();

    public void unsetPrstClr();

    public STFontCollectionIndex.Enum getIdx();

    public STFontCollectionIndex xgetIdx();

    public void setIdx(STFontCollectionIndex.Enum var1);

    public void xsetIdx(STFontCollectionIndex var1);

    public static final class Factory {
        public static CTFontReference newInstance() {
            return (CTFontReference)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTFontReference newInstance(XmlOptions xmlOptions) {
            return (CTFontReference)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTFontReference parse(String string) throws XmlException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTFontReference parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTFontReference parse(File file) throws XmlException, IOException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTFontReference parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTFontReference parse(URL uRL) throws XmlException, IOException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTFontReference parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTFontReference parse(InputStream inputStream) throws XmlException, IOException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTFontReference parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTFontReference parse(Reader reader) throws XmlException, IOException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTFontReference parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTFontReference parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTFontReference parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTFontReference parse(Node node) throws XmlException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTFontReference parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTFontReference parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTFontReference parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTFontReference)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

