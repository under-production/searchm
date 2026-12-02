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
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.STColID;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.STRowID;
import org.w3c.dom.Node;

public interface CTMarker
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTMarker.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctmarkeree8etype");

    public int getCol();

    public STColID xgetCol();

    public void setCol(int var1);

    public void xsetCol(STColID var1);

    public long getColOff();

    public STCoordinate xgetColOff();

    public void setColOff(long var1);

    public void xsetColOff(STCoordinate var1);

    public int getRow();

    public STRowID xgetRow();

    public void setRow(int var1);

    public void xsetRow(STRowID var1);

    public long getRowOff();

    public STCoordinate xgetRowOff();

    public void setRowOff(long var1);

    public void xsetRowOff(STCoordinate var1);

    public static final class Factory {
        public static CTMarker newInstance() {
            return (CTMarker)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTMarker newInstance(XmlOptions xmlOptions) {
            return (CTMarker)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTMarker parse(String string) throws XmlException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTMarker parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTMarker parse(File file) throws XmlException, IOException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTMarker parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTMarker parse(URL uRL) throws XmlException, IOException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTMarker parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTMarker parse(InputStream inputStream) throws XmlException, IOException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTMarker parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTMarker parse(Reader reader) throws XmlException, IOException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTMarker parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTMarker parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTMarker parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTMarker parse(Node node) throws XmlException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTMarker parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTMarker parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTMarker parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTMarker)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

