/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.w3c.dom.Node;

public interface CTRelativeRect
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTRelativeRect.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctrelativerecta4ebtype");

    public int getL();

    public STPercentage xgetL();

    public boolean isSetL();

    public void setL(int var1);

    public void xsetL(STPercentage var1);

    public void unsetL();

    public int getT();

    public STPercentage xgetT();

    public boolean isSetT();

    public void setT(int var1);

    public void xsetT(STPercentage var1);

    public void unsetT();

    public int getR();

    public STPercentage xgetR();

    public boolean isSetR();

    public void setR(int var1);

    public void xsetR(STPercentage var1);

    public void unsetR();

    public int getB();

    public STPercentage xgetB();

    public boolean isSetB();

    public void setB(int var1);

    public void xsetB(STPercentage var1);

    public void unsetB();

    public static final class Factory {
        public static CTRelativeRect newInstance() {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTRelativeRect newInstance(XmlOptions xmlOptions) {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTRelativeRect parse(String string) throws XmlException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTRelativeRect parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTRelativeRect parse(File file) throws XmlException, IOException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTRelativeRect parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTRelativeRect parse(URL uRL) throws XmlException, IOException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTRelativeRect parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTRelativeRect parse(InputStream inputStream) throws XmlException, IOException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTRelativeRect parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTRelativeRect parse(Reader reader) throws XmlException, IOException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTRelativeRect parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTRelativeRect parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTRelativeRect parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTRelativeRect parse(Node node) throws XmlException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTRelativeRect parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTRelativeRect parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTRelativeRect parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTRelativeRect)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

