/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTBookViewsImpl$1WorkbookViewList
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBookView;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBookViews;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTBookViewsImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTBookViewsImpl
extends XmlComplexContentImpl
implements CTBookViews {
    private static final QName WORKBOOKVIEW$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "workbookView");

    public CTBookViewsImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBookView> getWorkbookViewList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new WorkbookViewList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBookView[] getWorkbookViewArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(WORKBOOKVIEW$0, arrayList);
            CTBookView[] cTBookViewArray = new CTBookView[arrayList.size()];
            arrayList.toArray(cTBookViewArray);
            return cTBookViewArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBookView getWorkbookViewArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBookView cTBookView = null;
            cTBookView = (CTBookView)((Object)this.get_store().find_element_user(WORKBOOKVIEW$0, n));
            if (cTBookView == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBookView;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfWorkbookViewArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(WORKBOOKVIEW$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setWorkbookViewArray(CTBookView[] cTBookViewArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTBookViewArray, WORKBOOKVIEW$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setWorkbookViewArray(int n, CTBookView cTBookView) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBookView cTBookView2 = null;
            cTBookView2 = (CTBookView)((Object)this.get_store().find_element_user(WORKBOOKVIEW$0, n));
            if (cTBookView2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBookView2.set(cTBookView);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBookView insertNewWorkbookView(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBookView cTBookView = null;
            cTBookView = (CTBookView)((Object)this.get_store().insert_element_user(WORKBOOKVIEW$0, n));
            return cTBookView;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBookView addNewWorkbookView() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBookView cTBookView = null;
            cTBookView = (CTBookView)((Object)this.get_store().add_element_user(WORKBOOKVIEW$0));
            return cTBookView;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeWorkbookView(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(WORKBOOKVIEW$0, n);
        }
    }
}

