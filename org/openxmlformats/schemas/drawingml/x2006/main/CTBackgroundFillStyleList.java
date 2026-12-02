/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTGroupFillProperties
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTPatternFillProperties
 */
package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNoFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPatternFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSolidColorFillProperties;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTBackgroundFillStyleList
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTBackgroundFillStyleList.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctbackgroundfillstylelist13cftype");

    public List<CTNoFillProperties> getNoFillList();

    public CTNoFillProperties[] getNoFillArray();

    public CTNoFillProperties getNoFillArray(int var1);

    public int sizeOfNoFillArray();

    public void setNoFillArray(CTNoFillProperties[] var1);

    public void setNoFillArray(int var1, CTNoFillProperties var2);

    public CTNoFillProperties insertNewNoFill(int var1);

    public CTNoFillProperties addNewNoFill();

    public void removeNoFill(int var1);

    public List<CTSolidColorFillProperties> getSolidFillList();

    public CTSolidColorFillProperties[] getSolidFillArray();

    public CTSolidColorFillProperties getSolidFillArray(int var1);

    public int sizeOfSolidFillArray();

    public void setSolidFillArray(CTSolidColorFillProperties[] var1);

    public void setSolidFillArray(int var1, CTSolidColorFillProperties var2);

    public CTSolidColorFillProperties insertNewSolidFill(int var1);

    public CTSolidColorFillProperties addNewSolidFill();

    public void removeSolidFill(int var1);

    public List<CTGradientFillProperties> getGradFillList();

    public CTGradientFillProperties[] getGradFillArray();

    public CTGradientFillProperties getGradFillArray(int var1);

    public int sizeOfGradFillArray();

    public void setGradFillArray(CTGradientFillProperties[] var1);

    public void setGradFillArray(int var1, CTGradientFillProperties var2);

    public CTGradientFillProperties insertNewGradFill(int var1);

    public CTGradientFillProperties addNewGradFill();

    public void removeGradFill(int var1);

    public List<CTBlipFillProperties> getBlipFillList();

    public CTBlipFillProperties[] getBlipFillArray();

    public CTBlipFillProperties getBlipFillArray(int var1);

    public int sizeOfBlipFillArray();

    public void setBlipFillArray(CTBlipFillProperties[] var1);

    public void setBlipFillArray(int var1, CTBlipFillProperties var2);

    public CTBlipFillProperties insertNewBlipFill(int var1);

    public CTBlipFillProperties addNewBlipFill();

    public void removeBlipFill(int var1);

    public List<CTPatternFillProperties> getPattFillList();

    public CTPatternFillProperties[] getPattFillArray();

    public CTPatternFillProperties getPattFillArray(int var1);

    public int sizeOfPattFillArray();

    public void setPattFillArray(CTPatternFillProperties[] var1);

    public void setPattFillArray(int var1, CTPatternFillProperties var2);

    public CTPatternFillProperties insertNewPattFill(int var1);

    public CTPatternFillProperties addNewPattFill();

    public void removePattFill(int var1);

    public List<CTGroupFillProperties> getGrpFillList();

    public CTGroupFillProperties[] getGrpFillArray();

    public CTGroupFillProperties getGrpFillArray(int var1);

    public int sizeOfGrpFillArray();

    public void setGrpFillArray(CTGroupFillProperties[] var1);

    public void setGrpFillArray(int var1, CTGroupFillProperties var2);

    public CTGroupFillProperties insertNewGrpFill(int var1);

    public CTGroupFillProperties addNewGrpFill();

    public void removeGrpFill(int var1);

    public static final class Factory {
        public static CTBackgroundFillStyleList newInstance() {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTBackgroundFillStyleList newInstance(XmlOptions xmlOptions) {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTBackgroundFillStyleList parse(String string) throws XmlException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTBackgroundFillStyleList parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTBackgroundFillStyleList parse(File file) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTBackgroundFillStyleList parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTBackgroundFillStyleList parse(URL uRL) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTBackgroundFillStyleList parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTBackgroundFillStyleList parse(InputStream inputStream) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTBackgroundFillStyleList parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTBackgroundFillStyleList parse(Reader reader) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTBackgroundFillStyleList parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTBackgroundFillStyleList parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTBackgroundFillStyleList parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTBackgroundFillStyleList parse(Node node) throws XmlException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTBackgroundFillStyleList parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTBackgroundFillStyleList parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTBackgroundFillStyleList parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTBackgroundFillStyleList)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

