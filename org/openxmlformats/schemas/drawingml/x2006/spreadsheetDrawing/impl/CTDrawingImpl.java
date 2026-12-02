/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTAbsoluteAnchor
 *  org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl.CTDrawingImpl$1AbsoluteAnchorList
 *  org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl.CTDrawingImpl$1OneCellAnchorList
 *  org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl.CTDrawingImpl$1TwoCellAnchorList
 */
package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTAbsoluteAnchor;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTDrawing;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTOneCellAnchor;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTTwoCellAnchor;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl.CTDrawingImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTDrawingImpl
extends XmlComplexContentImpl
implements CTDrawing {
    private static final QName TWOCELLANCHOR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "twoCellAnchor");
    private static final QName ONECELLANCHOR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "oneCellAnchor");
    private static final QName ABSOLUTEANCHOR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "absoluteAnchor");

    public CTDrawingImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTTwoCellAnchor> getTwoCellAnchorList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new TwoCellAnchorList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTwoCellAnchor[] getTwoCellAnchorArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(TWOCELLANCHOR$0, arrayList);
            CTTwoCellAnchor[] cTTwoCellAnchorArray = new CTTwoCellAnchor[arrayList.size()];
            arrayList.toArray(cTTwoCellAnchorArray);
            return cTTwoCellAnchorArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTwoCellAnchor getTwoCellAnchorArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTwoCellAnchor cTTwoCellAnchor = null;
            cTTwoCellAnchor = (CTTwoCellAnchor)((Object)this.get_store().find_element_user(TWOCELLANCHOR$0, n));
            if (cTTwoCellAnchor == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTTwoCellAnchor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfTwoCellAnchorArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TWOCELLANCHOR$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTwoCellAnchorArray(CTTwoCellAnchor[] cTTwoCellAnchorArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTTwoCellAnchorArray, TWOCELLANCHOR$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTwoCellAnchorArray(int n, CTTwoCellAnchor cTTwoCellAnchor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTwoCellAnchor cTTwoCellAnchor2 = null;
            cTTwoCellAnchor2 = (CTTwoCellAnchor)((Object)this.get_store().find_element_user(TWOCELLANCHOR$0, n));
            if (cTTwoCellAnchor2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTTwoCellAnchor2.set(cTTwoCellAnchor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTwoCellAnchor insertNewTwoCellAnchor(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTwoCellAnchor cTTwoCellAnchor = null;
            cTTwoCellAnchor = (CTTwoCellAnchor)((Object)this.get_store().insert_element_user(TWOCELLANCHOR$0, n));
            return cTTwoCellAnchor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTwoCellAnchor addNewTwoCellAnchor() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTwoCellAnchor cTTwoCellAnchor = null;
            cTTwoCellAnchor = (CTTwoCellAnchor)((Object)this.get_store().add_element_user(TWOCELLANCHOR$0));
            return cTTwoCellAnchor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeTwoCellAnchor(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TWOCELLANCHOR$0, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTOneCellAnchor> getOneCellAnchorList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new OneCellAnchorList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOneCellAnchor[] getOneCellAnchorArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(ONECELLANCHOR$2, arrayList);
            CTOneCellAnchor[] cTOneCellAnchorArray = new CTOneCellAnchor[arrayList.size()];
            arrayList.toArray(cTOneCellAnchorArray);
            return cTOneCellAnchorArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOneCellAnchor getOneCellAnchorArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOneCellAnchor cTOneCellAnchor = null;
            cTOneCellAnchor = (CTOneCellAnchor)((Object)this.get_store().find_element_user(ONECELLANCHOR$2, n));
            if (cTOneCellAnchor == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTOneCellAnchor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfOneCellAnchorArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ONECELLANCHOR$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setOneCellAnchorArray(CTOneCellAnchor[] cTOneCellAnchorArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTOneCellAnchorArray, ONECELLANCHOR$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setOneCellAnchorArray(int n, CTOneCellAnchor cTOneCellAnchor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOneCellAnchor cTOneCellAnchor2 = null;
            cTOneCellAnchor2 = (CTOneCellAnchor)((Object)this.get_store().find_element_user(ONECELLANCHOR$2, n));
            if (cTOneCellAnchor2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTOneCellAnchor2.set(cTOneCellAnchor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOneCellAnchor insertNewOneCellAnchor(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOneCellAnchor cTOneCellAnchor = null;
            cTOneCellAnchor = (CTOneCellAnchor)((Object)this.get_store().insert_element_user(ONECELLANCHOR$2, n));
            return cTOneCellAnchor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTOneCellAnchor addNewOneCellAnchor() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOneCellAnchor cTOneCellAnchor = null;
            cTOneCellAnchor = (CTOneCellAnchor)((Object)this.get_store().add_element_user(ONECELLANCHOR$2));
            return cTOneCellAnchor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeOneCellAnchor(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ONECELLANCHOR$2, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTAbsoluteAnchor> getAbsoluteAnchorList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new AbsoluteAnchorList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAbsoluteAnchor[] getAbsoluteAnchorArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(ABSOLUTEANCHOR$4, arrayList);
            CTAbsoluteAnchor[] cTAbsoluteAnchorArray = new CTAbsoluteAnchor[arrayList.size()];
            arrayList.toArray(cTAbsoluteAnchorArray);
            return cTAbsoluteAnchorArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAbsoluteAnchor getAbsoluteAnchorArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAbsoluteAnchor cTAbsoluteAnchor = null;
            cTAbsoluteAnchor = (CTAbsoluteAnchor)this.get_store().find_element_user(ABSOLUTEANCHOR$4, n);
            if (cTAbsoluteAnchor == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTAbsoluteAnchor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfAbsoluteAnchorArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ABSOLUTEANCHOR$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAbsoluteAnchorArray(CTAbsoluteAnchor[] cTAbsoluteAnchorArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTAbsoluteAnchorArray, ABSOLUTEANCHOR$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAbsoluteAnchorArray(int n, CTAbsoluteAnchor cTAbsoluteAnchor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAbsoluteAnchor cTAbsoluteAnchor2 = null;
            cTAbsoluteAnchor2 = (CTAbsoluteAnchor)this.get_store().find_element_user(ABSOLUTEANCHOR$4, n);
            if (cTAbsoluteAnchor2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTAbsoluteAnchor2.set((XmlObject)cTAbsoluteAnchor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAbsoluteAnchor insertNewAbsoluteAnchor(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAbsoluteAnchor cTAbsoluteAnchor = null;
            cTAbsoluteAnchor = (CTAbsoluteAnchor)this.get_store().insert_element_user(ABSOLUTEANCHOR$4, n);
            return cTAbsoluteAnchor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAbsoluteAnchor addNewAbsoluteAnchor() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAbsoluteAnchor cTAbsoluteAnchor = null;
            cTAbsoluteAnchor = (CTAbsoluteAnchor)this.get_store().add_element_user(ABSOLUTEANCHOR$4);
            return cTAbsoluteAnchor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeAbsoluteAnchor(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ABSOLUTEANCHOR$4, n);
        }
    }
}

