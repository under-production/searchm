/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtContentBlock;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtEndPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtPr;
import org.w3c.dom.Node;

public interface CTSdtBlock
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTSdtBlock.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctsdtblock221etype");

    public CTSdtPr getSdtPr();

    public boolean isSetSdtPr();

    public void setSdtPr(CTSdtPr var1);

    public CTSdtPr addNewSdtPr();

    public void unsetSdtPr();

    public CTSdtEndPr getSdtEndPr();

    public boolean isSetSdtEndPr();

    public void setSdtEndPr(CTSdtEndPr var1);

    public CTSdtEndPr addNewSdtEndPr();

    public void unsetSdtEndPr();

    public CTSdtContentBlock getSdtContent();

    public boolean isSetSdtContent();

    public void setSdtContent(CTSdtContentBlock var1);

    public CTSdtContentBlock addNewSdtContent();

    public void unsetSdtContent();

    public static final class Factory {
        public static CTSdtBlock newInstance() {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTSdtBlock newInstance(XmlOptions xmlOptions) {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTSdtBlock parse(String string) throws XmlException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTSdtBlock parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTSdtBlock parse(File file) throws XmlException, IOException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTSdtBlock parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTSdtBlock parse(URL uRL) throws XmlException, IOException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTSdtBlock parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTSdtBlock parse(InputStream inputStream) throws XmlException, IOException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTSdtBlock parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTSdtBlock parse(Reader reader) throws XmlException, IOException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTSdtBlock parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTSdtBlock parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTSdtBlock parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTSdtBlock parse(Node node) throws XmlException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTSdtBlock parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTSdtBlock parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTSdtBlock parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTSdtBlock)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

