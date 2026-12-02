/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingShapeProps;
import org.openxmlformats.schemas.presentationml.x2006.main.CTApplicationNonVisualDrawingProps;
import org.openxmlformats.schemas.presentationml.x2006.main.CTShapeNonVisual;

public class CTShapeNonVisualImpl
extends XmlComplexContentImpl
implements CTShapeNonVisual {
    private static final QName CNVPR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cNvPr");
    private static final QName CNVSPPR$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cNvSpPr");
    private static final QName NVPR$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "nvPr");

    public CTShapeNonVisualImpl(SchemaType schemaType) {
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
    public CTNonVisualDrawingShapeProps getCNvSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNonVisualDrawingShapeProps cTNonVisualDrawingShapeProps = null;
            cTNonVisualDrawingShapeProps = (CTNonVisualDrawingShapeProps)((Object)this.get_store().find_element_user(CNVSPPR$2, 0));
            if (cTNonVisualDrawingShapeProps == null) {
                return null;
            }
            return cTNonVisualDrawingShapeProps;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setCNvSpPr(CTNonVisualDrawingShapeProps cTNonVisualDrawingShapeProps) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNonVisualDrawingShapeProps cTNonVisualDrawingShapeProps2 = null;
            cTNonVisualDrawingShapeProps2 = (CTNonVisualDrawingShapeProps)((Object)this.get_store().find_element_user(CNVSPPR$2, 0));
            if (cTNonVisualDrawingShapeProps2 == null) {
                cTNonVisualDrawingShapeProps2 = (CTNonVisualDrawingShapeProps)((Object)this.get_store().add_element_user(CNVSPPR$2));
            }
            cTNonVisualDrawingShapeProps2.set(cTNonVisualDrawingShapeProps);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNonVisualDrawingShapeProps addNewCNvSpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNonVisualDrawingShapeProps cTNonVisualDrawingShapeProps = null;
            cTNonVisualDrawingShapeProps = (CTNonVisualDrawingShapeProps)((Object)this.get_store().add_element_user(CNVSPPR$2));
            return cTNonVisualDrawingShapeProps;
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

