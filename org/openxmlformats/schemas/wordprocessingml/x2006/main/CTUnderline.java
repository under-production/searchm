/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.STThemeColor
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.STUcharHexNumber
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHexColor;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STThemeColor;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STUcharHexNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STUnderline;
import org.w3c.dom.Node;

public interface CTUnderline
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTUnderline.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctunderline8406type");

    public STUnderline.Enum getVal();

    public STUnderline xgetVal();

    public boolean isSetVal();

    public void setVal(STUnderline.Enum var1);

    public void xsetVal(STUnderline var1);

    public void unsetVal();

    public Object getColor();

    public STHexColor xgetColor();

    public boolean isSetColor();

    public void setColor(Object var1);

    public void xsetColor(STHexColor var1);

    public void unsetColor();

    public STThemeColor.Enum getThemeColor();

    public STThemeColor xgetThemeColor();

    public boolean isSetThemeColor();

    public void setThemeColor(STThemeColor.Enum var1);

    public void xsetThemeColor(STThemeColor var1);

    public void unsetThemeColor();

    public byte[] getThemeTint();

    public STUcharHexNumber xgetThemeTint();

    public boolean isSetThemeTint();

    public void setThemeTint(byte[] var1);

    public void xsetThemeTint(STUcharHexNumber var1);

    public void unsetThemeTint();

    public byte[] getThemeShade();

    public STUcharHexNumber xgetThemeShade();

    public boolean isSetThemeShade();

    public void setThemeShade(byte[] var1);

    public void xsetThemeShade(STUcharHexNumber var1);

    public void unsetThemeShade();

    public static final class Factory {
        public static CTUnderline newInstance() {
            return (CTUnderline)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTUnderline newInstance(XmlOptions xmlOptions) {
            return (CTUnderline)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTUnderline parse(String string) throws XmlException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTUnderline parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTUnderline parse(File file) throws XmlException, IOException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTUnderline parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTUnderline parse(URL uRL) throws XmlException, IOException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTUnderline parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTUnderline parse(InputStream inputStream) throws XmlException, IOException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTUnderline parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTUnderline parse(Reader reader) throws XmlException, IOException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTUnderline parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTUnderline parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTUnderline parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTUnderline parse(Node node) throws XmlException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTUnderline parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTUnderline parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTUnderline parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTUnderline)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

