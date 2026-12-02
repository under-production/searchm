/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList
 */
package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.presentationml.x2006.main.STName;
import org.w3c.dom.Node;

public interface CTCommentAuthor
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTCommentAuthor.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctcommentauthora405type");

    public CTExtensionList getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionList var1);

    public CTExtensionList addNewExtLst();

    public void unsetExtLst();

    public long getId();

    public XmlUnsignedInt xgetId();

    public void setId(long var1);

    public void xsetId(XmlUnsignedInt var1);

    public String getName();

    public STName xgetName();

    public void setName(String var1);

    public void xsetName(STName var1);

    public String getInitials();

    public STName xgetInitials();

    public void setInitials(String var1);

    public void xsetInitials(STName var1);

    public long getLastIdx();

    public XmlUnsignedInt xgetLastIdx();

    public void setLastIdx(long var1);

    public void xsetLastIdx(XmlUnsignedInt var1);

    public long getClrIdx();

    public XmlUnsignedInt xgetClrIdx();

    public void setClrIdx(long var1);

    public void xsetClrIdx(XmlUnsignedInt var1);

    public static final class Factory {
        public static CTCommentAuthor newInstance() {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTCommentAuthor newInstance(XmlOptions xmlOptions) {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTCommentAuthor parse(String string) throws XmlException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTCommentAuthor parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTCommentAuthor parse(File file) throws XmlException, IOException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTCommentAuthor parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTCommentAuthor parse(URL uRL) throws XmlException, IOException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTCommentAuthor parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTCommentAuthor parse(InputStream inputStream) throws XmlException, IOException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTCommentAuthor parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTCommentAuthor parse(Reader reader) throws XmlException, IOException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTCommentAuthor parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTCommentAuthor parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTCommentAuthor parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTCommentAuthor parse(Node node) throws XmlException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTCommentAuthor parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTCommentAuthor parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTCommentAuthor parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTCommentAuthor)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

