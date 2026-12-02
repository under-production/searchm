/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTGradientStopListImpl$1GsList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientStop;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientStopList;
import org.openxmlformats.schemas.drawingml.x2006.main.impl.CTGradientStopListImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTGradientStopListImpl
extends XmlComplexContentImpl
implements CTGradientStopList {
    private static final QName GS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gs");

    public CTGradientStopListImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTGradientStop> getGsList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new GsList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGradientStop[] getGsArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(GS$0, arrayList);
            CTGradientStop[] cTGradientStopArray = new CTGradientStop[arrayList.size()];
            arrayList.toArray(cTGradientStopArray);
            return cTGradientStopArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGradientStop getGsArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGradientStop cTGradientStop = null;
            cTGradientStop = (CTGradientStop)((Object)this.get_store().find_element_user(GS$0, n));
            if (cTGradientStop == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTGradientStop;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfGsArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GS$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGsArray(CTGradientStop[] cTGradientStopArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTGradientStopArray, GS$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGsArray(int n, CTGradientStop cTGradientStop) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGradientStop cTGradientStop2 = null;
            cTGradientStop2 = (CTGradientStop)((Object)this.get_store().find_element_user(GS$0, n));
            if (cTGradientStop2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTGradientStop2.set(cTGradientStop);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGradientStop insertNewGs(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGradientStop cTGradientStop = null;
            cTGradientStop = (CTGradientStop)((Object)this.get_store().insert_element_user(GS$0, n));
            return cTGradientStop;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGradientStop addNewGs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGradientStop cTGradientStop = null;
            cTGradientStop = (CTGradientStop)((Object)this.get_store().add_element_user(GS$0));
            return cTGradientStop;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeGs(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GS$0, n);
        }
    }
}

