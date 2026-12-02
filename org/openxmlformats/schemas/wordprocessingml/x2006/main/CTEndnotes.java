/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFtnEdn;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTEndnotes
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTEndnotes.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctendnotescee2type");

    public List<CTFtnEdn> getEndnoteList();

    public CTFtnEdn[] getEndnoteArray();

    public CTFtnEdn getEndnoteArray(int var1);

    public int sizeOfEndnoteArray();

    public void setEndnoteArray(CTFtnEdn[] var1);

    public void setEndnoteArray(int var1, CTFtnEdn var2);

    public CTFtnEdn insertNewEndnote(int var1);

    public CTFtnEdn addNewEndnote();

    public void removeEndnote(int var1);

    public static final class Factory {
        public static CTEndnotes newInstance() {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTEndnotes newInstance(XmlOptions xmlOptions) {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTEndnotes parse(String string) throws XmlException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTEndnotes parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTEndnotes parse(File file) throws XmlException, IOException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTEndnotes parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTEndnotes parse(URL uRL) throws XmlException, IOException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTEndnotes parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTEndnotes parse(InputStream inputStream) throws XmlException, IOException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTEndnotes parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTEndnotes parse(Reader reader) throws XmlException, IOException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTEndnotes parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTEndnotes parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTEndnotes parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTEndnotes parse(Node node) throws XmlException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTEndnotes parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTEndnotes parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTEndnotes parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTEndnotes)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

