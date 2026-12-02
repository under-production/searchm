/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTControl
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
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLStreamException;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTControl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPictureBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTwipsMeasure;
import org.w3c.dom.Node;

public interface CTObject
extends CTPictureBase {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTObject.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctobject47c9type");

    public CTControl getControl();

    public boolean isSetControl();

    public void setControl(CTControl var1);

    public CTControl addNewControl();

    public void unsetControl();

    public BigInteger getDxaOrig();

    public STTwipsMeasure xgetDxaOrig();

    public boolean isSetDxaOrig();

    public void setDxaOrig(BigInteger var1);

    public void xsetDxaOrig(STTwipsMeasure var1);

    public void unsetDxaOrig();

    public BigInteger getDyaOrig();

    public STTwipsMeasure xgetDyaOrig();

    public boolean isSetDyaOrig();

    public void setDyaOrig(BigInteger var1);

    public void xsetDyaOrig(STTwipsMeasure var1);

    public void unsetDyaOrig();

    public static final class Factory {
        public static CTObject newInstance() {
            return (CTObject)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTObject newInstance(XmlOptions xmlOptions) {
            return (CTObject)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTObject parse(String string) throws XmlException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTObject parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTObject parse(File file) throws XmlException, IOException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTObject parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTObject parse(URL uRL) throws XmlException, IOException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTObject parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTObject parse(InputStream inputStream) throws XmlException, IOException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTObject parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTObject parse(Reader reader) throws XmlException, IOException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTObject parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTObject parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTObject parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTObject parse(Node node) throws XmlException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTObject parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTObject parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTObject parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTObject)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

