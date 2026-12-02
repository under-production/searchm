/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigInteger;
import java.net.URL;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedTwipsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTabJc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTabTlc;
import org.w3c.dom.Node;

public interface CTTabStop
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTTabStop.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cttabstop5ebbtype");

    public STTabJc.Enum getVal();

    public STTabJc xgetVal();

    public void setVal(STTabJc.Enum var1);

    public void xsetVal(STTabJc var1);

    public STTabTlc.Enum getLeader();

    public STTabTlc xgetLeader();

    public boolean isSetLeader();

    public void setLeader(STTabTlc.Enum var1);

    public void xsetLeader(STTabTlc var1);

    public void unsetLeader();

    public BigInteger getPos();

    public STSignedTwipsMeasure xgetPos();

    public void setPos(BigInteger var1);

    public void xsetPos(STSignedTwipsMeasure var1);

    public static final class Factory {
        public static CTTabStop newInstance() {
            return (CTTabStop)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTTabStop newInstance(XmlOptions xmlOptions) {
            return (CTTabStop)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTTabStop parse(String string) throws XmlException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTTabStop parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTTabStop parse(File file) throws XmlException, IOException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTTabStop parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTTabStop parse(URL uRL) throws XmlException, IOException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTTabStop parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTTabStop parse(InputStream inputStream) throws XmlException, IOException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTTabStop parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTTabStop parse(Reader reader) throws XmlException, IOException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTTabStop parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTTabStop parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTTabStop parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTTabStop parse(Node node) throws XmlException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTTabStop parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTTabStop parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTTabStop parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTTabStop)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

