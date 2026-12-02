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
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontReference;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrixReference;
import org.w3c.dom.Node;

public interface CTShapeStyle
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTShapeStyle.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctshapestyle81ebtype");

    public CTStyleMatrixReference getLnRef();

    public void setLnRef(CTStyleMatrixReference var1);

    public CTStyleMatrixReference addNewLnRef();

    public CTStyleMatrixReference getFillRef();

    public void setFillRef(CTStyleMatrixReference var1);

    public CTStyleMatrixReference addNewFillRef();

    public CTStyleMatrixReference getEffectRef();

    public void setEffectRef(CTStyleMatrixReference var1);

    public CTStyleMatrixReference addNewEffectRef();

    public CTFontReference getFontRef();

    public void setFontRef(CTFontReference var1);

    public CTFontReference addNewFontRef();

    public static final class Factory {
        public static CTShapeStyle newInstance() {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTShapeStyle newInstance(XmlOptions xmlOptions) {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTShapeStyle parse(String string) throws XmlException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTShapeStyle parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTShapeStyle parse(File file) throws XmlException, IOException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTShapeStyle parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTShapeStyle parse(URL uRL) throws XmlException, IOException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTShapeStyle parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTShapeStyle parse(InputStream inputStream) throws XmlException, IOException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTShapeStyle parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTShapeStyle parse(Reader reader) throws XmlException, IOException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTShapeStyle parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTShapeStyle parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTShapeStyle parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTShapeStyle parse(Node node) throws XmlException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTShapeStyle parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTShapeStyle parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTShapeStyle parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTShapeStyle)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

