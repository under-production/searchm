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
import org.openxmlformats.schemas.drawingml.x2006.main.STTextFontScalePercent;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextSpacingPercent;
import org.w3c.dom.Node;

public interface CTTextNormalAutofit
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTextNormalAutofit.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttextnormalautofitbbdftype");

    public int getFontScale();

    public STTextFontScalePercent xgetFontScale();

    public boolean isSetFontScale();

    public void setFontScale(int var1);

    public void xsetFontScale(STTextFontScalePercent var1);

    public void unsetFontScale();

    public int getLnSpcReduction();

    public STTextSpacingPercent xgetLnSpcReduction();

    public boolean isSetLnSpcReduction();

    public void setLnSpcReduction(int var1);

    public void xsetLnSpcReduction(STTextSpacingPercent var1);

    public void unsetLnSpcReduction();

    public static final class Factory {
        public static CTTextNormalAutofit newInstance() {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTextNormalAutofit newInstance(XmlOptions xmlOptions) {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTextNormalAutofit parse(String string) throws XmlException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTextNormalAutofit parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTextNormalAutofit parse(File file) throws XmlException, IOException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTextNormalAutofit parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTextNormalAutofit parse(URL uRL) throws XmlException, IOException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTextNormalAutofit parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTextNormalAutofit parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTextNormalAutofit parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTextNormalAutofit parse(Reader reader) throws XmlException, IOException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTextNormalAutofit parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTextNormalAutofit parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTextNormalAutofit parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTextNormalAutofit parse(Node node) throws XmlException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTextNormalAutofit parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTextNormalAutofit parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTextNormalAutofit parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTextNormalAutofit)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

