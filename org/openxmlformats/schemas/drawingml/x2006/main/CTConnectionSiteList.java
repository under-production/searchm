/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTConnectionSite
 */
package org.openxmlformats.schemas.drawingml.x2006.main;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnectionSite;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTConnectionSiteList
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTConnectionSiteList.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctconnectionsitelistab9etype");

    public List<CTConnectionSite> getCxnList();

    public CTConnectionSite[] getCxnArray();

    public CTConnectionSite getCxnArray(int var1);

    public int sizeOfCxnArray();

    public void setCxnArray(CTConnectionSite[] var1);

    public void setCxnArray(int var1, CTConnectionSite var2);

    public CTConnectionSite insertNewCxn(int var1);

    public CTConnectionSite addNewCxn();

    public void removeCxn(int var1);

    public static final class Factory {
        public static CTConnectionSiteList newInstance() {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTConnectionSiteList newInstance(XmlOptions xmlOptions) {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTConnectionSiteList parse(String string) throws XmlException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTConnectionSiteList parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTConnectionSiteList parse(File file) throws XmlException, IOException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTConnectionSiteList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTConnectionSiteList parse(URL uRL) throws XmlException, IOException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTConnectionSiteList parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTConnectionSiteList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTConnectionSiteList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTConnectionSiteList parse(Reader reader) throws XmlException, IOException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTConnectionSiteList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTConnectionSiteList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTConnectionSiteList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTConnectionSiteList parse(Node node) throws XmlException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTConnectionSiteList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTConnectionSiteList parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTConnectionSiteList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTConnectionSiteList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

