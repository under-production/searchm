/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCnf
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcMar
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextDirection
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTCnf;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcBorders;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcMar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPrBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextDirection;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVerticalJc;

public class CTTcPrBaseImpl
extends XmlComplexContentImpl
implements CTTcPrBase {
    private static final QName CNFSTYLE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cnfStyle");
    private static final QName TCW$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcW");
    private static final QName GRIDSPAN$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "gridSpan");
    private static final QName HMERGE$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hMerge");
    private static final QName VMERGE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vMerge");
    private static final QName TCBORDERS$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcBorders");
    private static final QName SHD$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shd");
    private static final QName NOWRAP$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "noWrap");
    private static final QName TCMAR$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcMar");
    private static final QName TEXTDIRECTION$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "textDirection");
    private static final QName TCFITTEXT$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcFitText");
    private static final QName VALIGN$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vAlign");
    private static final QName HIDEMARK$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hideMark");

    public CTTcPrBaseImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTCnf getCnfStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTCnf cTCnf = null;
            cTCnf = (CTCnf)this.get_store().find_element_user(CNFSTYLE$0, 0);
            if (cTCnf == null) {
                return null;
            }
            return cTCnf;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetCnfStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CNFSTYLE$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setCnfStyle(CTCnf cTCnf) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTCnf cTCnf2 = null;
            cTCnf2 = (CTCnf)this.get_store().find_element_user(CNFSTYLE$0, 0);
            if (cTCnf2 == null) {
                cTCnf2 = (CTCnf)this.get_store().add_element_user(CNFSTYLE$0);
            }
            cTCnf2.set((XmlObject)cTCnf);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTCnf addNewCnfStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTCnf cTCnf = null;
            cTCnf = (CTCnf)this.get_store().add_element_user(CNFSTYLE$0);
            return cTCnf;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetCnfStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CNFSTYLE$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblWidth getTcW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth = null;
            cTTblWidth = (CTTblWidth)((Object)this.get_store().find_element_user(TCW$2, 0));
            if (cTTblWidth == null) {
                return null;
            }
            return cTTblWidth;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTcW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TCW$2) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTcW(CTTblWidth cTTblWidth) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth2 = null;
            cTTblWidth2 = (CTTblWidth)((Object)this.get_store().find_element_user(TCW$2, 0));
            if (cTTblWidth2 == null) {
                cTTblWidth2 = (CTTblWidth)((Object)this.get_store().add_element_user(TCW$2));
            }
            cTTblWidth2.set(cTTblWidth);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblWidth addNewTcW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth = null;
            cTTblWidth = (CTTblWidth)((Object)this.get_store().add_element_user(TCW$2));
            return cTTblWidth;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTcW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TCW$2, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTDecimalNumber getGridSpan() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber = null;
            cTDecimalNumber = (CTDecimalNumber)((Object)this.get_store().find_element_user(GRIDSPAN$4, 0));
            if (cTDecimalNumber == null) {
                return null;
            }
            return cTDecimalNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetGridSpan() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GRIDSPAN$4) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setGridSpan(CTDecimalNumber cTDecimalNumber) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber2 = null;
            cTDecimalNumber2 = (CTDecimalNumber)((Object)this.get_store().find_element_user(GRIDSPAN$4, 0));
            if (cTDecimalNumber2 == null) {
                cTDecimalNumber2 = (CTDecimalNumber)((Object)this.get_store().add_element_user(GRIDSPAN$4));
            }
            cTDecimalNumber2.set(cTDecimalNumber);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTDecimalNumber addNewGridSpan() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber = null;
            cTDecimalNumber = (CTDecimalNumber)((Object)this.get_store().add_element_user(GRIDSPAN$4));
            return cTDecimalNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetGridSpan() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GRIDSPAN$4, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHMerge getHMerge() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHMerge cTHMerge = null;
            cTHMerge = (CTHMerge)((Object)this.get_store().find_element_user(HMERGE$6, 0));
            if (cTHMerge == null) {
                return null;
            }
            return cTHMerge;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetHMerge() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(HMERGE$6) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setHMerge(CTHMerge cTHMerge) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHMerge cTHMerge2 = null;
            cTHMerge2 = (CTHMerge)((Object)this.get_store().find_element_user(HMERGE$6, 0));
            if (cTHMerge2 == null) {
                cTHMerge2 = (CTHMerge)((Object)this.get_store().add_element_user(HMERGE$6));
            }
            cTHMerge2.set(cTHMerge);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHMerge addNewHMerge() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHMerge cTHMerge = null;
            cTHMerge = (CTHMerge)((Object)this.get_store().add_element_user(HMERGE$6));
            return cTHMerge;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetHMerge() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(HMERGE$6, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTVMerge getVMerge() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVMerge cTVMerge = null;
            cTVMerge = (CTVMerge)((Object)this.get_store().find_element_user(VMERGE$8, 0));
            if (cTVMerge == null) {
                return null;
            }
            return cTVMerge;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetVMerge() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(VMERGE$8) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setVMerge(CTVMerge cTVMerge) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVMerge cTVMerge2 = null;
            cTVMerge2 = (CTVMerge)((Object)this.get_store().find_element_user(VMERGE$8, 0));
            if (cTVMerge2 == null) {
                cTVMerge2 = (CTVMerge)((Object)this.get_store().add_element_user(VMERGE$8));
            }
            cTVMerge2.set(cTVMerge);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTVMerge addNewVMerge() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVMerge cTVMerge = null;
            cTVMerge = (CTVMerge)((Object)this.get_store().add_element_user(VMERGE$8));
            return cTVMerge;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetVMerge() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(VMERGE$8, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTcBorders getTcBorders() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTcBorders cTTcBorders = null;
            cTTcBorders = (CTTcBorders)((Object)this.get_store().find_element_user(TCBORDERS$10, 0));
            if (cTTcBorders == null) {
                return null;
            }
            return cTTcBorders;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTcBorders() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TCBORDERS$10) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTcBorders(CTTcBorders cTTcBorders) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTcBorders cTTcBorders2 = null;
            cTTcBorders2 = (CTTcBorders)((Object)this.get_store().find_element_user(TCBORDERS$10, 0));
            if (cTTcBorders2 == null) {
                cTTcBorders2 = (CTTcBorders)((Object)this.get_store().add_element_user(TCBORDERS$10));
            }
            cTTcBorders2.set(cTTcBorders);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTcBorders addNewTcBorders() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTcBorders cTTcBorders = null;
            cTTcBorders = (CTTcBorders)((Object)this.get_store().add_element_user(TCBORDERS$10));
            return cTTcBorders;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTcBorders() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TCBORDERS$10, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTShd getShd() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShd cTShd = null;
            cTShd = (CTShd)((Object)this.get_store().find_element_user(SHD$12, 0));
            if (cTShd == null) {
                return null;
            }
            return cTShd;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetShd() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SHD$12) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setShd(CTShd cTShd) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShd cTShd2 = null;
            cTShd2 = (CTShd)((Object)this.get_store().find_element_user(SHD$12, 0));
            if (cTShd2 == null) {
                cTShd2 = (CTShd)((Object)this.get_store().add_element_user(SHD$12));
            }
            cTShd2.set(cTShd);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTShd addNewShd() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShd cTShd = null;
            cTShd = (CTShd)((Object)this.get_store().add_element_user(SHD$12));
            return cTShd;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetShd() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SHD$12, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getNoWrap() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(NOWRAP$14, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetNoWrap() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(NOWRAP$14) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setNoWrap(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(NOWRAP$14, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(NOWRAP$14));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewNoWrap() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(NOWRAP$14));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetNoWrap() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(NOWRAP$14, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTcMar getTcMar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTcMar cTTcMar = null;
            cTTcMar = (CTTcMar)this.get_store().find_element_user(TCMAR$16, 0);
            if (cTTcMar == null) {
                return null;
            }
            return cTTcMar;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTcMar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TCMAR$16) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTcMar(CTTcMar cTTcMar) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTcMar cTTcMar2 = null;
            cTTcMar2 = (CTTcMar)this.get_store().find_element_user(TCMAR$16, 0);
            if (cTTcMar2 == null) {
                cTTcMar2 = (CTTcMar)this.get_store().add_element_user(TCMAR$16);
            }
            cTTcMar2.set((XmlObject)cTTcMar);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTcMar addNewTcMar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTcMar cTTcMar = null;
            cTTcMar = (CTTcMar)this.get_store().add_element_user(TCMAR$16);
            return cTTcMar;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTcMar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TCMAR$16, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextDirection getTextDirection() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextDirection cTTextDirection = null;
            cTTextDirection = (CTTextDirection)this.get_store().find_element_user(TEXTDIRECTION$18, 0);
            if (cTTextDirection == null) {
                return null;
            }
            return cTTextDirection;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTextDirection() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TEXTDIRECTION$18) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTextDirection(CTTextDirection cTTextDirection) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextDirection cTTextDirection2 = null;
            cTTextDirection2 = (CTTextDirection)this.get_store().find_element_user(TEXTDIRECTION$18, 0);
            if (cTTextDirection2 == null) {
                cTTextDirection2 = (CTTextDirection)this.get_store().add_element_user(TEXTDIRECTION$18);
            }
            cTTextDirection2.set((XmlObject)cTTextDirection);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextDirection addNewTextDirection() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextDirection cTTextDirection = null;
            cTTextDirection = (CTTextDirection)this.get_store().add_element_user(TEXTDIRECTION$18);
            return cTTextDirection;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTextDirection() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TEXTDIRECTION$18, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getTcFitText() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(TCFITTEXT$20, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTcFitText() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TCFITTEXT$20) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTcFitText(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(TCFITTEXT$20, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(TCFITTEXT$20));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewTcFitText() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(TCFITTEXT$20));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTcFitText() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TCFITTEXT$20, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTVerticalJc getVAlign() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVerticalJc cTVerticalJc = null;
            cTVerticalJc = (CTVerticalJc)((Object)this.get_store().find_element_user(VALIGN$22, 0));
            if (cTVerticalJc == null) {
                return null;
            }
            return cTVerticalJc;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetVAlign() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(VALIGN$22) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setVAlign(CTVerticalJc cTVerticalJc) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVerticalJc cTVerticalJc2 = null;
            cTVerticalJc2 = (CTVerticalJc)((Object)this.get_store().find_element_user(VALIGN$22, 0));
            if (cTVerticalJc2 == null) {
                cTVerticalJc2 = (CTVerticalJc)((Object)this.get_store().add_element_user(VALIGN$22));
            }
            cTVerticalJc2.set(cTVerticalJc);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTVerticalJc addNewVAlign() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVerticalJc cTVerticalJc = null;
            cTVerticalJc = (CTVerticalJc)((Object)this.get_store().add_element_user(VALIGN$22));
            return cTVerticalJc;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetVAlign() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(VALIGN$22, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getHideMark() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(HIDEMARK$24, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetHideMark() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(HIDEMARK$24) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setHideMark(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(HIDEMARK$24, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(HIDEMARK$24));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewHideMark() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(HIDEMARK$24));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetHideMark() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(HIDEMARK$24, 0);
        }
    }
}

