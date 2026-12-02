/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLongHexNumber
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLvl
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTMultiLevelType
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigInteger;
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
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLongHexNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLvl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTMultiLevelType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTAbstractNum
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTAbstractNum.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctabstractnum588etype");

    public CTLongHexNumber getNsid();

    public boolean isSetNsid();

    public void setNsid(CTLongHexNumber var1);

    public CTLongHexNumber addNewNsid();

    public void unsetNsid();

    public CTMultiLevelType getMultiLevelType();

    public boolean isSetMultiLevelType();

    public void setMultiLevelType(CTMultiLevelType var1);

    public CTMultiLevelType addNewMultiLevelType();

    public void unsetMultiLevelType();

    public CTLongHexNumber getTmpl();

    public boolean isSetTmpl();

    public void setTmpl(CTLongHexNumber var1);

    public CTLongHexNumber addNewTmpl();

    public void unsetTmpl();

    public CTString getName();

    public boolean isSetName();

    public void setName(CTString var1);

    public CTString addNewName();

    public void unsetName();

    public CTString getStyleLink();

    public boolean isSetStyleLink();

    public void setStyleLink(CTString var1);

    public CTString addNewStyleLink();

    public void unsetStyleLink();

    public CTString getNumStyleLink();

    public boolean isSetNumStyleLink();

    public void setNumStyleLink(CTString var1);

    public CTString addNewNumStyleLink();

    public void unsetNumStyleLink();

    public List<CTLvl> getLvlList();

    public CTLvl[] getLvlArray();

    public CTLvl getLvlArray(int var1);

    public int sizeOfLvlArray();

    public void setLvlArray(CTLvl[] var1);

    public void setLvlArray(int var1, CTLvl var2);

    public CTLvl insertNewLvl(int var1);

    public CTLvl addNewLvl();

    public void removeLvl(int var1);

    public BigInteger getAbstractNumId();

    public STDecimalNumber xgetAbstractNumId();

    public void setAbstractNumId(BigInteger var1);

    public void xsetAbstractNumId(STDecimalNumber var1);

    public static final class Factory {
        public static CTAbstractNum newInstance() {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTAbstractNum newInstance(XmlOptions xmlOptions) {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTAbstractNum parse(String string) throws XmlException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTAbstractNum parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTAbstractNum parse(File file) throws XmlException, IOException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTAbstractNum parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTAbstractNum parse(URL uRL) throws XmlException, IOException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTAbstractNum parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTAbstractNum parse(InputStream inputStream) throws XmlException, IOException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTAbstractNum parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTAbstractNum parse(Reader reader) throws XmlException, IOException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTAbstractNum parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTAbstractNum parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTAbstractNum parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTAbstractNum parse(Node node) throws XmlException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTAbstractNum parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTAbstractNum parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTAbstractNum parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTAbstractNum)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

