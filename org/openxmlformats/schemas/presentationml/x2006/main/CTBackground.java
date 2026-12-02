/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.STBlackWhiteMode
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
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrixReference;
import org.openxmlformats.schemas.drawingml.x2006.main.STBlackWhiteMode;
import org.openxmlformats.schemas.presentationml.x2006.main.CTBackgroundProperties;
import org.w3c.dom.Node;

public interface CTBackground
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTBackground.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctbackground36f7type");

    public CTBackgroundProperties getBgPr();

    public boolean isSetBgPr();

    public void setBgPr(CTBackgroundProperties var1);

    public CTBackgroundProperties addNewBgPr();

    public void unsetBgPr();

    public CTStyleMatrixReference getBgRef();

    public boolean isSetBgRef();

    public void setBgRef(CTStyleMatrixReference var1);

    public CTStyleMatrixReference addNewBgRef();

    public void unsetBgRef();

    public STBlackWhiteMode.Enum getBwMode();

    public STBlackWhiteMode xgetBwMode();

    public boolean isSetBwMode();

    public void setBwMode(STBlackWhiteMode.Enum var1);

    public void xsetBwMode(STBlackWhiteMode var1);

    public void unsetBwMode();

    public static final class Factory {
        public static CTBackground newInstance() {
            return (CTBackground)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTBackground newInstance(XmlOptions xmlOptions) {
            return (CTBackground)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTBackground parse(String string) throws XmlException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTBackground parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTBackground parse(File file) throws XmlException, IOException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTBackground parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTBackground parse(URL uRL) throws XmlException, IOException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTBackground parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTBackground parse(InputStream inputStream) throws XmlException, IOException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTBackground parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTBackground parse(Reader reader) throws XmlException, IOException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTBackground parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTBackground parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTBackground parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTBackground parse(Node node) throws XmlException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTBackground parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTBackground parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTBackground parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTBackground)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

