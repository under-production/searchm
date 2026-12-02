/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthor;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTCommentAuthorList
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTCommentAuthorList.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctcommentauthorlisteb07type");

    public List<CTCommentAuthor> getCmAuthorList();

    public CTCommentAuthor[] getCmAuthorArray();

    public CTCommentAuthor getCmAuthorArray(int var1);

    public int sizeOfCmAuthorArray();

    public void setCmAuthorArray(CTCommentAuthor[] var1);

    public void setCmAuthorArray(int var1, CTCommentAuthor var2);

    public CTCommentAuthor insertNewCmAuthor(int var1);

    public CTCommentAuthor addNewCmAuthor();

    public void removeCmAuthor(int var1);

    public static final class Factory {
        public static CTCommentAuthorList newInstance() {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTCommentAuthorList newInstance(XmlOptions xmlOptions) {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTCommentAuthorList parse(String string) throws XmlException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTCommentAuthorList parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTCommentAuthorList parse(File file) throws XmlException, IOException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTCommentAuthorList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTCommentAuthorList parse(URL uRL) throws XmlException, IOException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTCommentAuthorList parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTCommentAuthorList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTCommentAuthorList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTCommentAuthorList parse(Reader reader) throws XmlException, IOException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTCommentAuthorList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTCommentAuthorList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTCommentAuthorList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTCommentAuthorList parse(Node node) throws XmlException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTCommentAuthorList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTCommentAuthorList parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTCommentAuthorList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTCommentAuthorList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

