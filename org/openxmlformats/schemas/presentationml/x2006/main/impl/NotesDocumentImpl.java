/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesSlide;
import org.openxmlformats.schemas.presentationml.x2006.main.NotesDocument;

public class NotesDocumentImpl
extends XmlComplexContentImpl
implements NotesDocument {
    private static final QName NOTES$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "notes");

    public NotesDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNotesSlide getNotes() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNotesSlide cTNotesSlide = null;
            cTNotesSlide = (CTNotesSlide)((Object)this.get_store().find_element_user(NOTES$0, 0));
            if (cTNotesSlide == null) {
                return null;
            }
            return cTNotesSlide;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setNotes(CTNotesSlide cTNotesSlide) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNotesSlide cTNotesSlide2 = null;
            cTNotesSlide2 = (CTNotesSlide)((Object)this.get_store().find_element_user(NOTES$0, 0));
            if (cTNotesSlide2 == null) {
                cTNotesSlide2 = (CTNotesSlide)((Object)this.get_store().add_element_user(NOTES$0));
            }
            cTNotesSlide2.set(cTNotesSlide);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNotesSlide addNewNotes() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNotesSlide cTNotesSlide = null;
            cTNotesSlide = (CTNotesSlide)((Object)this.get_store().add_element_user(NOTES$0));
            return cTNotesSlide;
        }
    }
}

