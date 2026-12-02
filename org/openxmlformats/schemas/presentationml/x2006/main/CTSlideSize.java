/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.presentationml.x2006.main.STSlideSizeType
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
import org.openxmlformats.schemas.presentationml.x2006.main.STSlideSizeCoordinate;
import org.openxmlformats.schemas.presentationml.x2006.main.STSlideSizeType;
import org.w3c.dom.Node;

public interface CTSlideSize
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSlideSize.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctslidesizeb0fdtype");

    public int getCx();

    public STSlideSizeCoordinate xgetCx();

    public void setCx(int var1);

    public void xsetCx(STSlideSizeCoordinate var1);

    public int getCy();

    public STSlideSizeCoordinate xgetCy();

    public void setCy(int var1);

    public void xsetCy(STSlideSizeCoordinate var1);

    public STSlideSizeType.Enum getType();

    public STSlideSizeType xgetType();

    public boolean isSetType();

    public void setType(STSlideSizeType.Enum var1);

    public void xsetType(STSlideSizeType var1);

    public void unsetType();

    public static final class Factory {
        public static CTSlideSize newInstance() {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSlideSize newInstance(XmlOptions xmlOptions) {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSlideSize parse(String string) throws XmlException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSlideSize parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSlideSize parse(File file) throws XmlException, IOException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSlideSize parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSlideSize parse(URL uRL) throws XmlException, IOException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSlideSize parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSlideSize parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSlideSize parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSlideSize parse(Reader reader) throws XmlException, IOException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSlideSize parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSlideSize parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSlideSize parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSlideSize parse(Node node) throws XmlException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSlideSize parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSlideSize parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSlideSize parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSlideSize)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

