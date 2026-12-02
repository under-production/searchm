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
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STXstring;
import org.w3c.dom.Node;

public interface CTHyperlink
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTHyperlink.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cthyperlink0c85type");

    public String getRef();

    public STRef xgetRef();

    public void setRef(String var1);

    public void xsetRef(STRef var1);

    public String getId();

    public STRelationshipId xgetId();

    public boolean isSetId();

    public void setId(String var1);

    public void xsetId(STRelationshipId var1);

    public void unsetId();

    public String getLocation();

    public STXstring xgetLocation();

    public boolean isSetLocation();

    public void setLocation(String var1);

    public void xsetLocation(STXstring var1);

    public void unsetLocation();

    public String getTooltip();

    public STXstring xgetTooltip();

    public boolean isSetTooltip();

    public void setTooltip(String var1);

    public void xsetTooltip(STXstring var1);

    public void unsetTooltip();

    public String getDisplay();

    public STXstring xgetDisplay();

    public boolean isSetDisplay();

    public void setDisplay(String var1);

    public void xsetDisplay(STXstring var1);

    public void unsetDisplay();

    public static final class Factory {
        public static CTHyperlink newInstance() {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTHyperlink newInstance(XmlOptions xmlOptions) {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTHyperlink parse(String string) throws XmlException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTHyperlink parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTHyperlink parse(File file) throws XmlException, IOException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTHyperlink parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTHyperlink parse(URL uRL) throws XmlException, IOException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTHyperlink parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTHyperlink parse(InputStream inputStream) throws XmlException, IOException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTHyperlink parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTHyperlink parse(Reader reader) throws XmlException, IOException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTHyperlink parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTHyperlink parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTHyperlink parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTHyperlink parse(Node node) throws XmlException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTHyperlink parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTHyperlink parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTHyperlink parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTHyperlink)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

