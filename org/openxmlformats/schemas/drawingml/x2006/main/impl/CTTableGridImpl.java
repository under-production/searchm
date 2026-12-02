/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTTableGridImpl$1GridColList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCol;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableGrid;
import org.openxmlformats.schemas.drawingml.x2006.main.impl.CTTableGridImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTTableGridImpl
extends XmlComplexContentImpl
implements CTTableGrid {
    private static final QName GRIDCOL$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gridCol");

    public CTTableGridImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTTableCol> getGridColList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new GridColList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableCol[] getGridColArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(GRIDCOL$0, arrayList);
            CTTableCol[] cTTableColArray = new CTTableCol[arrayList.size()];
            arrayList.toArray(cTTableColArray);
            return cTTableColArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableCol getGridColArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableCol cTTableCol = null;
            cTTableCol = (CTTableCol)((Object)this.get_store().find_element_user(GRIDCOL$0, n));
            if (cTTableCol == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTTableCol;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfGridColArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GRIDCOL$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGridColArray(CTTableCol[] cTTableColArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTTableColArray, GRIDCOL$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGridColArray(int n, CTTableCol cTTableCol) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableCol cTTableCol2 = null;
            cTTableCol2 = (CTTableCol)((Object)this.get_store().find_element_user(GRIDCOL$0, n));
            if (cTTableCol2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTTableCol2.set(cTTableCol);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableCol insertNewGridCol(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableCol cTTableCol = null;
            cTTableCol = (CTTableCol)((Object)this.get_store().insert_element_user(GRIDCOL$0, n));
            return cTTableCol;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableCol addNewGridCol() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableCol cTTableCol = null;
            cTTableCol = (CTTableCol)((Object)this.get_store().add_element_user(GRIDCOL$0));
            return cTTableCol;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeGridCol(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GRIDCOL$0, n);
        }
    }
}

