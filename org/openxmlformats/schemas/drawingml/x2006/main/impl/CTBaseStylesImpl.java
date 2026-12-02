/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBaseStyles;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorScheme;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontScheme;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStyleMatrix;

public class CTBaseStylesImpl
extends XmlComplexContentImpl
implements CTBaseStyles {
    private static final QName CLRSCHEME$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "clrScheme");
    private static final QName FONTSCHEME$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fontScheme");
    private static final QName FMTSCHEME$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "fmtScheme");
    private static final QName EXTLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");

    public CTBaseStylesImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTColorScheme getClrScheme() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColorScheme cTColorScheme = null;
            cTColorScheme = (CTColorScheme)((Object)this.get_store().find_element_user(CLRSCHEME$0, 0));
            if (cTColorScheme == null) {
                return null;
            }
            return cTColorScheme;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setClrScheme(CTColorScheme cTColorScheme) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColorScheme cTColorScheme2 = null;
            cTColorScheme2 = (CTColorScheme)((Object)this.get_store().find_element_user(CLRSCHEME$0, 0));
            if (cTColorScheme2 == null) {
                cTColorScheme2 = (CTColorScheme)((Object)this.get_store().add_element_user(CLRSCHEME$0));
            }
            cTColorScheme2.set(cTColorScheme);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTColorScheme addNewClrScheme() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColorScheme cTColorScheme = null;
            cTColorScheme = (CTColorScheme)((Object)this.get_store().add_element_user(CLRSCHEME$0));
            return cTColorScheme;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFontScheme getFontScheme() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontScheme cTFontScheme = null;
            cTFontScheme = (CTFontScheme)((Object)this.get_store().find_element_user(FONTSCHEME$2, 0));
            if (cTFontScheme == null) {
                return null;
            }
            return cTFontScheme;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setFontScheme(CTFontScheme cTFontScheme) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontScheme cTFontScheme2 = null;
            cTFontScheme2 = (CTFontScheme)((Object)this.get_store().find_element_user(FONTSCHEME$2, 0));
            if (cTFontScheme2 == null) {
                cTFontScheme2 = (CTFontScheme)((Object)this.get_store().add_element_user(FONTSCHEME$2));
            }
            cTFontScheme2.set(cTFontScheme);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFontScheme addNewFontScheme() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontScheme cTFontScheme = null;
            cTFontScheme = (CTFontScheme)((Object)this.get_store().add_element_user(FONTSCHEME$2));
            return cTFontScheme;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTStyleMatrix getFmtScheme() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStyleMatrix cTStyleMatrix = null;
            cTStyleMatrix = (CTStyleMatrix)((Object)this.get_store().find_element_user(FMTSCHEME$4, 0));
            if (cTStyleMatrix == null) {
                return null;
            }
            return cTStyleMatrix;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setFmtScheme(CTStyleMatrix cTStyleMatrix) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStyleMatrix cTStyleMatrix2 = null;
            cTStyleMatrix2 = (CTStyleMatrix)((Object)this.get_store().find_element_user(FMTSCHEME$4, 0));
            if (cTStyleMatrix2 == null) {
                cTStyleMatrix2 = (CTStyleMatrix)((Object)this.get_store().add_element_user(FMTSCHEME$4));
            }
            cTStyleMatrix2.set(cTStyleMatrix);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTStyleMatrix addNewFmtScheme() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStyleMatrix cTStyleMatrix = null;
            cTStyleMatrix = (CTStyleMatrix)((Object)this.get_store().add_element_user(FMTSCHEME$4));
            return cTStyleMatrix;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOfficeArtExtensionList getExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfficeArtExtensionList cTOfficeArtExtensionList = null;
            cTOfficeArtExtensionList = (CTOfficeArtExtensionList)this.get_store().find_element_user(EXTLST$6, 0);
            if (cTOfficeArtExtensionList == null) {
                return null;
            }
            return cTOfficeArtExtensionList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(EXTLST$6) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setExtLst(CTOfficeArtExtensionList cTOfficeArtExtensionList) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfficeArtExtensionList cTOfficeArtExtensionList2 = null;
            cTOfficeArtExtensionList2 = (CTOfficeArtExtensionList)this.get_store().find_element_user(EXTLST$6, 0);
            if (cTOfficeArtExtensionList2 == null) {
                cTOfficeArtExtensionList2 = (CTOfficeArtExtensionList)this.get_store().add_element_user(EXTLST$6);
            }
            cTOfficeArtExtensionList2.set((XmlObject)cTOfficeArtExtensionList);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOfficeArtExtensionList addNewExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOfficeArtExtensionList cTOfficeArtExtensionList = null;
            cTOfficeArtExtensionList = (CTOfficeArtExtensionList)this.get_store().add_element_user(EXTLST$6);
            return cTOfficeArtExtensionList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetExtLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(EXTLST$6, 0);
        }
    }
}

