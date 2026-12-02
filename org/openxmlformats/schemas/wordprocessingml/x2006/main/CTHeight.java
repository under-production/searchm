/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.STHeightRule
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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHeightRule;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTwipsMeasure;
import org.w3c.dom.Node;

public interface CTHeight
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTHeight.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctheighta2e1type");

    public BigInteger getVal();

    public STTwipsMeasure xgetVal();

    public boolean isSetVal();

    public void setVal(BigInteger var1);

    public void xsetVal(STTwipsMeasure var1);

    public void unsetVal();

    public STHeightRule.Enum getHRule();

    public STHeightRule xgetHRule();

    public boolean isSetHRule();

    public void setHRule(STHeightRule.Enum var1);

    public void xsetHRule(STHeightRule var1);

    public void unsetHRule();

    public static final class Factory {
        public static CTHeight newInstance() {
            return (CTHeight)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTHeight newInstance(XmlOptions xmlOptions) {
            return (CTHeight)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTHeight parse(String string) throws XmlException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTHeight parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTHeight parse(File file) throws XmlException, IOException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTHeight parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTHeight parse(URL uRL) throws XmlException, IOException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTHeight parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTHeight parse(InputStream inputStream) throws XmlException, IOException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTHeight parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTHeight parse(Reader reader) throws XmlException, IOException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTHeight parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTHeight parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTHeight parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTHeight parse(Node node) throws XmlException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTHeight parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTHeight parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTHeight parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTHeight)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

