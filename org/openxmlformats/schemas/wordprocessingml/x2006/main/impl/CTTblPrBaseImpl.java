/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShortHexNumber
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblLayoutType
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblOverlap
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblPPr
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTJc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShortHexNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblBorders;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblCellMar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblLayoutType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblOverlap;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblPPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblPrBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;

public class CTTblPrBaseImpl
extends XmlComplexContentImpl
implements CTTblPrBase {
    private static final QName TBLSTYLE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblStyle");
    private static final QName TBLPPR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblpPr");
    private static final QName TBLOVERLAP$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblOverlap");
    private static final QName BIDIVISUAL$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bidiVisual");
    private static final QName TBLSTYLEROWBANDSIZE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblStyleRowBandSize");
    private static final QName TBLSTYLECOLBANDSIZE$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblStyleColBandSize");
    private static final QName TBLW$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblW");
    private static final QName JC$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "jc");
    private static final QName TBLCELLSPACING$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblCellSpacing");
    private static final QName TBLIND$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblInd");
    private static final QName TBLBORDERS$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblBorders");
    private static final QName SHD$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shd");
    private static final QName TBLLAYOUT$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblLayout");
    private static final QName TBLCELLMAR$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblCellMar");
    private static final QName TBLLOOK$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tblLook");

    public CTTblPrBaseImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTString getTblStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString = null;
            cTString = (CTString)((Object)this.get_store().find_element_user(TBLSTYLE$0, 0));
            if (cTString == null) {
                return null;
            }
            return cTString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLSTYLE$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblStyle(CTString cTString) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString2 = null;
            cTString2 = (CTString)((Object)this.get_store().find_element_user(TBLSTYLE$0, 0));
            if (cTString2 == null) {
                cTString2 = (CTString)((Object)this.get_store().add_element_user(TBLSTYLE$0));
            }
            cTString2.set(cTString);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTString addNewTblStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString = null;
            cTString = (CTString)((Object)this.get_store().add_element_user(TBLSTYLE$0));
            return cTString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLSTYLE$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblPPr getTblpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblPPr cTTblPPr = null;
            cTTblPPr = (CTTblPPr)this.get_store().find_element_user(TBLPPR$2, 0);
            if (cTTblPPr == null) {
                return null;
            }
            return cTTblPPr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLPPR$2) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblpPr(CTTblPPr cTTblPPr) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblPPr cTTblPPr2 = null;
            cTTblPPr2 = (CTTblPPr)this.get_store().find_element_user(TBLPPR$2, 0);
            if (cTTblPPr2 == null) {
                cTTblPPr2 = (CTTblPPr)this.get_store().add_element_user(TBLPPR$2);
            }
            cTTblPPr2.set((XmlObject)cTTblPPr);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblPPr addNewTblpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblPPr cTTblPPr = null;
            cTTblPPr = (CTTblPPr)this.get_store().add_element_user(TBLPPR$2);
            return cTTblPPr;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblpPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLPPR$2, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblOverlap getTblOverlap() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblOverlap cTTblOverlap = null;
            cTTblOverlap = (CTTblOverlap)this.get_store().find_element_user(TBLOVERLAP$4, 0);
            if (cTTblOverlap == null) {
                return null;
            }
            return cTTblOverlap;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblOverlap() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLOVERLAP$4) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblOverlap(CTTblOverlap cTTblOverlap) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblOverlap cTTblOverlap2 = null;
            cTTblOverlap2 = (CTTblOverlap)this.get_store().find_element_user(TBLOVERLAP$4, 0);
            if (cTTblOverlap2 == null) {
                cTTblOverlap2 = (CTTblOverlap)this.get_store().add_element_user(TBLOVERLAP$4);
            }
            cTTblOverlap2.set((XmlObject)cTTblOverlap);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblOverlap addNewTblOverlap() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblOverlap cTTblOverlap = null;
            cTTblOverlap = (CTTblOverlap)this.get_store().add_element_user(TBLOVERLAP$4);
            return cTTblOverlap;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblOverlap() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLOVERLAP$4, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getBidiVisual() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(BIDIVISUAL$6, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBidiVisual() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BIDIVISUAL$6) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBidiVisual(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(BIDIVISUAL$6, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(BIDIVISUAL$6));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewBidiVisual() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(BIDIVISUAL$6));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBidiVisual() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BIDIVISUAL$6, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTDecimalNumber getTblStyleRowBandSize() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber = null;
            cTDecimalNumber = (CTDecimalNumber)((Object)this.get_store().find_element_user(TBLSTYLEROWBANDSIZE$8, 0));
            if (cTDecimalNumber == null) {
                return null;
            }
            return cTDecimalNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblStyleRowBandSize() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLSTYLEROWBANDSIZE$8) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblStyleRowBandSize(CTDecimalNumber cTDecimalNumber) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber2 = null;
            cTDecimalNumber2 = (CTDecimalNumber)((Object)this.get_store().find_element_user(TBLSTYLEROWBANDSIZE$8, 0));
            if (cTDecimalNumber2 == null) {
                cTDecimalNumber2 = (CTDecimalNumber)((Object)this.get_store().add_element_user(TBLSTYLEROWBANDSIZE$8));
            }
            cTDecimalNumber2.set(cTDecimalNumber);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTDecimalNumber addNewTblStyleRowBandSize() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber = null;
            cTDecimalNumber = (CTDecimalNumber)((Object)this.get_store().add_element_user(TBLSTYLEROWBANDSIZE$8));
            return cTDecimalNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblStyleRowBandSize() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLSTYLEROWBANDSIZE$8, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTDecimalNumber getTblStyleColBandSize() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber = null;
            cTDecimalNumber = (CTDecimalNumber)((Object)this.get_store().find_element_user(TBLSTYLECOLBANDSIZE$10, 0));
            if (cTDecimalNumber == null) {
                return null;
            }
            return cTDecimalNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblStyleColBandSize() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLSTYLECOLBANDSIZE$10) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblStyleColBandSize(CTDecimalNumber cTDecimalNumber) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber2 = null;
            cTDecimalNumber2 = (CTDecimalNumber)((Object)this.get_store().find_element_user(TBLSTYLECOLBANDSIZE$10, 0));
            if (cTDecimalNumber2 == null) {
                cTDecimalNumber2 = (CTDecimalNumber)((Object)this.get_store().add_element_user(TBLSTYLECOLBANDSIZE$10));
            }
            cTDecimalNumber2.set(cTDecimalNumber);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTDecimalNumber addNewTblStyleColBandSize() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTDecimalNumber cTDecimalNumber = null;
            cTDecimalNumber = (CTDecimalNumber)((Object)this.get_store().add_element_user(TBLSTYLECOLBANDSIZE$10));
            return cTDecimalNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblStyleColBandSize() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLSTYLECOLBANDSIZE$10, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblWidth getTblW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth = null;
            cTTblWidth = (CTTblWidth)((Object)this.get_store().find_element_user(TBLW$12, 0));
            if (cTTblWidth == null) {
                return null;
            }
            return cTTblWidth;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLW$12) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblW(CTTblWidth cTTblWidth) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth2 = null;
            cTTblWidth2 = (CTTblWidth)((Object)this.get_store().find_element_user(TBLW$12, 0));
            if (cTTblWidth2 == null) {
                cTTblWidth2 = (CTTblWidth)((Object)this.get_store().add_element_user(TBLW$12));
            }
            cTTblWidth2.set(cTTblWidth);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblWidth addNewTblW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth = null;
            cTTblWidth = (CTTblWidth)((Object)this.get_store().add_element_user(TBLW$12));
            return cTTblWidth;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLW$12, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTJc getJc() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTJc cTJc = null;
            cTJc = (CTJc)((Object)this.get_store().find_element_user(JC$14, 0));
            if (cTJc == null) {
                return null;
            }
            return cTJc;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetJc() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(JC$14) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setJc(CTJc cTJc) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTJc cTJc2 = null;
            cTJc2 = (CTJc)((Object)this.get_store().find_element_user(JC$14, 0));
            if (cTJc2 == null) {
                cTJc2 = (CTJc)((Object)this.get_store().add_element_user(JC$14));
            }
            cTJc2.set(cTJc);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTJc addNewJc() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTJc cTJc = null;
            cTJc = (CTJc)((Object)this.get_store().add_element_user(JC$14));
            return cTJc;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetJc() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(JC$14, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblWidth getTblCellSpacing() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth = null;
            cTTblWidth = (CTTblWidth)((Object)this.get_store().find_element_user(TBLCELLSPACING$16, 0));
            if (cTTblWidth == null) {
                return null;
            }
            return cTTblWidth;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblCellSpacing() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLCELLSPACING$16) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblCellSpacing(CTTblWidth cTTblWidth) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth2 = null;
            cTTblWidth2 = (CTTblWidth)((Object)this.get_store().find_element_user(TBLCELLSPACING$16, 0));
            if (cTTblWidth2 == null) {
                cTTblWidth2 = (CTTblWidth)((Object)this.get_store().add_element_user(TBLCELLSPACING$16));
            }
            cTTblWidth2.set(cTTblWidth);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblWidth addNewTblCellSpacing() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth = null;
            cTTblWidth = (CTTblWidth)((Object)this.get_store().add_element_user(TBLCELLSPACING$16));
            return cTTblWidth;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblCellSpacing() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLCELLSPACING$16, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblWidth getTblInd() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth = null;
            cTTblWidth = (CTTblWidth)((Object)this.get_store().find_element_user(TBLIND$18, 0));
            if (cTTblWidth == null) {
                return null;
            }
            return cTTblWidth;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblInd() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLIND$18) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblInd(CTTblWidth cTTblWidth) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth2 = null;
            cTTblWidth2 = (CTTblWidth)((Object)this.get_store().find_element_user(TBLIND$18, 0));
            if (cTTblWidth2 == null) {
                cTTblWidth2 = (CTTblWidth)((Object)this.get_store().add_element_user(TBLIND$18));
            }
            cTTblWidth2.set(cTTblWidth);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblWidth addNewTblInd() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblWidth cTTblWidth = null;
            cTTblWidth = (CTTblWidth)((Object)this.get_store().add_element_user(TBLIND$18));
            return cTTblWidth;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblInd() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLIND$18, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblBorders getTblBorders() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblBorders cTTblBorders = null;
            cTTblBorders = (CTTblBorders)((Object)this.get_store().find_element_user(TBLBORDERS$20, 0));
            if (cTTblBorders == null) {
                return null;
            }
            return cTTblBorders;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblBorders() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLBORDERS$20) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblBorders(CTTblBorders cTTblBorders) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblBorders cTTblBorders2 = null;
            cTTblBorders2 = (CTTblBorders)((Object)this.get_store().find_element_user(TBLBORDERS$20, 0));
            if (cTTblBorders2 == null) {
                cTTblBorders2 = (CTTblBorders)((Object)this.get_store().add_element_user(TBLBORDERS$20));
            }
            cTTblBorders2.set(cTTblBorders);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblBorders addNewTblBorders() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblBorders cTTblBorders = null;
            cTTblBorders = (CTTblBorders)((Object)this.get_store().add_element_user(TBLBORDERS$20));
            return cTTblBorders;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblBorders() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLBORDERS$20, 0);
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
            cTShd = (CTShd)((Object)this.get_store().find_element_user(SHD$22, 0));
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
            return this.get_store().count_elements(SHD$22) != 0;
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
            cTShd2 = (CTShd)((Object)this.get_store().find_element_user(SHD$22, 0));
            if (cTShd2 == null) {
                cTShd2 = (CTShd)((Object)this.get_store().add_element_user(SHD$22));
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
            cTShd = (CTShd)((Object)this.get_store().add_element_user(SHD$22));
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
            this.get_store().remove_element(SHD$22, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblLayoutType getTblLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblLayoutType cTTblLayoutType = null;
            cTTblLayoutType = (CTTblLayoutType)this.get_store().find_element_user(TBLLAYOUT$24, 0);
            if (cTTblLayoutType == null) {
                return null;
            }
            return cTTblLayoutType;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLLAYOUT$24) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblLayout(CTTblLayoutType cTTblLayoutType) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblLayoutType cTTblLayoutType2 = null;
            cTTblLayoutType2 = (CTTblLayoutType)this.get_store().find_element_user(TBLLAYOUT$24, 0);
            if (cTTblLayoutType2 == null) {
                cTTblLayoutType2 = (CTTblLayoutType)this.get_store().add_element_user(TBLLAYOUT$24);
            }
            cTTblLayoutType2.set((XmlObject)cTTblLayoutType);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblLayoutType addNewTblLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblLayoutType cTTblLayoutType = null;
            cTTblLayoutType = (CTTblLayoutType)this.get_store().add_element_user(TBLLAYOUT$24);
            return cTTblLayoutType;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLLAYOUT$24, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblCellMar getTblCellMar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblCellMar cTTblCellMar = null;
            cTTblCellMar = (CTTblCellMar)((Object)this.get_store().find_element_user(TBLCELLMAR$26, 0));
            if (cTTblCellMar == null) {
                return null;
            }
            return cTTblCellMar;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblCellMar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLCELLMAR$26) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblCellMar(CTTblCellMar cTTblCellMar) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblCellMar cTTblCellMar2 = null;
            cTTblCellMar2 = (CTTblCellMar)((Object)this.get_store().find_element_user(TBLCELLMAR$26, 0));
            if (cTTblCellMar2 == null) {
                cTTblCellMar2 = (CTTblCellMar)((Object)this.get_store().add_element_user(TBLCELLMAR$26));
            }
            cTTblCellMar2.set(cTTblCellMar);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTblCellMar addNewTblCellMar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTblCellMar cTTblCellMar = null;
            cTTblCellMar = (CTTblCellMar)((Object)this.get_store().add_element_user(TBLCELLMAR$26));
            return cTTblCellMar;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblCellMar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLCELLMAR$26, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTShortHexNumber getTblLook() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShortHexNumber cTShortHexNumber = null;
            cTShortHexNumber = (CTShortHexNumber)this.get_store().find_element_user(TBLLOOK$28, 0);
            if (cTShortHexNumber == null) {
                return null;
            }
            return cTShortHexNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTblLook() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TBLLOOK$28) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTblLook(CTShortHexNumber cTShortHexNumber) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShortHexNumber cTShortHexNumber2 = null;
            cTShortHexNumber2 = (CTShortHexNumber)this.get_store().find_element_user(TBLLOOK$28, 0);
            if (cTShortHexNumber2 == null) {
                cTShortHexNumber2 = (CTShortHexNumber)this.get_store().add_element_user(TBLLOOK$28);
            }
            cTShortHexNumber2.set((XmlObject)cTShortHexNumber);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTShortHexNumber addNewTblLook() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTShortHexNumber cTShortHexNumber = null;
            cTShortHexNumber = (CTShortHexNumber)this.get_store().add_element_user(TBLLOOK$28);
            return cTShortHexNumber;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTblLook() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TBLLOOK$28, 0);
        }
    }
}

