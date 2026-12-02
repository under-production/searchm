/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtBlock;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtContentBlock;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtEndPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtPr;

public class CTSdtBlockImpl
extends XmlComplexContentImpl
implements CTSdtBlock {
    private static final QName SDTPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdtPr");
    private static final QName SDTENDPR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdtEndPr");
    private static final QName SDTCONTENT$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sdtContent");

    public CTSdtBlockImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSdtPr getSdtPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtPr cTSdtPr = null;
            cTSdtPr = (CTSdtPr)((Object)this.get_store().find_element_user(SDTPR$0, 0));
            if (cTSdtPr == null) {
                return null;
            }
            return cTSdtPr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSdtPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SDTPR$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSdtPr(CTSdtPr cTSdtPr) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtPr cTSdtPr2 = null;
            cTSdtPr2 = (CTSdtPr)((Object)this.get_store().find_element_user(SDTPR$0, 0));
            if (cTSdtPr2 == null) {
                cTSdtPr2 = (CTSdtPr)((Object)this.get_store().add_element_user(SDTPR$0));
            }
            cTSdtPr2.set(cTSdtPr);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSdtPr addNewSdtPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtPr cTSdtPr = null;
            cTSdtPr = (CTSdtPr)((Object)this.get_store().add_element_user(SDTPR$0));
            return cTSdtPr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSdtPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SDTPR$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSdtEndPr getSdtEndPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtEndPr cTSdtEndPr = null;
            cTSdtEndPr = (CTSdtEndPr)((Object)this.get_store().find_element_user(SDTENDPR$2, 0));
            if (cTSdtEndPr == null) {
                return null;
            }
            return cTSdtEndPr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSdtEndPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SDTENDPR$2) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSdtEndPr(CTSdtEndPr cTSdtEndPr) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtEndPr cTSdtEndPr2 = null;
            cTSdtEndPr2 = (CTSdtEndPr)((Object)this.get_store().find_element_user(SDTENDPR$2, 0));
            if (cTSdtEndPr2 == null) {
                cTSdtEndPr2 = (CTSdtEndPr)((Object)this.get_store().add_element_user(SDTENDPR$2));
            }
            cTSdtEndPr2.set(cTSdtEndPr);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSdtEndPr addNewSdtEndPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtEndPr cTSdtEndPr = null;
            cTSdtEndPr = (CTSdtEndPr)((Object)this.get_store().add_element_user(SDTENDPR$2));
            return cTSdtEndPr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSdtEndPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SDTENDPR$2, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSdtContentBlock getSdtContent() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtContentBlock cTSdtContentBlock = null;
            cTSdtContentBlock = (CTSdtContentBlock)((Object)this.get_store().find_element_user(SDTCONTENT$4, 0));
            if (cTSdtContentBlock == null) {
                return null;
            }
            return cTSdtContentBlock;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSdtContent() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SDTCONTENT$4) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSdtContent(CTSdtContentBlock cTSdtContentBlock) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtContentBlock cTSdtContentBlock2 = null;
            cTSdtContentBlock2 = (CTSdtContentBlock)((Object)this.get_store().find_element_user(SDTCONTENT$4, 0));
            if (cTSdtContentBlock2 == null) {
                cTSdtContentBlock2 = (CTSdtContentBlock)((Object)this.get_store().add_element_user(SDTCONTENT$4));
            }
            cTSdtContentBlock2.set(cTSdtContentBlock);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSdtContentBlock addNewSdtContent() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSdtContentBlock cTSdtContentBlock = null;
            cTSdtContentBlock = (CTSdtContentBlock)((Object)this.get_store().add_element_user(SDTCONTENT$4));
            return cTSdtContentBlock;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSdtContent() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SDTCONTENT$4, 0);
        }
    }
}

