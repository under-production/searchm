/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCellMergeTrackChange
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
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCellMergeTrackChange;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPrBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChange;
import org.w3c.dom.Node;

public interface CTTcPrInner
extends CTTcPrBase {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTcPrInner.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttcprinnerc56dtype");

    public CTTrackChange getCellIns();

    public boolean isSetCellIns();

    public void setCellIns(CTTrackChange var1);

    public CTTrackChange addNewCellIns();

    public void unsetCellIns();

    public CTTrackChange getCellDel();

    public boolean isSetCellDel();

    public void setCellDel(CTTrackChange var1);

    public CTTrackChange addNewCellDel();

    public void unsetCellDel();

    public CTCellMergeTrackChange getCellMerge();

    public boolean isSetCellMerge();

    public void setCellMerge(CTCellMergeTrackChange var1);

    public CTCellMergeTrackChange addNewCellMerge();

    public void unsetCellMerge();

    public static final class Factory {
        public static CTTcPrInner newInstance() {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTcPrInner newInstance(XmlOptions xmlOptions) {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTcPrInner parse(String string) throws XmlException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTcPrInner parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTcPrInner parse(File file) throws XmlException, IOException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTcPrInner parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTcPrInner parse(URL uRL) throws XmlException, IOException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTcPrInner parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTcPrInner parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTcPrInner parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTcPrInner parse(Reader reader) throws XmlException, IOException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTcPrInner parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTcPrInner parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTcPrInner parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTcPrInner parse(Node node) throws XmlException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTcPrInner parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTcPrInner parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTcPrInner parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTcPrInner)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

