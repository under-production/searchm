/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTEffectContainer
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTScene3D
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTShape3D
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
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectContainer;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScene3D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShape3D;
import org.w3c.dom.Node;

public interface CTEffectStyleItem
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTEffectStyleItem.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("cteffectstyleitem05c4type");

    public CTEffectList getEffectLst();

    public boolean isSetEffectLst();

    public void setEffectLst(CTEffectList var1);

    public CTEffectList addNewEffectLst();

    public void unsetEffectLst();

    public CTEffectContainer getEffectDag();

    public boolean isSetEffectDag();

    public void setEffectDag(CTEffectContainer var1);

    public CTEffectContainer addNewEffectDag();

    public void unsetEffectDag();

    public CTScene3D getScene3D();

    public boolean isSetScene3D();

    public void setScene3D(CTScene3D var1);

    public CTScene3D addNewScene3D();

    public void unsetScene3D();

    public CTShape3D getSp3D();

    public boolean isSetSp3D();

    public void setSp3D(CTShape3D var1);

    public CTShape3D addNewSp3D();

    public void unsetSp3D();

    public static final class Factory {
        public static CTEffectStyleItem newInstance() {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTEffectStyleItem newInstance(XmlOptions xmlOptions) {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTEffectStyleItem parse(String string) throws XmlException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTEffectStyleItem parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTEffectStyleItem parse(File file) throws XmlException, IOException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTEffectStyleItem parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTEffectStyleItem parse(URL uRL) throws XmlException, IOException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTEffectStyleItem parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTEffectStyleItem parse(InputStream inputStream) throws XmlException, IOException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTEffectStyleItem parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTEffectStyleItem parse(Reader reader) throws XmlException, IOException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTEffectStyleItem parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTEffectStyleItem parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTEffectStyleItem parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTEffectStyleItem parse(Node node) throws XmlException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTEffectStyleItem parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTEffectStyleItem parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTEffectStyleItem parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTEffectStyleItem)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

