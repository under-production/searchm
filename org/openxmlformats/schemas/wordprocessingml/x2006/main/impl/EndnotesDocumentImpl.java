/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEndnotes;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.EndnotesDocument;

public class EndnotesDocumentImpl
extends XmlComplexContentImpl
implements EndnotesDocument {
    private static final QName ENDNOTES$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "endnotes");

    public EndnotesDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTEndnotes getEndnotes() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEndnotes cTEndnotes = null;
            cTEndnotes = (CTEndnotes)((Object)this.get_store().find_element_user(ENDNOTES$0, 0));
            if (cTEndnotes == null) {
                return null;
            }
            return cTEndnotes;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setEndnotes(CTEndnotes cTEndnotes) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEndnotes cTEndnotes2 = null;
            cTEndnotes2 = (CTEndnotes)((Object)this.get_store().find_element_user(ENDNOTES$0, 0));
            if (cTEndnotes2 == null) {
                cTEndnotes2 = (CTEndnotes)((Object)this.get_store().add_element_user(ENDNOTES$0));
            }
            cTEndnotes2.set(cTEndnotes);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTEndnotes addNewEndnotes() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEndnotes cTEndnotes = null;
            cTEndnotes = (CTEndnotes)((Object)this.get_store().add_element_user(ENDNOTES$0));
            return cTEndnotes;
        }
    }
}

