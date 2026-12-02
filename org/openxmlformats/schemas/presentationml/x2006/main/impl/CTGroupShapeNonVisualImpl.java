/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGroupDrawingShapeProps;
import org.openxmlformats.schemas.presentationml.x2006.main.CTApplicationNonVisualDrawingProps;
import org.openxmlformats.schemas.presentationml.x2006.main.CTGroupShapeNonVisual;

public class CTGroupShapeNonVisualImpl
extends XmlComplexContentImpl
implements CTGroupShapeNonVisual {
    private static final QName CNVPR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cNvPr");
    private static final QName CNVGRPSPPR$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cNvGrpSpPr");
    private static final QName NVPR$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "nvPr");

    public CTGroupShapeNonVisualImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNonVisualDrawingProps getCNvPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNonVisualDrawingProps cTNonVisualDrawingProps = null;
            cTNonVisualDrawingProps = (CTNonVisualDrawingProps)((Object)this.get_store().find_element_user(CNVPR$0, 0));
            if (cTNonVisualDrawingProps == null) {
                return null;
            }
            return cTNonVisualDrawingProps;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setCNvPr(CTNonVisualDrawingProps cTNonVisualDrawingProps) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNonVisualDrawingProps cTNonVisualDrawingProps2 = null;
            cTNonVisualDrawingProps2 = (CTNonVisualDrawingProps)((Object)this.get_store().find_element_user(CNVPR$0, 0));
            if (cTNonVisualDrawingProps2 == null) {
                cTNonVisualDrawingProps2 = (CTNonVisualDrawingProps)((Object)this.get_store().add_element_user(CNVPR$0));
            }
            cTNonVisualDrawingProps2.set(cTNonVisualDrawingProps);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNonVisualDrawingProps addNewCNvPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNonVisualDrawingProps cTNonVisualDrawingProps = null;
            cTNonVisualDrawingProps = (CTNonVisualDrawingProps)((Object)this.get_store().add_element_user(CNVPR$0));
            return cTNonVisualDrawingProps;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNonVisualGroupDrawingShapeProps getCNvGrpSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNonVisualGroupDrawingShapeProps cTNonVisualGroupDrawingShapeProps = null;
            cTNonVisualGroupDrawingShapeProps = (CTNonVisualGroupDrawingShapeProps)((Object)this.get_store().find_element_user(CNVGRPSPPR$2, 0));
            if (cTNonVisualGroupDrawingShapeProps == null) {
                return null;
            }
            return cTNonVisualGroupDrawingShapeProps;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setCNvGrpSpPr(CTNonVisualGroupDrawingShapeProps cTNonVisualGroupDrawingShapeProps) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNonVisualGroupDrawingShapeProps cTNonVisualGroupDrawingShapeProps2 = null;
            cTNonVisualGroupDrawingShapeProps2 = (CTNonVisualGroupDrawingShapeProps)((Object)this.get_store().find_element_user(CNVGRPSPPR$2, 0));
            if (cTNonVisualGroupDrawingShapeProps2 == null) {
                cTNonVisualGroupDrawingShapeProps2 = (CTNonVisualGroupDrawingShapeProps)((Object)this.get_store().add_element_user(CNVGRPSPPR$2));
            }
            cTNonVisualGroupDrawingShapeProps2.set(cTNonVisualGroupDrawingShapeProps);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNonVisualGroupDrawingShapeProps addNewCNvGrpSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNonVisualGroupDrawingShapeProps cTNonVisualGroupDrawingShapeProps = null;
            cTNonVisualGroupDrawingShapeProps = (CTNonVisualGroupDrawingShapeProps)((Object)this.get_store().add_element_user(CNVGRPSPPR$2));
            return cTNonVisualGroupDrawingShapeProps;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTApplicationNonVisualDrawingProps getNvPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTApplicationNonVisualDrawingProps cTApplicationNonVisualDrawingProps = null;
            cTApplicationNonVisualDrawingProps = (CTApplicationNonVisualDrawingProps)((Object)this.get_store().find_element_user(NVPR$4, 0));
            if (cTApplicationNonVisualDrawingProps == null) {
                return null;
            }
            return cTApplicationNonVisualDrawingProps;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setNvPr(CTApplicationNonVisualDrawingProps cTApplicationNonVisualDrawingProps) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTApplicationNonVisualDrawingProps cTApplicationNonVisualDrawingProps2 = null;
            cTApplicationNonVisualDrawingProps2 = (CTApplicationNonVisualDrawingProps)((Object)this.get_store().find_element_user(NVPR$4, 0));
            if (cTApplicationNonVisualDrawingProps2 == null) {
                cTApplicationNonVisualDrawingProps2 = (CTApplicationNonVisualDrawingProps)((Object)this.get_store().add_element_user(NVPR$4));
            }
            cTApplicationNonVisualDrawingProps2.set(cTApplicationNonVisualDrawingProps);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTApplicationNonVisualDrawingProps addNewNvPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTApplicationNonVisualDrawingProps cTApplicationNonVisualDrawingProps = null;
            cTApplicationNonVisualDrawingProps = (CTApplicationNonVisualDrawingProps)((Object)this.get_store().add_element_user(NVPR$4));
            return cTApplicationNonVisualDrawingProps;
        }
    }
}

