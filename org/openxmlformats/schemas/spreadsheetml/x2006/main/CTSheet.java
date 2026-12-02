/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSheetState;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STXstring;
import org.w3c.dom.Node;

public interface CTSheet
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSheet.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctsheet4dbetype");

    public String getName();

    public STXstring xgetName();

    public void setName(String var1);

    public void xsetName(STXstring var1);

    public long getSheetId();

    public XmlUnsignedInt xgetSheetId();

    public void setSheetId(long var1);

    public void xsetSheetId(XmlUnsignedInt var1);

    public STSheetState.Enum getState();

    public STSheetState xgetState();

    public boolean isSetState();

    public void setState(STSheetState.Enum var1);

    public void xsetState(STSheetState var1);

    public void unsetState();

    public String getId();

    public STRelationshipId xgetId();

    public void setId(String var1);

    public void xsetId(STRelationshipId var1);

    public static final class Factory {
        public static CTSheet newInstance() {
            return (CTSheet)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSheet newInstance(XmlOptions xmlOptions) {
            return (CTSheet)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSheet parse(String string) throws XmlException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSheet parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSheet parse(File file) throws XmlException, IOException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSheet parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSheet parse(URL uRL) throws XmlException, IOException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSheet parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSheet parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSheet parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSheet parse(Reader reader) throws XmlException, IOException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSheet parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSheet parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSheet parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSheet parse(Node node) throws XmlException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSheet parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSheet parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSheet parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSheet)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

