/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.CTGradientFill
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTGradientFill;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPatternFill;

public class CTFillImpl
extends XmlComplexContentImpl
implements CTFill {
    private static final QName PATTERNFILL$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "patternFill");
    private static final QName GRADIENTFILL$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "gradientFill");

    public CTFillImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTPatternFill getPatternFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPatternFill cTPatternFill = null;
            cTPatternFill = (CTPatternFill)((Object)this.get_store().find_element_user(PATTERNFILL$0, 0));
            if (cTPatternFill == null) {
                return null;
            }
            return cTPatternFill;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetPatternFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(PATTERNFILL$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setPatternFill(CTPatternFill cTPatternFill) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPatternFill cTPatternFill2 = null;
            cTPatternFill2 = (CTPatternFill)((Object)this.get_store().find_element_user(PATTERNFILL$0, 0));
            if (cTPatternFill2 == null) {
                cTPatternFill2 = (CTPatternFill)((Object)this.get_store().add_element_user(PATTERNFILL$0));
            }
            cTPatternFill2.set(cTPatternFill);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTPatternFill addNewPatternFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPatternFill cTPatternFill = null;
            cTPatternFill = (CTPatternFill)((Object)this.get_store().add_element_user(PATTERNFILL$0));
            return cTPatternFill;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetPatternFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(PATTERNFILL$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTGradientFill getGradientFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGradientFill cTGradientFill = null;
            cTGradientFill = (CTGradientFill)this.get_store().find_element_user(GRADIENTFILL$2, 0);
            if (cTGradientFill == null) {
                return null;
            }
            return cTGradientFill;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetGradientFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GRADIENTFILL$2) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setGradientFill(CTGradientFill cTGradientFill) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGradientFill cTGradientFill2 = null;
            cTGradientFill2 = (CTGradientFill)this.get_store().find_element_user(GRADIENTFILL$2, 0);
            if (cTGradientFill2 == null) {
                cTGradientFill2 = (CTGradientFill)this.get_store().add_element_user(GRADIENTFILL$2);
            }
            cTGradientFill2.set((XmlObject)cTGradientFill);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTGradientFill addNewGradientFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGradientFill cTGradientFill = null;
            cTGradientFill = (CTGradientFill)this.get_store().add_element_user(GRADIENTFILL$2);
            return cTGradientFill;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetGradientFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GRADIENTFILL$2, 0);
        }
    }
}

