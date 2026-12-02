/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNumbering;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.NumberingDocument;

public class NumberingDocumentImpl
extends XmlComplexContentImpl
implements NumberingDocument {
    private static final QName NUMBERING$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numbering");

    public NumberingDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNumbering getNumbering() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNumbering cTNumbering = null;
            cTNumbering = (CTNumbering)((Object)this.get_store().find_element_user(NUMBERING$0, 0));
            if (cTNumbering == null) {
                return null;
            }
            return cTNumbering;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setNumbering(CTNumbering cTNumbering) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNumbering cTNumbering2 = null;
            cTNumbering2 = (CTNumbering)((Object)this.get_store().find_element_user(NUMBERING$0, 0));
            if (cTNumbering2 == null) {
                cTNumbering2 = (CTNumbering)((Object)this.get_store().add_element_user(NUMBERING$0));
            }
            cTNumbering2.set(cTNumbering);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNumbering addNewNumbering() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNumbering cTNumbering = null;
            cTNumbering = (CTNumbering)((Object)this.get_store().add_element_user(NUMBERING$0));
            return cTNumbering;
        }
    }
}

