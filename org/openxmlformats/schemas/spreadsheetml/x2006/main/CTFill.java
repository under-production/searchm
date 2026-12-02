/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.CTGradientFill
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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTGradientFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPatternFill;
import org.w3c.dom.Node;

public interface CTFill
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTFill.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctfill550ctype");

    public CTPatternFill getPatternFill();

    public boolean isSetPatternFill();

    public void setPatternFill(CTPatternFill var1);

    public CTPatternFill addNewPatternFill();

    public void unsetPatternFill();

    public CTGradientFill getGradientFill();

    public boolean isSetGradientFill();

    public void setGradientFill(CTGradientFill var1);

    public CTGradientFill addNewGradientFill();

    public void unsetGradientFill();

    public static final class Factory {
        public static CTFill newInstance() {
            return (CTFill)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTFill newInstance(XmlOptions xmlOptions) {
            return (CTFill)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTFill parse(String string) throws XmlException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTFill parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTFill parse(File file) throws XmlException, IOException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTFill parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTFill parse(URL uRL) throws XmlException, IOException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTFill parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTFill parse(InputStream inputStream) throws XmlException, IOException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTFill parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTFill parse(Reader reader) throws XmlException, IOException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTFill parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTFill parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTFill parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTFill parse(Node node) throws XmlException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTFill parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTFill parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTFill parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTFill)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

