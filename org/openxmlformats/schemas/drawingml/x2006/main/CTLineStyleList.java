/*
 * Decompiled with CFR 0.152.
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
import org.openxmlformats.schemas.drawingml.x2006.main.CTLineProperties;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTLineStyleList
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTLineStyleList.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctlinestylelist510ctype");

    public List<CTLineProperties> getLnList();

    public CTLineProperties[] getLnArray();

    public CTLineProperties getLnArray(int var1);

    public int sizeOfLnArray();

    public void setLnArray(CTLineProperties[] var1);

    public void setLnArray(int var1, CTLineProperties var2);

    public CTLineProperties insertNewLn(int var1);

    public CTLineProperties addNewLn();

    public void removeLn(int var1);

    public static final class Factory {
        public static CTLineStyleList newInstance() {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTLineStyleList newInstance(XmlOptions xmlOptions) {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTLineStyleList parse(String string) throws XmlException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTLineStyleList parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTLineStyleList parse(File file) throws XmlException, IOException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTLineStyleList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTLineStyleList parse(URL uRL) throws XmlException, IOException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTLineStyleList parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTLineStyleList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTLineStyleList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTLineStyleList parse(Reader reader) throws XmlException, IOException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTLineStyleList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTLineStyleList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTLineStyleList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTLineStyleList parse(Node node) throws XmlException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTLineStyleList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTLineStyleList parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTLineStyleList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTLineStyleList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

