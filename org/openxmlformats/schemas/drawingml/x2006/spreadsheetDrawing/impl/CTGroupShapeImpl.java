/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl.CTGroupShapeImpl$1CxnSpList
 *  org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl.CTGroupShapeImpl$1GraphicFrameList
 *  org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl.CTGroupShapeImpl$1GrpSpList
 *  org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl.CTGroupShapeImpl$1PicList
 *  org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl.CTGroupShapeImpl$1SpList
 */
package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTConnector;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGraphicalObjectFrame;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGroupShape;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGroupShapeNonVisual;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTPicture;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShape;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl.CTGroupShapeImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTGroupShapeImpl
extends XmlComplexContentImpl
implements CTGroupShape {
    private static final QName NVGRPSPPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "nvGrpSpPr");
    private static final QName GRPSPPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "grpSpPr");
    private static final QName SP$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "sp");
    private static final QName GRPSP$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "grpSp");
    private static final QName GRAPHICFRAME$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "graphicFrame");
    private static final QName CXNSP$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "cxnSp");
    private static final QName PIC$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "pic");

    public CTGroupShapeImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGroupShapeNonVisual getNvGrpSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGroupShapeNonVisual cTGroupShapeNonVisual = null;
            cTGroupShapeNonVisual = (CTGroupShapeNonVisual)((Object)this.get_store().find_element_user(NVGRPSPPR$0, 0));
            if (cTGroupShapeNonVisual == null) {
                return null;
            }
            return cTGroupShapeNonVisual;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setNvGrpSpPr(CTGroupShapeNonVisual cTGroupShapeNonVisual) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGroupShapeNonVisual cTGroupShapeNonVisual2 = null;
            cTGroupShapeNonVisual2 = (CTGroupShapeNonVisual)((Object)this.get_store().find_element_user(NVGRPSPPR$0, 0));
            if (cTGroupShapeNonVisual2 == null) {
                cTGroupShapeNonVisual2 = (CTGroupShapeNonVisual)((Object)this.get_store().add_element_user(NVGRPSPPR$0));
            }
            cTGroupShapeNonVisual2.set(cTGroupShapeNonVisual);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGroupShapeNonVisual addNewNvGrpSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGroupShapeNonVisual cTGroupShapeNonVisual = null;
            cTGroupShapeNonVisual = (CTGroupShapeNonVisual)((Object)this.get_store().add_element_user(NVGRPSPPR$0));
            return cTGroupShapeNonVisual;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGroupShapeProperties getGrpSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGroupShapeProperties cTGroupShapeProperties = null;
            cTGroupShapeProperties = (CTGroupShapeProperties)((Object)this.get_store().find_element_user(GRPSPPR$2, 0));
            if (cTGroupShapeProperties == null) {
                return null;
            }
            return cTGroupShapeProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGrpSpPr(CTGroupShapeProperties cTGroupShapeProperties) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGroupShapeProperties cTGroupShapeProperties2 = null;
            cTGroupShapeProperties2 = (CTGroupShapeProperties)((Object)this.get_store().find_element_user(GRPSPPR$2, 0));
            if (cTGroupShapeProperties2 == null) {
                cTGroupShapeProperties2 = (CTGroupShapeProperties)((Object)this.get_store().add_element_user(GRPSPPR$2));
            }
            cTGroupShapeProperties2.set(cTGroupShapeProperties);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGroupShapeProperties addNewGrpSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGroupShapeProperties cTGroupShapeProperties = null;
            cTGroupShapeProperties = (CTGroupShapeProperties)((Object)this.get_store().add_element_user(GRPSPPR$2));
            return cTGroupShapeProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTShape> getSpList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new SpList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTShape[] getSpArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SP$4, arrayList);
            CTShape[] cTShapeArray = new CTShape[arrayList.size()];
            arrayList.toArray(cTShapeArray);
            return cTShapeArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTShape getSpArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShape cTShape = null;
            cTShape = (CTShape)((Object)this.get_store().find_element_user(SP$4, n));
            if (cTShape == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTShape;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfSpArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SP$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSpArray(CTShape[] cTShapeArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTShapeArray, SP$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSpArray(int n, CTShape cTShape) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShape cTShape2 = null;
            cTShape2 = (CTShape)((Object)this.get_store().find_element_user(SP$4, n));
            if (cTShape2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTShape2.set(cTShape);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTShape insertNewSp(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShape cTShape = null;
            cTShape = (CTShape)((Object)this.get_store().insert_element_user(SP$4, n));
            return cTShape;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTShape addNewSp() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShape cTShape = null;
            cTShape = (CTShape)((Object)this.get_store().add_element_user(SP$4));
            return cTShape;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeSp(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SP$4, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTGroupShape> getGrpSpList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new GrpSpList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGroupShape[] getGrpSpArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(GRPSP$6, arrayList);
            CTGroupShape[] cTGroupShapeArray = new CTGroupShape[arrayList.size()];
            arrayList.toArray(cTGroupShapeArray);
            return cTGroupShapeArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGroupShape getGrpSpArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGroupShape cTGroupShape = null;
            cTGroupShape = (CTGroupShape)((Object)this.get_store().find_element_user(GRPSP$6, n));
            if (cTGroupShape == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTGroupShape;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfGrpSpArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GRPSP$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGrpSpArray(CTGroupShape[] cTGroupShapeArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTGroupShapeArray, GRPSP$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGrpSpArray(int n, CTGroupShape cTGroupShape) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGroupShape cTGroupShape2 = null;
            cTGroupShape2 = (CTGroupShape)((Object)this.get_store().find_element_user(GRPSP$6, n));
            if (cTGroupShape2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTGroupShape2.set(cTGroupShape);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGroupShape insertNewGrpSp(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGroupShape cTGroupShape = null;
            cTGroupShape = (CTGroupShape)((Object)this.get_store().insert_element_user(GRPSP$6, n));
            return cTGroupShape;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGroupShape addNewGrpSp() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGroupShape cTGroupShape = null;
            cTGroupShape = (CTGroupShape)((Object)this.get_store().add_element_user(GRPSP$6));
            return cTGroupShape;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeGrpSp(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GRPSP$6, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTGraphicalObjectFrame> getGraphicFrameList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new GraphicFrameList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGraphicalObjectFrame[] getGraphicFrameArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(GRAPHICFRAME$8, arrayList);
            CTGraphicalObjectFrame[] cTGraphicalObjectFrameArray = new CTGraphicalObjectFrame[arrayList.size()];
            arrayList.toArray(cTGraphicalObjectFrameArray);
            return cTGraphicalObjectFrameArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGraphicalObjectFrame getGraphicFrameArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGraphicalObjectFrame cTGraphicalObjectFrame = null;
            cTGraphicalObjectFrame = (CTGraphicalObjectFrame)((Object)this.get_store().find_element_user(GRAPHICFRAME$8, n));
            if (cTGraphicalObjectFrame == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTGraphicalObjectFrame;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfGraphicFrameArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GRAPHICFRAME$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGraphicFrameArray(CTGraphicalObjectFrame[] cTGraphicalObjectFrameArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTGraphicalObjectFrameArray, GRAPHICFRAME$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGraphicFrameArray(int n, CTGraphicalObjectFrame cTGraphicalObjectFrame) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGraphicalObjectFrame cTGraphicalObjectFrame2 = null;
            cTGraphicalObjectFrame2 = (CTGraphicalObjectFrame)((Object)this.get_store().find_element_user(GRAPHICFRAME$8, n));
            if (cTGraphicalObjectFrame2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTGraphicalObjectFrame2.set(cTGraphicalObjectFrame);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGraphicalObjectFrame insertNewGraphicFrame(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGraphicalObjectFrame cTGraphicalObjectFrame = null;
            cTGraphicalObjectFrame = (CTGraphicalObjectFrame)((Object)this.get_store().insert_element_user(GRAPHICFRAME$8, n));
            return cTGraphicalObjectFrame;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGraphicalObjectFrame addNewGraphicFrame() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGraphicalObjectFrame cTGraphicalObjectFrame = null;
            cTGraphicalObjectFrame = (CTGraphicalObjectFrame)((Object)this.get_store().add_element_user(GRAPHICFRAME$8));
            return cTGraphicalObjectFrame;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeGraphicFrame(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GRAPHICFRAME$8, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTConnector> getCxnSpList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new CxnSpList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTConnector[] getCxnSpArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(CXNSP$10, arrayList);
            CTConnector[] cTConnectorArray = new CTConnector[arrayList.size()];
            arrayList.toArray(cTConnectorArray);
            return cTConnectorArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTConnector getCxnSpArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnector cTConnector = null;
            cTConnector = (CTConnector)((Object)this.get_store().find_element_user(CXNSP$10, n));
            if (cTConnector == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTConnector;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfCxnSpArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CXNSP$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCxnSpArray(CTConnector[] cTConnectorArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTConnectorArray, CXNSP$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCxnSpArray(int n, CTConnector cTConnector) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnector cTConnector2 = null;
            cTConnector2 = (CTConnector)((Object)this.get_store().find_element_user(CXNSP$10, n));
            if (cTConnector2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTConnector2.set(cTConnector);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTConnector insertNewCxnSp(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnector cTConnector = null;
            cTConnector = (CTConnector)((Object)this.get_store().insert_element_user(CXNSP$10, n));
            return cTConnector;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTConnector addNewCxnSp() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnector cTConnector = null;
            cTConnector = (CTConnector)((Object)this.get_store().add_element_user(CXNSP$10));
            return cTConnector;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeCxnSp(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CXNSP$10, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPicture> getPicList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new PicList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPicture[] getPicArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(PIC$12, arrayList);
            CTPicture[] cTPictureArray = new CTPicture[arrayList.size()];
            arrayList.toArray(cTPictureArray);
            return cTPictureArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPicture getPicArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPicture cTPicture = null;
            cTPicture = (CTPicture)((Object)this.get_store().find_element_user(PIC$12, n));
            if (cTPicture == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPicture;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfPicArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(PIC$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPicArray(CTPicture[] cTPictureArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPictureArray, PIC$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setPicArray(int n, CTPicture cTPicture) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPicture cTPicture2 = null;
            cTPicture2 = (CTPicture)((Object)this.get_store().find_element_user(PIC$12, n));
            if (cTPicture2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPicture2.set(cTPicture);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPicture insertNewPic(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPicture cTPicture = null;
            cTPicture = (CTPicture)((Object)this.get_store().insert_element_user(PIC$12, n));
            return cTPicture;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPicture addNewPic() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPicture cTPicture = null;
            cTPicture = (CTPicture)((Object)this.get_store().add_element_user(PIC$12));
            return cTPicture;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removePic(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(PIC$12, n);
        }
    }
}

