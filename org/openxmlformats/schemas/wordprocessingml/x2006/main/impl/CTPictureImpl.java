/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTControl
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTControl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPicture;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRel;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.CTPictureBaseImpl;

public class CTPictureImpl
extends CTPictureBaseImpl
implements CTPicture {
    private static final QName MOVIE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "movie");
    private static final QName CONTROL$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "control");

    public CTPictureImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTRel getMovie() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRel cTRel = null;
            cTRel = (CTRel)((Object)this.get_store().find_element_user(MOVIE$0, 0));
            if (cTRel == null) {
                return null;
            }
            return cTRel;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetMovie() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(MOVIE$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setMovie(CTRel cTRel) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRel cTRel2 = null;
            cTRel2 = (CTRel)((Object)this.get_store().find_element_user(MOVIE$0, 0));
            if (cTRel2 == null) {
                cTRel2 = (CTRel)((Object)this.get_store().add_element_user(MOVIE$0));
            }
            cTRel2.set(cTRel);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTRel addNewMovie() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTRel cTRel = null;
            cTRel = (CTRel)((Object)this.get_store().add_element_user(MOVIE$0));
            return cTRel;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetMovie() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(MOVIE$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTControl getControl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTControl cTControl = null;
            cTControl = (CTControl)this.get_store().find_element_user(CONTROL$2, 0);
            if (cTControl == null) {
                return null;
            }
            return cTControl;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetControl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CONTROL$2) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setControl(CTControl cTControl) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTControl cTControl2 = null;
            cTControl2 = (CTControl)this.get_store().find_element_user(CONTROL$2, 0);
            if (cTControl2 == null) {
                cTControl2 = (CTControl)this.get_store().add_element_user(CONTROL$2);
            }
            cTControl2.set((XmlObject)cTControl);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTControl addNewControl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTControl cTControl = null;
            cTControl = (CTControl)this.get_store().add_element_user(CONTROL$2);
            return cTControl;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetControl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CONTROL$2, 0);
        }
    }
}

