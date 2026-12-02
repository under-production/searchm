/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChangeNumbering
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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChange;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChangeNumbering;
import org.w3c.dom.Node;

public interface CTNumPr
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTNumPr.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctnumpr16aatype");

    public CTDecimalNumber getIlvl();

    public boolean isSetIlvl();

    public void setIlvl(CTDecimalNumber var1);

    public CTDecimalNumber addNewIlvl();

    public void unsetIlvl();

    public CTDecimalNumber getNumId();

    public boolean isSetNumId();

    public void setNumId(CTDecimalNumber var1);

    public CTDecimalNumber addNewNumId();

    public void unsetNumId();

    public CTTrackChangeNumbering getNumberingChange();

    public boolean isSetNumberingChange();

    public void setNumberingChange(CTTrackChangeNumbering var1);

    public CTTrackChangeNumbering addNewNumberingChange();

    public void unsetNumberingChange();

    public CTTrackChange getIns();

    public boolean isSetIns();

    public void setIns(CTTrackChange var1);

    public CTTrackChange addNewIns();

    public void unsetIns();

    public static final class Factory {
        public static CTNumPr newInstance() {
            return (CTNumPr)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTNumPr newInstance(XmlOptions xmlOptions) {
            return (CTNumPr)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTNumPr parse(String string) throws XmlException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTNumPr parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTNumPr parse(File file) throws XmlException, IOException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTNumPr parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTNumPr parse(URL uRL) throws XmlException, IOException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTNumPr parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTNumPr parse(InputStream inputStream) throws XmlException, IOException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTNumPr parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTNumPr parse(Reader reader) throws XmlException, IOException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTNumPr parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTNumPr parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTNumPr parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTNumPr parse(Node node) throws XmlException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTNumPr parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTNumPr parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTNumPr parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTNumPr)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

