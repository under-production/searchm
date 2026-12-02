/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBackground
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBackground;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocumentBase;

public class CTDocumentBaseImpl
extends XmlComplexContentImpl
implements CTDocumentBase {
    private static final QName BACKGROUND$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "background");

    public CTDocumentBaseImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTBackground getBackground() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBackground cTBackground = null;
            cTBackground = (CTBackground)this.get_store().find_element_user(BACKGROUND$0, 0);
            if (cTBackground == null) {
                return null;
            }
            return cTBackground;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBackground() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BACKGROUND$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBackground(CTBackground cTBackground) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBackground cTBackground2 = null;
            cTBackground2 = (CTBackground)this.get_store().find_element_user(BACKGROUND$0, 0);
            if (cTBackground2 == null) {
                cTBackground2 = (CTBackground)this.get_store().add_element_user(BACKGROUND$0);
            }
            cTBackground2.set((XmlObject)cTBackground);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTBackground addNewBackground() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBackground cTBackground = null;
            cTBackground = (CTBackground)this.get_store().add_element_user(BACKGROUND$0);
            return cTBackground;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBackground() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BACKGROUND$0, 0);
        }
    }
}

