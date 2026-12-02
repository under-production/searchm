/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTable;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.TableDocument;

public class TableDocumentImpl
extends XmlComplexContentImpl
implements TableDocument {
    private static final QName TABLE$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "table");

    public TableDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTable getTable() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTable cTTable = null;
            cTTable = (CTTable)((Object)this.get_store().find_element_user(TABLE$0, 0));
            if (cTTable == null) {
                return null;
            }
            return cTTable;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTable(CTTable cTTable) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTable cTTable2 = null;
            cTTable2 = (CTTable)((Object)this.get_store().find_element_user(TABLE$0, 0));
            if (cTTable2 == null) {
                cTTable2 = (CTTable)((Object)this.get_store().add_element_user(TABLE$0));
            }
            cTTable2.set(cTTable);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTable addNewTable() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTable cTTable = null;
            cTTable = (CTTable)((Object)this.get_store().add_element_user(TABLE$0));
            return cTTable;
        }
    }
}

