/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeStyleSheet;
import org.openxmlformats.schemas.drawingml.x2006.main.ThemeDocument;

public class ThemeDocumentImpl
extends XmlComplexContentImpl
implements ThemeDocument {
    private static final QName THEME$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "theme");

    public ThemeDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOfficeStyleSheet getTheme() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfficeStyleSheet cTOfficeStyleSheet = null;
            cTOfficeStyleSheet = (CTOfficeStyleSheet)((Object)this.get_store().find_element_user(THEME$0, 0));
            if (cTOfficeStyleSheet == null) {
                return null;
            }
            return cTOfficeStyleSheet;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTheme(CTOfficeStyleSheet cTOfficeStyleSheet) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfficeStyleSheet cTOfficeStyleSheet2 = null;
            cTOfficeStyleSheet2 = (CTOfficeStyleSheet)((Object)this.get_store().find_element_user(THEME$0, 0));
            if (cTOfficeStyleSheet2 == null) {
                cTOfficeStyleSheet2 = (CTOfficeStyleSheet)((Object)this.get_store().add_element_user(THEME$0));
            }
            cTOfficeStyleSheet2.set(cTOfficeStyleSheet);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOfficeStyleSheet addNewTheme() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfficeStyleSheet cTOfficeStyleSheet = null;
            cTOfficeStyleSheet = (CTOfficeStyleSheet)((Object)this.get_store().add_element_user(THEME$0));
            return cTOfficeStyleSheet;
        }
    }
}

