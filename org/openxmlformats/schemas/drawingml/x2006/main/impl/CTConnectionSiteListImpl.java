/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTConnectionSite
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTConnectionSiteListImpl$1CxnList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnectionSite;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnectionSiteList;
import org.openxmlformats.schemas.drawingml.x2006.main.impl.CTConnectionSiteListImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTConnectionSiteListImpl
extends XmlComplexContentImpl
implements CTConnectionSiteList {
    private static final QName CXN$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cxn");

    public CTConnectionSiteListImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTConnectionSite> getCxnList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new CxnList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTConnectionSite[] getCxnArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(CXN$0, arrayList);
            CTConnectionSite[] cTConnectionSiteArray = new CTConnectionSite[arrayList.size()];
            arrayList.toArray(cTConnectionSiteArray);
            return cTConnectionSiteArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTConnectionSite getCxnArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnectionSite cTConnectionSite = null;
            cTConnectionSite = (CTConnectionSite)this.get_store().find_element_user(CXN$0, n);
            if (cTConnectionSite == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTConnectionSite;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfCxnArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CXN$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCxnArray(CTConnectionSite[] cTConnectionSiteArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTConnectionSiteArray, CXN$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCxnArray(int n, CTConnectionSite cTConnectionSite) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnectionSite cTConnectionSite2 = null;
            cTConnectionSite2 = (CTConnectionSite)this.get_store().find_element_user(CXN$0, n);
            if (cTConnectionSite2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTConnectionSite2.set((XmlObject)cTConnectionSite);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTConnectionSite insertNewCxn(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnectionSite cTConnectionSite = null;
            cTConnectionSite = (CTConnectionSite)this.get_store().insert_element_user(CXN$0, n);
            return cTConnectionSite;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTConnectionSite addNewCxn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnectionSite cTConnectionSite = null;
            cTConnectionSite = (CTConnectionSite)this.get_store().add_element_user(CXN$0);
            return cTConnectionSite;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeCxn(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CXN$0, n);
        }
    }
}

