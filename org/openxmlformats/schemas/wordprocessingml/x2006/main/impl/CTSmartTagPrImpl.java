/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAttr
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSmartTagPrImpl$1AttrList
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAttr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSmartTagPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTSmartTagPrImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTSmartTagPrImpl
extends XmlComplexContentImpl
implements CTSmartTagPr {
    private static final QName ATTR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "attr");

    public CTSmartTagPrImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTAttr> getAttrList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new AttrList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAttr[] getAttrArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(ATTR$0, arrayList);
            CTAttr[] cTAttrArray = new CTAttr[arrayList.size()];
            arrayList.toArray(cTAttrArray);
            return cTAttrArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAttr getAttrArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAttr cTAttr = null;
            cTAttr = (CTAttr)this.get_store().find_element_user(ATTR$0, n);
            if (cTAttr == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTAttr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfAttrArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ATTR$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAttrArray(CTAttr[] cTAttrArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTAttrArray, ATTR$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAttrArray(int n, CTAttr cTAttr) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAttr cTAttr2 = null;
            cTAttr2 = (CTAttr)this.get_store().find_element_user(ATTR$0, n);
            if (cTAttr2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTAttr2.set((XmlObject)cTAttr);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAttr insertNewAttr(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAttr cTAttr = null;
            cTAttr = (CTAttr)this.get_store().insert_element_user(ATTR$0, n);
            return cTAttr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAttr addNewAttr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAttr cTAttr = null;
            cTAttr = (CTAttr)this.get_store().add_element_user(ATTR$0);
            return cTAttr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeAttr(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ATTR$0, n);
        }
    }
}

