/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTTextTabStopListImpl$1TabList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextTabStop;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextTabStopList;
import org.openxmlformats.schemas.drawingml.x2006.main.impl.CTTextTabStopListImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTTextTabStopListImpl
extends XmlComplexContentImpl
implements CTTextTabStopList {
    private static final QName TAB$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tab");

    public CTTextTabStopListImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTTextTabStop> getTabList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new TabList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextTabStop[] getTabArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(TAB$0, arrayList);
            CTTextTabStop[] cTTextTabStopArray = new CTTextTabStop[arrayList.size()];
            arrayList.toArray(cTTextTabStopArray);
            return cTTextTabStopArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextTabStop getTabArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextTabStop cTTextTabStop = null;
            cTTextTabStop = (CTTextTabStop)((Object)this.get_store().find_element_user(TAB$0, n));
            if (cTTextTabStop == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTTextTabStop;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfTabArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TAB$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTabArray(CTTextTabStop[] cTTextTabStopArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTTextTabStopArray, TAB$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTabArray(int n, CTTextTabStop cTTextTabStop) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextTabStop cTTextTabStop2 = null;
            cTTextTabStop2 = (CTTextTabStop)((Object)this.get_store().find_element_user(TAB$0, n));
            if (cTTextTabStop2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTTextTabStop2.set(cTTextTabStop);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextTabStop insertNewTab(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextTabStop cTTextTabStop = null;
            cTTextTabStop = (CTTextTabStop)((Object)this.get_store().insert_element_user(TAB$0, n));
            return cTTextTabStop;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTextTabStop addNewTab() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextTabStop cTTextTabStop = null;
            cTTextTabStop = (CTTextTabStop)((Object)this.get_store().add_element_user(TAB$0));
            return cTTextTabStop;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeTab(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TAB$0, n);
        }
    }
}

