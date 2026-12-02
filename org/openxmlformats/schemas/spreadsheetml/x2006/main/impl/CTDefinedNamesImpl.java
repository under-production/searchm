/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTDefinedNamesImpl$1DefinedNameList
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDefinedName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDefinedNames;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTDefinedNamesImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTDefinedNamesImpl
extends XmlComplexContentImpl
implements CTDefinedNames {
    private static final QName DEFINEDNAME$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "definedName");

    public CTDefinedNamesImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTDefinedName> getDefinedNameList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new DefinedNameList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDefinedName[] getDefinedNameArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(DEFINEDNAME$0, arrayList);
            CTDefinedName[] cTDefinedNameArray = new CTDefinedName[arrayList.size()];
            arrayList.toArray(cTDefinedNameArray);
            return cTDefinedNameArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDefinedName getDefinedNameArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDefinedName cTDefinedName = null;
            cTDefinedName = (CTDefinedName)((Object)this.get_store().find_element_user(DEFINEDNAME$0, n));
            if (cTDefinedName == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTDefinedName;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfDefinedNameArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DEFINEDNAME$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDefinedNameArray(CTDefinedName[] cTDefinedNameArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTDefinedNameArray, DEFINEDNAME$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setDefinedNameArray(int n, CTDefinedName cTDefinedName) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDefinedName cTDefinedName2 = null;
            cTDefinedName2 = (CTDefinedName)((Object)this.get_store().find_element_user(DEFINEDNAME$0, n));
            if (cTDefinedName2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTDefinedName2.set(cTDefinedName);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDefinedName insertNewDefinedName(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDefinedName cTDefinedName = null;
            cTDefinedName = (CTDefinedName)((Object)this.get_store().insert_element_user(DEFINEDNAME$0, n));
            return cTDefinedName;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTDefinedName addNewDefinedName() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDefinedName cTDefinedName = null;
            cTDefinedName = (CTDefinedName)((Object)this.get_store().add_element_user(DEFINEDNAME$0));
            return cTDefinedName;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeDefinedName(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DEFINEDNAME$0, n);
        }
    }
}

