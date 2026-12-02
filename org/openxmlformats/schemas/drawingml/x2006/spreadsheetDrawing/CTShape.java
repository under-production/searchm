/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShapeNonVisual;
import org.w3c.dom.Node;

public interface CTShape
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTShape.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctshapee40btype");

    public CTShapeNonVisual getNvSpPr();

    public void setNvSpPr(CTShapeNonVisual var1);

    public CTShapeNonVisual addNewNvSpPr();

    public CTShapeProperties getSpPr();

    public void setSpPr(CTShapeProperties var1);

    public CTShapeProperties addNewSpPr();

    public CTShapeStyle getStyle();

    public boolean isSetStyle();

    public void setStyle(CTShapeStyle var1);

    public CTShapeStyle addNewStyle();

    public void unsetStyle();

    public CTTextBody getTxBody();

    public boolean isSetTxBody();

    public void setTxBody(CTTextBody var1);

    public CTTextBody addNewTxBody();

    public void unsetTxBody();

    public String getMacro();

    public XmlString xgetMacro();

    public boolean isSetMacro();

    public void setMacro(String var1);

    public void xsetMacro(XmlString var1);

    public void unsetMacro();

    public String getTextlink();

    public XmlString xgetTextlink();

    public boolean isSetTextlink();

    public void setTextlink(String var1);

    public void xsetTextlink(XmlString var1);

    public void unsetTextlink();

    public boolean getFLocksText();

    public XmlBoolean xgetFLocksText();

    public boolean isSetFLocksText();

    public void setFLocksText(boolean var1);

    public void xsetFLocksText(XmlBoolean var1);

    public void unsetFLocksText();

    public boolean getFPublished();

    public XmlBoolean xgetFPublished();

    public boolean isSetFPublished();

    public void setFPublished(boolean var1);

    public void xsetFPublished(XmlBoolean var1);

    public void unsetFPublished();

    public static final class Factory {
        public static CTShape newInstance() {
            return (CTShape)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTShape newInstance(XmlOptions xmlOptions) {
            return (CTShape)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTShape parse(String string) throws XmlException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTShape parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTShape parse(File file) throws XmlException, IOException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTShape parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTShape parse(URL uRL) throws XmlException, IOException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTShape parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTShape parse(InputStream inputStream) throws XmlException, IOException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTShape parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTShape parse(Reader reader) throws XmlException, IOException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTShape parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTShape parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTShape parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTShape parse(Node node) throws XmlException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTShape parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTShape parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTShape parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTShape)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

