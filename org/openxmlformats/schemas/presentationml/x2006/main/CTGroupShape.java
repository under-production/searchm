/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify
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
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupShapeProperties;
import org.openxmlformats.schemas.presentationml.x2006.main.CTConnector;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGraphicalObjectFrame;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGroupShapeNonVisual;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPicture;
import org.openxmlformats.schemas.presentationml.x2006.main.CTShape;
import org.w3c.dom.Node;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface CTGroupShape
extends XmlObject {
    public static final SchemaType type = (SchemaType)XmlBeans.typeSystemForClassLoader(CTGroupShape.class.getClassLoader(), "schemaorg_apache_xmlbeans.system.sE130CAA0A01A7CDE5A2B4FEB8B311707").resolveHandle("ctgroupshape5b43type");

    public CTGroupShapeNonVisual getNvGrpSpPr();

    public void setNvGrpSpPr(CTGroupShapeNonVisual var1);

    public CTGroupShapeNonVisual addNewNvGrpSpPr();

    public CTGroupShapeProperties getGrpSpPr();

    public void setGrpSpPr(CTGroupShapeProperties var1);

    public CTGroupShapeProperties addNewGrpSpPr();

    public List<CTShape> getSpList();

    public CTShape[] getSpArray();

    public CTShape getSpArray(int var1);

    public int sizeOfSpArray();

    public void setSpArray(CTShape[] var1);

    public void setSpArray(int var1, CTShape var2);

    public CTShape insertNewSp(int var1);

    public CTShape addNewSp();

    public void removeSp(int var1);

    public List<CTGroupShape> getGrpSpList();

    public CTGroupShape[] getGrpSpArray();

    public CTGroupShape getGrpSpArray(int var1);

    public int sizeOfGrpSpArray();

    public void setGrpSpArray(CTGroupShape[] var1);

    public void setGrpSpArray(int var1, CTGroupShape var2);

    public CTGroupShape insertNewGrpSp(int var1);

    public CTGroupShape addNewGrpSp();

    public void removeGrpSp(int var1);

    public List<CTGraphicalObjectFrame> getGraphicFrameList();

    public CTGraphicalObjectFrame[] getGraphicFrameArray();

    public CTGraphicalObjectFrame getGraphicFrameArray(int var1);

    public int sizeOfGraphicFrameArray();

    public void setGraphicFrameArray(CTGraphicalObjectFrame[] var1);

    public void setGraphicFrameArray(int var1, CTGraphicalObjectFrame var2);

    public CTGraphicalObjectFrame insertNewGraphicFrame(int var1);

    public CTGraphicalObjectFrame addNewGraphicFrame();

    public void removeGraphicFrame(int var1);

    public List<CTConnector> getCxnSpList();

    public CTConnector[] getCxnSpArray();

    public CTConnector getCxnSpArray(int var1);

    public int sizeOfCxnSpArray();

    public void setCxnSpArray(CTConnector[] var1);

    public void setCxnSpArray(int var1, CTConnector var2);

    public CTConnector insertNewCxnSp(int var1);

    public CTConnector addNewCxnSp();

    public void removeCxnSp(int var1);

    public List<CTPicture> getPicList();

    public CTPicture[] getPicArray();

    public CTPicture getPicArray(int var1);

    public int sizeOfPicArray();

    public void setPicArray(CTPicture[] var1);

    public void setPicArray(int var1, CTPicture var2);

    public CTPicture insertNewPic(int var1);

    public CTPicture addNewPic();

    public void removePic(int var1);

    public CTExtensionListModify getExtLst();

    public boolean isSetExtLst();

    public void setExtLst(CTExtensionListModify var1);

    public CTExtensionListModify addNewExtLst();

    public void unsetExtLst();

    public static final class Factory {
        public static CTGroupShape newInstance() {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().newInstance(type, null);
        }

        public static CTGroupShape newInstance(XmlOptions xmlOptions) {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().newInstance(type, xmlOptions);
        }

        public static CTGroupShape parse(String string) throws XmlException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(string, type, null);
        }

        public static CTGroupShape parse(String string, XmlOptions xmlOptions) throws XmlException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(string, type, xmlOptions);
        }

        public static CTGroupShape parse(File file) throws XmlException, IOException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(file, type, null);
        }

        public static CTGroupShape parse(File file, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(file, type, xmlOptions);
        }

        public static CTGroupShape parse(URL uRL) throws XmlException, IOException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(uRL, type, null);
        }

        public static CTGroupShape parse(URL uRL, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(uRL, type, xmlOptions);
        }

        public static CTGroupShape parse(InputStream inputStream) throws XmlException, IOException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(inputStream, type, null);
        }

        public static CTGroupShape parse(InputStream inputStream, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(inputStream, type, xmlOptions);
        }

        public static CTGroupShape parse(Reader reader) throws XmlException, IOException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(reader, type, null);
        }

        public static CTGroupShape parse(Reader reader, XmlOptions xmlOptions) throws XmlException, IOException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(reader, type, xmlOptions);
        }

        public static CTGroupShape parse(XMLStreamReader xMLStreamReader) throws XmlException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, null);
        }

        public static CTGroupShape parse(XMLStreamReader xMLStreamReader, XmlOptions xmlOptions) throws XmlException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(xMLStreamReader, type, xmlOptions);
        }

        public static CTGroupShape parse(Node node) throws XmlException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(node, type, null);
        }

        public static CTGroupShape parse(Node node, XmlOptions xmlOptions) throws XmlException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(node, type, xmlOptions);
        }

        public static CTGroupShape parse(XMLInputStream xMLInputStream) throws XmlException, XMLStreamException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, null);
        }

        public static CTGroupShape parse(XMLInputStream xMLInputStream, XmlOptions xmlOptions) throws XmlException, XMLStreamException {
            return (CTGroupShape)XmlBeans.getContextTypeLoader().parse(xMLInputStream, type, xmlOptions);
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

