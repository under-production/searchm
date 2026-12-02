/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTPolarAdjustHandle
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTXYAdjustHandle
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTAdjustHandleListImpl$1AhPolarList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTAdjustHandleListImpl$1AhXYList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjustHandleList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPolarAdjustHandle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTXYAdjustHandle;
import org.openxmlformats.schemas.drawingml.x2006.main.impl.CTAdjustHandleListImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTAdjustHandleListImpl
extends XmlComplexContentImpl
implements CTAdjustHandleList {
    private static final QName AHXY$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ahXY");
    private static final QName AHPOLAR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ahPolar");

    public CTAdjustHandleListImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTXYAdjustHandle> getAhXYList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new AhXYList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTXYAdjustHandle[] getAhXYArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(AHXY$0, arrayList);
            CTXYAdjustHandle[] cTXYAdjustHandleArray = new CTXYAdjustHandle[arrayList.size()];
            arrayList.toArray(cTXYAdjustHandleArray);
            return cTXYAdjustHandleArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTXYAdjustHandle getAhXYArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTXYAdjustHandle cTXYAdjustHandle = null;
            cTXYAdjustHandle = (CTXYAdjustHandle)this.get_store().find_element_user(AHXY$0, n);
            if (cTXYAdjustHandle == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTXYAdjustHandle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfAhXYArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(AHXY$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAhXYArray(CTXYAdjustHandle[] cTXYAdjustHandleArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTXYAdjustHandleArray, AHXY$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAhXYArray(int n, CTXYAdjustHandle cTXYAdjustHandle) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTXYAdjustHandle cTXYAdjustHandle2 = null;
            cTXYAdjustHandle2 = (CTXYAdjustHandle)this.get_store().find_element_user(AHXY$0, n);
            if (cTXYAdjustHandle2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTXYAdjustHandle2.set((XmlObject)cTXYAdjustHandle);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTXYAdjustHandle insertNewAhXY(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTXYAdjustHandle cTXYAdjustHandle = null;
            cTXYAdjustHandle = (CTXYAdjustHandle)this.get_store().insert_element_user(AHXY$0, n);
            return cTXYAdjustHandle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTXYAdjustHandle addNewAhXY() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTXYAdjustHandle cTXYAdjustHandle = null;
            cTXYAdjustHandle = (CTXYAdjustHandle)this.get_store().add_element_user(AHXY$0);
            return cTXYAdjustHandle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeAhXY(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(AHXY$0, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPolarAdjustHandle> getAhPolarList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new AhPolarList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPolarAdjustHandle[] getAhPolarArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(AHPOLAR$2, arrayList);
            CTPolarAdjustHandle[] cTPolarAdjustHandleArray = new CTPolarAdjustHandle[arrayList.size()];
            arrayList.toArray(cTPolarAdjustHandleArray);
            return cTPolarAdjustHandleArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPolarAdjustHandle getAhPolarArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPolarAdjustHandle cTPolarAdjustHandle = null;
            cTPolarAdjustHandle = (CTPolarAdjustHandle)this.get_store().find_element_user(AHPOLAR$2, n);
            if (cTPolarAdjustHandle == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPolarAdjustHandle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfAhPolarArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(AHPOLAR$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAhPolarArray(CTPolarAdjustHandle[] cTPolarAdjustHandleArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTPolarAdjustHandleArray, AHPOLAR$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAhPolarArray(int n, CTPolarAdjustHandle cTPolarAdjustHandle) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPolarAdjustHandle cTPolarAdjustHandle2 = null;
            cTPolarAdjustHandle2 = (CTPolarAdjustHandle)this.get_store().find_element_user(AHPOLAR$2, n);
            if (cTPolarAdjustHandle2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPolarAdjustHandle2.set((XmlObject)cTPolarAdjustHandle);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPolarAdjustHandle insertNewAhPolar(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPolarAdjustHandle cTPolarAdjustHandle = null;
            cTPolarAdjustHandle = (CTPolarAdjustHandle)this.get_store().insert_element_user(AHPOLAR$2, n);
            return cTPolarAdjustHandle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPolarAdjustHandle addNewAhPolar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPolarAdjustHandle cTPolarAdjustHandle = null;
            cTPolarAdjustHandle = (CTPolarAdjustHandle)this.get_store().add_element_user(AHPOLAR$2);
            return cTPolarAdjustHandle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeAhPolar(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(AHPOLAR$2, n);
        }
    }
}

