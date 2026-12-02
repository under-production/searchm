/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTable;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableGrid;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableRow;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTTableImpl
extends XmlComplexContentImpl
implements CTTable {
    private static final QName TBLPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tblPr");
    private static final QName TBLGRID$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tblGrid");
    private static final QName TR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tr");

    public CTTableImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableProperties getTblPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableProperties cTTableProperties = null;
            cTTableProperties = (CTTableProperties)((Object)this.get_store().find_element_user(TBLPR$0, 0));
            if (cTTableProperties == null) {
                return null;
            }
            return cTTableProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetTblPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLPR$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTblPr(CTTableProperties cTTableProperties) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableProperties cTTableProperties2 = null;
            cTTableProperties2 = (CTTableProperties)((Object)this.get_store().find_element_user(TBLPR$0, 0));
            if (cTTableProperties2 == null) {
                cTTableProperties2 = (CTTableProperties)((Object)this.get_store().add_element_user(TBLPR$0));
            }
            cTTableProperties2.set(cTTableProperties);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableProperties addNewTblPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableProperties cTTableProperties = null;
            cTTableProperties = (CTTableProperties)((Object)this.get_store().add_element_user(TBLPR$0));
            return cTTableProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetTblPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLPR$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableGrid getTblGrid() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableGrid cTTableGrid = null;
            cTTableGrid = (CTTableGrid)((Object)this.get_store().find_element_user(TBLGRID$2, 0));
            if (cTTableGrid == null) {
                return null;
            }
            return cTTableGrid;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTblGrid(CTTableGrid cTTableGrid) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableGrid cTTableGrid2 = null;
            cTTableGrid2 = (CTTableGrid)((Object)this.get_store().find_element_user(TBLGRID$2, 0));
            if (cTTableGrid2 == null) {
                cTTableGrid2 = (CTTableGrid)((Object)this.get_store().add_element_user(TBLGRID$2));
            }
            cTTableGrid2.set(cTTableGrid);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableGrid addNewTblGrid() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableGrid cTTableGrid = null;
            cTTableGrid = (CTTableGrid)((Object)this.get_store().add_element_user(TBLGRID$2));
            return cTTableGrid;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTTableRow> getTrList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            /*
             * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
             */
            final class TrList
            extends AbstractList<CTTableRow> {
                TrList() {
                }

                @Override
                public CTTableRow get(int n) {
                    return CTTableImpl.this.getTrArray(n);
                }

                @Override
                public CTTableRow set(int n, CTTableRow cTTableRow) {
                    CTTableRow cTTableRow2 = CTTableImpl.this.getTrArray(n);
                    CTTableImpl.this.setTrArray(n, cTTableRow);
                    return cTTableRow2;
                }

                @Override
                public void add(int n, CTTableRow cTTableRow) {
                    CTTableImpl.this.insertNewTr(n).set(cTTableRow);
                }

                @Override
                public CTTableRow remove(int n) {
                    CTTableRow cTTableRow = CTTableImpl.this.getTrArray(n);
                    CTTableImpl.this.removeTr(n);
                    return cTTableRow;
                }

                @Override
                public int size() {
                    return CTTableImpl.this.sizeOfTrArray();
                }
            }
            return new TrList();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableRow[] getTrArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(TR$4, arrayList);
            CTTableRow[] cTTableRowArray = new CTTableRow[arrayList.size()];
            arrayList.toArray(cTTableRowArray);
            return cTTableRowArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableRow getTrArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableRow cTTableRow = null;
            cTTableRow = (CTTableRow)((Object)this.get_store().find_element_user(TR$4, n));
            if (cTTableRow == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTTableRow;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfTrArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TR$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTrArray(CTTableRow[] cTTableRowArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTTableRowArray, TR$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTrArray(int n, CTTableRow cTTableRow) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableRow cTTableRow2 = null;
            cTTableRow2 = (CTTableRow)((Object)this.get_store().find_element_user(TR$4, n));
            if (cTTableRow2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTTableRow2.set(cTTableRow);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableRow insertNewTr(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableRow cTTableRow = null;
            cTTableRow = (CTTableRow)((Object)this.get_store().insert_element_user(TR$4, n));
            return cTTableRow;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTTableRow addNewTr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTableRow cTTableRow = null;
            cTTableRow = (CTTableRow)((Object)this.get_store().add_element_user(TR$4));
            return cTTableRow;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeTr(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TR$4, n);
        }
    }
}

