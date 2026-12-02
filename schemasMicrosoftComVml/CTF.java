/*
 * Decompiled with CFR 0.152.
 */
package schemasMicrosoftComVml;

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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.w3c.dom.Node;

public interface CTF
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTF.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctfbc3atype");

    public String getEqn();

    public XmlString xgetEqn();

    public boolean isSetEqn();

    public void setEqn(String var1);

    public void xsetEqn(XmlString var1);

    public void unsetEqn();

    public static final class Factory {
        public static CTF newInstance() {
            return (CTF)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTF newInstance(XmlOptions xmlOptions) {
            return (CTF)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTF parse(String string) throws XmlException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTF parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTF parse(File file) throws XmlException, IOException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTF parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTF parse(URL uRL) throws XmlException, IOException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTF parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTF parse(InputStream inputStream) throws XmlException, IOException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTF parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTF parse(Reader reader) throws XmlException, IOException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTF parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTF parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTF parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTF parse(Node node) throws XmlException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTF parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTF parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTF parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTF)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

