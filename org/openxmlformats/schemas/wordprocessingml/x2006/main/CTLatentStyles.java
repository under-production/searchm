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
import java.util.List;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLsdException;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STOnOff;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTLatentStyles
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTLatentStyles.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctlatentstyles2e3atype");

    public List<CTLsdException> getLsdExceptionList();

    public CTLsdException[] getLsdExceptionArray();

    public CTLsdException getLsdExceptionArray(int var1);

    public int sizeOfLsdExceptionArray();

    public void setLsdExceptionArray(CTLsdException[] var1);

    public void setLsdExceptionArray(int var1, CTLsdException var2);

    public CTLsdException insertNewLsdException(int var1);

    public CTLsdException addNewLsdException();

    public void removeLsdException(int var1);

    public STOnOff.Enum getDefLockedState();

    public STOnOff xgetDefLockedState();

    public boolean isSetDefLockedState();

    public void setDefLockedState(STOnOff.Enum var1);

    public void xsetDefLockedState(STOnOff var1);

    public void unsetDefLockedState();

    public BigInteger getDefUIPriority();

    public STDecimalNumber xgetDefUIPriority();

    public boolean isSetDefUIPriority();

    public void setDefUIPriority(BigInteger var1);

    public void xsetDefUIPriority(STDecimalNumber var1);

    public void unsetDefUIPriority();

    public STOnOff.Enum getDefSemiHidden();

    public STOnOff xgetDefSemiHidden();

    public boolean isSetDefSemiHidden();

    public void setDefSemiHidden(STOnOff.Enum var1);

    public void xsetDefSemiHidden(STOnOff var1);

    public void unsetDefSemiHidden();

    public STOnOff.Enum getDefUnhideWhenUsed();

    public STOnOff xgetDefUnhideWhenUsed();

    public boolean isSetDefUnhideWhenUsed();

    public void setDefUnhideWhenUsed(STOnOff.Enum var1);

    public void xsetDefUnhideWhenUsed(STOnOff var1);

    public void unsetDefUnhideWhenUsed();

    public STOnOff.Enum getDefQFormat();

    public STOnOff xgetDefQFormat();

    public boolean isSetDefQFormat();

    public void setDefQFormat(STOnOff.Enum var1);

    public void xsetDefQFormat(STOnOff var1);

    public void unsetDefQFormat();

    public BigInteger getCount();

    public STDecimalNumber xgetCount();

    public boolean isSetCount();

    public void setCount(BigInteger var1);

    public void xsetCount(STDecimalNumber var1);

    public void unsetCount();

    public static final class Factory {
        public static CTLatentStyles newInstance() {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTLatentStyles newInstance(XmlOptions xmlOptions) {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTLatentStyles parse(String string) throws XmlException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTLatentStyles parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTLatentStyles parse(File file) throws XmlException, IOException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTLatentStyles parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTLatentStyles parse(URL uRL) throws XmlException, IOException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTLatentStyles parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTLatentStyles parse(InputStream inputStream) throws XmlException, IOException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTLatentStyles parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTLatentStyles parse(Reader reader) throws XmlException, IOException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTLatentStyles parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTLatentStyles parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTLatentStyles parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTLatentStyles parse(Node node) throws XmlException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTLatentStyles parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTLatentStyles parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTLatentStyles parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTLatentStyles)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

