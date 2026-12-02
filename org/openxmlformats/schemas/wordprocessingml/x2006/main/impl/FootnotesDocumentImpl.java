/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFootnotes;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.FootnotesDocument;

public class FootnotesDocumentImpl
extends XmlComplexContentImpl
implements FootnotesDocument {
    private static final QName FOOTNOTES$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "footnotes");

    public FootnotesDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFootnotes getFootnotes() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFootnotes cTFootnotes = null;
            cTFootnotes = (CTFootnotes)((Object)this.get_store().find_element_user(FOOTNOTES$0, 0));
            if (cTFootnotes == null) {
                return null;
            }
            return cTFootnotes;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setFootnotes(CTFootnotes cTFootnotes) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFootnotes cTFootnotes2 = null;
            cTFootnotes2 = (CTFootnotes)((Object)this.get_store().find_element_user(FOOTNOTES$0, 0));
            if (cTFootnotes2 == null) {
                cTFootnotes2 = (CTFootnotes)((Object)this.get_store().add_element_user(FOOTNOTES$0));
            }
            cTFootnotes2.set(cTFootnotes);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFootnotes addNewFootnotes() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFootnotes cTFootnotes = null;
            cTFootnotes = (CTFootnotes)((Object)this.get_store().add_element_user(FOOTNOTES$0));
            return cTFootnotes;
        }
    }
}

