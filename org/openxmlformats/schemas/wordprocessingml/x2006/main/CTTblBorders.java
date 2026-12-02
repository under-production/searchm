/*
 * Decompiled with CFR 0.152.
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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBorder;
import org.w3c.dom.Node;

public interface CTTblBorders
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTblBorders.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttblborders459ftype");

    public CTBorder getTop();

    public boolean isSetTop();

    public void setTop(CTBorder var1);

    public CTBorder addNewTop();

    public void unsetTop();

    public CTBorder getLeft();

    public boolean isSetLeft();

    public void setLeft(CTBorder var1);

    public CTBorder addNewLeft();

    public void unsetLeft();

    public CTBorder getBottom();

    public boolean isSetBottom();

    public void setBottom(CTBorder var1);

    public CTBorder addNewBottom();

    public void unsetBottom();

    public CTBorder getRight();

    public boolean isSetRight();

    public void setRight(CTBorder var1);

    public CTBorder addNewRight();

    public void unsetRight();

    public CTBorder getInsideH();

    public boolean isSetInsideH();

    public void setInsideH(CTBorder var1);

    public CTBorder addNewInsideH();

    public void unsetInsideH();

    public CTBorder getInsideV();

    public boolean isSetInsideV();

    public void setInsideV(CTBorder var1);

    public CTBorder addNewInsideV();

    public void unsetInsideV();

    public static final class Factory {
        public static CTTblBorders newInstance() {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTblBorders newInstance(XmlOptions xmlOptions) {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTblBorders parse(String string) throws XmlException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTblBorders parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTblBorders parse(File file) throws XmlException, IOException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTblBorders parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTblBorders parse(URL uRL) throws XmlException, IOException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTblBorders parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTblBorders parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTblBorders parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTblBorders parse(Reader reader) throws XmlException, IOException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTblBorders parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTblBorders parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTblBorders parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTblBorders parse(Node node) throws XmlException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTblBorders parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTblBorders parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTblBorders parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTblBorders)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

