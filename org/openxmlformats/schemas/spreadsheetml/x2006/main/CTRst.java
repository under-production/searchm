/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPhoneticRun
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPhoneticPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPhoneticRun;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRElt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STXstring;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTRst
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTRst.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctrsta472type");

    public String getT();

    public STXstring xgetT();

    public boolean isSetT();

    public void setT(String var1);

    public void xsetT(STXstring var1);

    public void unsetT();

    public List<CTRElt> getRList();

    public CTRElt[] getRArray();

    public CTRElt getRArray(int var1);

    public int sizeOfRArray();

    public void setRArray(CTRElt[] var1);

    public void setRArray(int var1, CTRElt var2);

    public CTRElt insertNewR(int var1);

    public CTRElt addNewR();

    public void removeR(int var1);

    public List<CTPhoneticRun> getRPhList();

    public CTPhoneticRun[] getRPhArray();

    public CTPhoneticRun getRPhArray(int var1);

    public int sizeOfRPhArray();

    public void setRPhArray(CTPhoneticRun[] var1);

    public void setRPhArray(int var1, CTPhoneticRun var2);

    public CTPhoneticRun insertNewRPh(int var1);

    public CTPhoneticRun addNewRPh();

    public void removeRPh(int var1);

    public CTPhoneticPr getPhoneticPr();

    public boolean isSetPhoneticPr();

    public void setPhoneticPr(CTPhoneticPr var1);

    public CTPhoneticPr addNewPhoneticPr();

    public void unsetPhoneticPr();

    public static final class Factory {
        public static CTRst newInstance() {
            return (CTRst)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTRst newInstance(XmlOptions xmlOptions) {
            return (CTRst)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTRst parse(String string) throws XmlException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTRst parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTRst parse(File file) throws XmlException, IOException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTRst parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTRst parse(URL uRL) throws XmlException, IOException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTRst parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTRst parse(InputStream inputStream) throws XmlException, IOException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTRst parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTRst parse(Reader reader) throws XmlException, IOException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTRst parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTRst parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTRst parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTRst parse(Node node) throws XmlException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTRst parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTRst parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTRst parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTRst)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

