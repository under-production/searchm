/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHslColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPresetColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTScRgbColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSchemeColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrixReference;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSystemColor;
import org.openxmlformats.schemas.drawingml.x2006.main.STStyleMatrixColumnIndex;

public class CTStyleMatrixReferenceImpl
extends XmlComplexContentImpl
implements CTStyleMatrixReference {
    private static final QName SCRGBCLR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "scrgbClr");
    private static final QName SRGBCLR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "srgbClr");
    private static final QName HSLCLR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hslClr");
    private static final QName SYSCLR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sysClr");
    private static final QName SCHEMECLR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "schemeClr");
    private static final QName PRSTCLR$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "prstClr");
    private static final QName IDX$12 = new QName("", "idx");

    public CTStyleMatrixReferenceImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTScRgbColor getScrgbClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTScRgbColor cTScRgbColor = null;
            cTScRgbColor = (CTScRgbColor)((Object)this.get_store().find_element_user(SCRGBCLR$0, 0));
            if (cTScRgbColor == null) {
                return null;
            }
            return cTScRgbColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetScrgbClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SCRGBCLR$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setScrgbClr(CTScRgbColor cTScRgbColor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTScRgbColor cTScRgbColor2 = null;
            cTScRgbColor2 = (CTScRgbColor)((Object)this.get_store().find_element_user(SCRGBCLR$0, 0));
            if (cTScRgbColor2 == null) {
                cTScRgbColor2 = (CTScRgbColor)((Object)this.get_store().add_element_user(SCRGBCLR$0));
            }
            cTScRgbColor2.set(cTScRgbColor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTScRgbColor addNewScrgbClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTScRgbColor cTScRgbColor = null;
            cTScRgbColor = (CTScRgbColor)((Object)this.get_store().add_element_user(SCRGBCLR$0));
            return cTScRgbColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetScrgbClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SCRGBCLR$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSRgbColor getSrgbClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSRgbColor cTSRgbColor = null;
            cTSRgbColor = (CTSRgbColor)((Object)this.get_store().find_element_user(SRGBCLR$2, 0));
            if (cTSRgbColor == null) {
                return null;
            }
            return cTSRgbColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSrgbClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SRGBCLR$2) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSrgbClr(CTSRgbColor cTSRgbColor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSRgbColor cTSRgbColor2 = null;
            cTSRgbColor2 = (CTSRgbColor)((Object)this.get_store().find_element_user(SRGBCLR$2, 0));
            if (cTSRgbColor2 == null) {
                cTSRgbColor2 = (CTSRgbColor)((Object)this.get_store().add_element_user(SRGBCLR$2));
            }
            cTSRgbColor2.set(cTSRgbColor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSRgbColor addNewSrgbClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSRgbColor cTSRgbColor = null;
            cTSRgbColor = (CTSRgbColor)((Object)this.get_store().add_element_user(SRGBCLR$2));
            return cTSRgbColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSrgbClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SRGBCLR$2, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHslColor getHslClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHslColor cTHslColor = null;
            cTHslColor = (CTHslColor)((Object)this.get_store().find_element_user(HSLCLR$4, 0));
            if (cTHslColor == null) {
                return null;
            }
            return cTHslColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetHslClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(HSLCLR$4) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setHslClr(CTHslColor cTHslColor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHslColor cTHslColor2 = null;
            cTHslColor2 = (CTHslColor)((Object)this.get_store().find_element_user(HSLCLR$4, 0));
            if (cTHslColor2 == null) {
                cTHslColor2 = (CTHslColor)((Object)this.get_store().add_element_user(HSLCLR$4));
            }
            cTHslColor2.set(cTHslColor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHslColor addNewHslClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHslColor cTHslColor = null;
            cTHslColor = (CTHslColor)((Object)this.get_store().add_element_user(HSLCLR$4));
            return cTHslColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetHslClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(HSLCLR$4, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSystemColor getSysClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSystemColor cTSystemColor = null;
            cTSystemColor = (CTSystemColor)((Object)this.get_store().find_element_user(SYSCLR$6, 0));
            if (cTSystemColor == null) {
                return null;
            }
            return cTSystemColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSysClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SYSCLR$6) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSysClr(CTSystemColor cTSystemColor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSystemColor cTSystemColor2 = null;
            cTSystemColor2 = (CTSystemColor)((Object)this.get_store().find_element_user(SYSCLR$6, 0));
            if (cTSystemColor2 == null) {
                cTSystemColor2 = (CTSystemColor)((Object)this.get_store().add_element_user(SYSCLR$6));
            }
            cTSystemColor2.set(cTSystemColor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSystemColor addNewSysClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSystemColor cTSystemColor = null;
            cTSystemColor = (CTSystemColor)((Object)this.get_store().add_element_user(SYSCLR$6));
            return cTSystemColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSysClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SYSCLR$6, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSchemeColor getSchemeClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSchemeColor cTSchemeColor = null;
            cTSchemeColor = (CTSchemeColor)((Object)this.get_store().find_element_user(SCHEMECLR$8, 0));
            if (cTSchemeColor == null) {
                return null;
            }
            return cTSchemeColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSchemeClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SCHEMECLR$8) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSchemeClr(CTSchemeColor cTSchemeColor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSchemeColor cTSchemeColor2 = null;
            cTSchemeColor2 = (CTSchemeColor)((Object)this.get_store().find_element_user(SCHEMECLR$8, 0));
            if (cTSchemeColor2 == null) {
                cTSchemeColor2 = (CTSchemeColor)((Object)this.get_store().add_element_user(SCHEMECLR$8));
            }
            cTSchemeColor2.set(cTSchemeColor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSchemeColor addNewSchemeClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSchemeColor cTSchemeColor = null;
            cTSchemeColor = (CTSchemeColor)((Object)this.get_store().add_element_user(SCHEMECLR$8));
            return cTSchemeColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSchemeClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SCHEMECLR$8, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTPresetColor getPrstClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPresetColor cTPresetColor = null;
            cTPresetColor = (CTPresetColor)((Object)this.get_store().find_element_user(PRSTCLR$10, 0));
            if (cTPresetColor == null) {
                return null;
            }
            return cTPresetColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetPrstClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(PRSTCLR$10) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setPrstClr(CTPresetColor cTPresetColor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPresetColor cTPresetColor2 = null;
            cTPresetColor2 = (CTPresetColor)((Object)this.get_store().find_element_user(PRSTCLR$10, 0));
            if (cTPresetColor2 == null) {
                cTPresetColor2 = (CTPresetColor)((Object)this.get_store().add_element_user(PRSTCLR$10));
            }
            cTPresetColor2.set(cTPresetColor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTPresetColor addNewPrstClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPresetColor cTPresetColor = null;
            cTPresetColor = (CTPresetColor)((Object)this.get_store().add_element_user(PRSTCLR$10));
            return cTPresetColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetPrstClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(PRSTCLR$10, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public long getIdx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(IDX$12));
            if (simpleValue == null) {
                return 0L;
            }
            return simpleValue.getLongValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STStyleMatrixColumnIndex xgetIdx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STStyleMatrixColumnIndex sTStyleMatrixColumnIndex = null;
            sTStyleMatrixColumnIndex = (STStyleMatrixColumnIndex)((Object)this.get_store().find_attribute_user(IDX$12));
            return sTStyleMatrixColumnIndex;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setIdx(long l) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(IDX$12));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(IDX$12));
            }
            simpleValue.setLongValue(l);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetIdx(STStyleMatrixColumnIndex sTStyleMatrixColumnIndex) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STStyleMatrixColumnIndex sTStyleMatrixColumnIndex2 = null;
            sTStyleMatrixColumnIndex2 = (STStyleMatrixColumnIndex)((Object)this.get_store().find_attribute_user(IDX$12));
            if (sTStyleMatrixColumnIndex2 == null) {
                sTStyleMatrixColumnIndex2 = (STStyleMatrixColumnIndex)((Object)this.get_store().add_attribute_user(IDX$12));
            }
            sTStyleMatrixColumnIndex2.set(sTStyleMatrixColumnIndex);
        }
    }
}

