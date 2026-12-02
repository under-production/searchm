/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEastAsianLayout
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEm
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFitText
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHighlight
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTParaRPrChange
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSignedTwipsMeasure
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextEffect
 *  org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextScale
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBorder;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTColor;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEastAsianLayout;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEm;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFitText;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFonts;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHighlight;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHpsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLanguage;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTParaRPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTParaRPrChange;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSignedHpsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSignedTwipsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextEffect;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextScale;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChange;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTUnderline;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVerticalAlignRun;

public class CTParaRPrImpl
extends XmlComplexContentImpl
implements CTParaRPr {
    private static final QName INS$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ins");
    private static final QName DEL$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "del");
    private static final QName MOVEFROM$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFrom");
    private static final QName MOVETO$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveTo");
    private static final QName RSTYLE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rStyle");
    private static final QName RFONTS$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rFonts");
    private static final QName B$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "b");
    private static final QName BCS$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bCs");
    private static final QName I$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "i");
    private static final QName ICS$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "iCs");
    private static final QName CAPS$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "caps");
    private static final QName SMALLCAPS$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "smallCaps");
    private static final QName STRIKE$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "strike");
    private static final QName DSTRIKE$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dstrike");
    private static final QName OUTLINE$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "outline");
    private static final QName SHADOW$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shadow");
    private static final QName EMBOSS$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "emboss");
    private static final QName IMPRINT$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "imprint");
    private static final QName NOPROOF$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "noProof");
    private static final QName SNAPTOGRID$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "snapToGrid");
    private static final QName VANISH$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vanish");
    private static final QName WEBHIDDEN$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "webHidden");
    private static final QName COLOR$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "color");
    private static final QName SPACING$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "spacing");
    private static final QName W$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "w");
    private static final QName KERN$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "kern");
    private static final QName POSITION$52 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "position");
    private static final QName SZ$54 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sz");
    private static final QName SZCS$56 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "szCs");
    private static final QName HIGHLIGHT$58 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "highlight");
    private static final QName U$60 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "u");
    private static final QName EFFECT$62 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "effect");
    private static final QName BDR$64 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bdr");
    private static final QName SHD$66 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shd");
    private static final QName FITTEXT$68 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fitText");
    private static final QName VERTALIGN$70 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vertAlign");
    private static final QName RTL$72 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rtl");
    private static final QName CS$74 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cs");
    private static final QName EM$76 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "em");
    private static final QName LANG$78 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lang");
    private static final QName EASTASIANLAYOUT$80 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "eastAsianLayout");
    private static final QName SPECVANISH$82 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "specVanish");
    private static final QName OMATH$84 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "oMath");
    private static final QName RPRCHANGE$86 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rPrChange");

    public CTParaRPrImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTrackChange getIns() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange = null;
            cTTrackChange = (CTTrackChange)((Object)this.get_store().find_element_user(INS$0, 0));
            if (cTTrackChange == null) {
                return null;
            }
            return cTTrackChange;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetIns() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(INS$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setIns(CTTrackChange cTTrackChange) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange2 = null;
            cTTrackChange2 = (CTTrackChange)((Object)this.get_store().find_element_user(INS$0, 0));
            if (cTTrackChange2 == null) {
                cTTrackChange2 = (CTTrackChange)((Object)this.get_store().add_element_user(INS$0));
            }
            cTTrackChange2.set(cTTrackChange);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTrackChange addNewIns() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange = null;
            cTTrackChange = (CTTrackChange)((Object)this.get_store().add_element_user(INS$0));
            return cTTrackChange;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetIns() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(INS$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTrackChange getDel() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange = null;
            cTTrackChange = (CTTrackChange)((Object)this.get_store().find_element_user(DEL$2, 0));
            if (cTTrackChange == null) {
                return null;
            }
            return cTTrackChange;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetDel() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DEL$2) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setDel(CTTrackChange cTTrackChange) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange2 = null;
            cTTrackChange2 = (CTTrackChange)((Object)this.get_store().find_element_user(DEL$2, 0));
            if (cTTrackChange2 == null) {
                cTTrackChange2 = (CTTrackChange)((Object)this.get_store().add_element_user(DEL$2));
            }
            cTTrackChange2.set(cTTrackChange);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTrackChange addNewDel() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange = null;
            cTTrackChange = (CTTrackChange)((Object)this.get_store().add_element_user(DEL$2));
            return cTTrackChange;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetDel() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DEL$2, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTrackChange getMoveFrom() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange = null;
            cTTrackChange = (CTTrackChange)((Object)this.get_store().find_element_user(MOVEFROM$4, 0));
            if (cTTrackChange == null) {
                return null;
            }
            return cTTrackChange;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetMoveFrom() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(MOVEFROM$4) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setMoveFrom(CTTrackChange cTTrackChange) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange2 = null;
            cTTrackChange2 = (CTTrackChange)((Object)this.get_store().find_element_user(MOVEFROM$4, 0));
            if (cTTrackChange2 == null) {
                cTTrackChange2 = (CTTrackChange)((Object)this.get_store().add_element_user(MOVEFROM$4));
            }
            cTTrackChange2.set(cTTrackChange);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTrackChange addNewMoveFrom() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange = null;
            cTTrackChange = (CTTrackChange)((Object)this.get_store().add_element_user(MOVEFROM$4));
            return cTTrackChange;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetMoveFrom() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(MOVEFROM$4, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTrackChange getMoveTo() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange = null;
            cTTrackChange = (CTTrackChange)((Object)this.get_store().find_element_user(MOVETO$6, 0));
            if (cTTrackChange == null) {
                return null;
            }
            return cTTrackChange;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetMoveTo() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(MOVETO$6) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setMoveTo(CTTrackChange cTTrackChange) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange2 = null;
            cTTrackChange2 = (CTTrackChange)((Object)this.get_store().find_element_user(MOVETO$6, 0));
            if (cTTrackChange2 == null) {
                cTTrackChange2 = (CTTrackChange)((Object)this.get_store().add_element_user(MOVETO$6));
            }
            cTTrackChange2.set(cTTrackChange);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTrackChange addNewMoveTo() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTrackChange cTTrackChange = null;
            cTTrackChange = (CTTrackChange)((Object)this.get_store().add_element_user(MOVETO$6));
            return cTTrackChange;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetMoveTo() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(MOVETO$6, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTString getRStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString = null;
            cTString = (CTString)((Object)this.get_store().find_element_user(RSTYLE$8, 0));
            if (cTString == null) {
                return null;
            }
            return cTString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetRStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(RSTYLE$8) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setRStyle(CTString cTString) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString2 = null;
            cTString2 = (CTString)((Object)this.get_store().find_element_user(RSTYLE$8, 0));
            if (cTString2 == null) {
                cTString2 = (CTString)((Object)this.get_store().add_element_user(RSTYLE$8));
            }
            cTString2.set(cTString);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTString addNewRStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTString cTString = null;
            cTString = (CTString)((Object)this.get_store().add_element_user(RSTYLE$8));
            return cTString;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetRStyle() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(RSTYLE$8, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFonts getRFonts() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFonts cTFonts = null;
            cTFonts = (CTFonts)((Object)this.get_store().find_element_user(RFONTS$10, 0));
            if (cTFonts == null) {
                return null;
            }
            return cTFonts;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetRFonts() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(RFONTS$10) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setRFonts(CTFonts cTFonts) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFonts cTFonts2 = null;
            cTFonts2 = (CTFonts)((Object)this.get_store().find_element_user(RFONTS$10, 0));
            if (cTFonts2 == null) {
                cTFonts2 = (CTFonts)((Object)this.get_store().add_element_user(RFONTS$10));
            }
            cTFonts2.set(cTFonts);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFonts addNewRFonts() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFonts cTFonts = null;
            cTFonts = (CTFonts)((Object)this.get_store().add_element_user(RFONTS$10));
            return cTFonts;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetRFonts() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(RFONTS$10, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getB() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(B$12, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetB() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(B$12) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setB(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(B$12, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(B$12));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewB() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(B$12));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetB() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(B$12, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getBCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(BCS$14, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BCS$14) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBCs(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(BCS$14, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(BCS$14));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewBCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(BCS$14));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BCS$14, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getI() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(I$16, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetI() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(I$16) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setI(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(I$16, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(I$16));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewI() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(I$16));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetI() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(I$16, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getICs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(ICS$18, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetICs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ICS$18) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setICs(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(ICS$18, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(ICS$18));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewICs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(ICS$18));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetICs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ICS$18, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getCaps() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(CAPS$20, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetCaps() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CAPS$20) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setCaps(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(CAPS$20, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(CAPS$20));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewCaps() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(CAPS$20));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetCaps() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CAPS$20, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getSmallCaps() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(SMALLCAPS$22, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSmallCaps() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SMALLCAPS$22) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSmallCaps(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(SMALLCAPS$22, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(SMALLCAPS$22));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewSmallCaps() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(SMALLCAPS$22));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSmallCaps() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SMALLCAPS$22, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getStrike() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(STRIKE$24, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetStrike() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(STRIKE$24) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setStrike(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(STRIKE$24, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(STRIKE$24));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewStrike() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(STRIKE$24));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetStrike() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(STRIKE$24, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getDstrike() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(DSTRIKE$26, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetDstrike() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DSTRIKE$26) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setDstrike(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(DSTRIKE$26, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(DSTRIKE$26));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewDstrike() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(DSTRIKE$26));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetDstrike() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DSTRIKE$26, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getOutline() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(OUTLINE$28, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetOutline() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(OUTLINE$28) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setOutline(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(OUTLINE$28, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(OUTLINE$28));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewOutline() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(OUTLINE$28));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetOutline() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(OUTLINE$28, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getShadow() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(SHADOW$30, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetShadow() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SHADOW$30) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setShadow(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(SHADOW$30, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(SHADOW$30));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewShadow() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(SHADOW$30));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetShadow() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SHADOW$30, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getEmboss() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(EMBOSS$32, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetEmboss() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(EMBOSS$32) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setEmboss(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(EMBOSS$32, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(EMBOSS$32));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewEmboss() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(EMBOSS$32));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetEmboss() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(EMBOSS$32, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getImprint() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(IMPRINT$34, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetImprint() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(IMPRINT$34) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setImprint(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(IMPRINT$34, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(IMPRINT$34));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewImprint() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(IMPRINT$34));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetImprint() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(IMPRINT$34, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getNoProof() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(NOPROOF$36, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetNoProof() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(NOPROOF$36) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setNoProof(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(NOPROOF$36, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(NOPROOF$36));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewNoProof() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(NOPROOF$36));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetNoProof() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(NOPROOF$36, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getSnapToGrid() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(SNAPTOGRID$38, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSnapToGrid() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SNAPTOGRID$38) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSnapToGrid(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(SNAPTOGRID$38, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(SNAPTOGRID$38));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewSnapToGrid() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(SNAPTOGRID$38));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSnapToGrid() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SNAPTOGRID$38, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getVanish() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(VANISH$40, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetVanish() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(VANISH$40) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setVanish(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(VANISH$40, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(VANISH$40));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewVanish() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(VANISH$40));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetVanish() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(VANISH$40, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getWebHidden() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(WEBHIDDEN$42, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetWebHidden() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(WEBHIDDEN$42) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setWebHidden(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(WEBHIDDEN$42, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(WEBHIDDEN$42));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewWebHidden() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(WEBHIDDEN$42));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetWebHidden() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(WEBHIDDEN$42, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTColor getColor() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColor cTColor = null;
            cTColor = (CTColor)((Object)this.get_store().find_element_user(COLOR$44, 0));
            if (cTColor == null) {
                return null;
            }
            return cTColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetColor() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(COLOR$44) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setColor(CTColor cTColor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColor cTColor2 = null;
            cTColor2 = (CTColor)((Object)this.get_store().find_element_user(COLOR$44, 0));
            if (cTColor2 == null) {
                cTColor2 = (CTColor)((Object)this.get_store().add_element_user(COLOR$44));
            }
            cTColor2.set(cTColor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTColor addNewColor() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColor cTColor = null;
            cTColor = (CTColor)((Object)this.get_store().add_element_user(COLOR$44));
            return cTColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetColor() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(COLOR$44, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSignedTwipsMeasure getSpacing() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSignedTwipsMeasure cTSignedTwipsMeasure = null;
            cTSignedTwipsMeasure = (CTSignedTwipsMeasure)this.get_store().find_element_user(SPACING$46, 0);
            if (cTSignedTwipsMeasure == null) {
                return null;
            }
            return cTSignedTwipsMeasure;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSpacing() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SPACING$46) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSpacing(CTSignedTwipsMeasure cTSignedTwipsMeasure) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSignedTwipsMeasure cTSignedTwipsMeasure2 = null;
            cTSignedTwipsMeasure2 = (CTSignedTwipsMeasure)this.get_store().find_element_user(SPACING$46, 0);
            if (cTSignedTwipsMeasure2 == null) {
                cTSignedTwipsMeasure2 = (CTSignedTwipsMeasure)this.get_store().add_element_user(SPACING$46);
            }
            cTSignedTwipsMeasure2.set((XmlObject)cTSignedTwipsMeasure);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSignedTwipsMeasure addNewSpacing() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSignedTwipsMeasure cTSignedTwipsMeasure = null;
            cTSignedTwipsMeasure = (CTSignedTwipsMeasure)this.get_store().add_element_user(SPACING$46);
            return cTSignedTwipsMeasure;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSpacing() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SPACING$46, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextScale getW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextScale cTTextScale = null;
            cTTextScale = (CTTextScale)this.get_store().find_element_user(W$48, 0);
            if (cTTextScale == null) {
                return null;
            }
            return cTTextScale;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(W$48) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setW(CTTextScale cTTextScale) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextScale cTTextScale2 = null;
            cTTextScale2 = (CTTextScale)this.get_store().find_element_user(W$48, 0);
            if (cTTextScale2 == null) {
                cTTextScale2 = (CTTextScale)this.get_store().add_element_user(W$48);
            }
            cTTextScale2.set((XmlObject)cTTextScale);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextScale addNewW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextScale cTTextScale = null;
            cTTextScale = (CTTextScale)this.get_store().add_element_user(W$48);
            return cTTextScale;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(W$48, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHpsMeasure getKern() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHpsMeasure cTHpsMeasure = null;
            cTHpsMeasure = (CTHpsMeasure)((Object)this.get_store().find_element_user(KERN$50, 0));
            if (cTHpsMeasure == null) {
                return null;
            }
            return cTHpsMeasure;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetKern() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(KERN$50) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setKern(CTHpsMeasure cTHpsMeasure) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHpsMeasure cTHpsMeasure2 = null;
            cTHpsMeasure2 = (CTHpsMeasure)((Object)this.get_store().find_element_user(KERN$50, 0));
            if (cTHpsMeasure2 == null) {
                cTHpsMeasure2 = (CTHpsMeasure)((Object)this.get_store().add_element_user(KERN$50));
            }
            cTHpsMeasure2.set(cTHpsMeasure);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHpsMeasure addNewKern() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHpsMeasure cTHpsMeasure = null;
            cTHpsMeasure = (CTHpsMeasure)((Object)this.get_store().add_element_user(KERN$50));
            return cTHpsMeasure;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetKern() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(KERN$50, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSignedHpsMeasure getPosition() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSignedHpsMeasure cTSignedHpsMeasure = null;
            cTSignedHpsMeasure = (CTSignedHpsMeasure)((Object)this.get_store().find_element_user(POSITION$52, 0));
            if (cTSignedHpsMeasure == null) {
                return null;
            }
            return cTSignedHpsMeasure;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetPosition() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(POSITION$52) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setPosition(CTSignedHpsMeasure cTSignedHpsMeasure) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSignedHpsMeasure cTSignedHpsMeasure2 = null;
            cTSignedHpsMeasure2 = (CTSignedHpsMeasure)((Object)this.get_store().find_element_user(POSITION$52, 0));
            if (cTSignedHpsMeasure2 == null) {
                cTSignedHpsMeasure2 = (CTSignedHpsMeasure)((Object)this.get_store().add_element_user(POSITION$52));
            }
            cTSignedHpsMeasure2.set(cTSignedHpsMeasure);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTSignedHpsMeasure addNewPosition() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTSignedHpsMeasure cTSignedHpsMeasure = null;
            cTSignedHpsMeasure = (CTSignedHpsMeasure)((Object)this.get_store().add_element_user(POSITION$52));
            return cTSignedHpsMeasure;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetPosition() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(POSITION$52, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHpsMeasure getSz() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHpsMeasure cTHpsMeasure = null;
            cTHpsMeasure = (CTHpsMeasure)((Object)this.get_store().find_element_user(SZ$54, 0));
            if (cTHpsMeasure == null) {
                return null;
            }
            return cTHpsMeasure;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSz() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SZ$54) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSz(CTHpsMeasure cTHpsMeasure) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHpsMeasure cTHpsMeasure2 = null;
            cTHpsMeasure2 = (CTHpsMeasure)((Object)this.get_store().find_element_user(SZ$54, 0));
            if (cTHpsMeasure2 == null) {
                cTHpsMeasure2 = (CTHpsMeasure)((Object)this.get_store().add_element_user(SZ$54));
            }
            cTHpsMeasure2.set(cTHpsMeasure);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHpsMeasure addNewSz() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHpsMeasure cTHpsMeasure = null;
            cTHpsMeasure = (CTHpsMeasure)((Object)this.get_store().add_element_user(SZ$54));
            return cTHpsMeasure;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSz() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SZ$54, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHpsMeasure getSzCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHpsMeasure cTHpsMeasure = null;
            cTHpsMeasure = (CTHpsMeasure)((Object)this.get_store().find_element_user(SZCS$56, 0));
            if (cTHpsMeasure == null) {
                return null;
            }
            return cTHpsMeasure;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSzCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SZCS$56) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSzCs(CTHpsMeasure cTHpsMeasure) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHpsMeasure cTHpsMeasure2 = null;
            cTHpsMeasure2 = (CTHpsMeasure)((Object)this.get_store().find_element_user(SZCS$56, 0));
            if (cTHpsMeasure2 == null) {
                cTHpsMeasure2 = (CTHpsMeasure)((Object)this.get_store().add_element_user(SZCS$56));
            }
            cTHpsMeasure2.set(cTHpsMeasure);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHpsMeasure addNewSzCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHpsMeasure cTHpsMeasure = null;
            cTHpsMeasure = (CTHpsMeasure)((Object)this.get_store().add_element_user(SZCS$56));
            return cTHpsMeasure;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSzCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SZCS$56, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHighlight getHighlight() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHighlight cTHighlight = null;
            cTHighlight = (CTHighlight)this.get_store().find_element_user(HIGHLIGHT$58, 0);
            if (cTHighlight == null) {
                return null;
            }
            return cTHighlight;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetHighlight() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(HIGHLIGHT$58) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setHighlight(CTHighlight cTHighlight) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHighlight cTHighlight2 = null;
            cTHighlight2 = (CTHighlight)this.get_store().find_element_user(HIGHLIGHT$58, 0);
            if (cTHighlight2 == null) {
                cTHighlight2 = (CTHighlight)this.get_store().add_element_user(HIGHLIGHT$58);
            }
            cTHighlight2.set((XmlObject)cTHighlight);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTHighlight addNewHighlight() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTHighlight cTHighlight = null;
            cTHighlight = (CTHighlight)this.get_store().add_element_user(HIGHLIGHT$58);
            return cTHighlight;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetHighlight() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(HIGHLIGHT$58, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTUnderline getU() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTUnderline cTUnderline = null;
            cTUnderline = (CTUnderline)((Object)this.get_store().find_element_user(U$60, 0));
            if (cTUnderline == null) {
                return null;
            }
            return cTUnderline;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetU() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(U$60) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setU(CTUnderline cTUnderline) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTUnderline cTUnderline2 = null;
            cTUnderline2 = (CTUnderline)((Object)this.get_store().find_element_user(U$60, 0));
            if (cTUnderline2 == null) {
                cTUnderline2 = (CTUnderline)((Object)this.get_store().add_element_user(U$60));
            }
            cTUnderline2.set(cTUnderline);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTUnderline addNewU() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTUnderline cTUnderline = null;
            cTUnderline = (CTUnderline)((Object)this.get_store().add_element_user(U$60));
            return cTUnderline;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetU() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(U$60, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextEffect getEffect() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextEffect cTTextEffect = null;
            cTTextEffect = (CTTextEffect)this.get_store().find_element_user(EFFECT$62, 0);
            if (cTTextEffect == null) {
                return null;
            }
            return cTTextEffect;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetEffect() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(EFFECT$62) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setEffect(CTTextEffect cTTextEffect) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextEffect cTTextEffect2 = null;
            cTTextEffect2 = (CTTextEffect)this.get_store().find_element_user(EFFECT$62, 0);
            if (cTTextEffect2 == null) {
                cTTextEffect2 = (CTTextEffect)this.get_store().add_element_user(EFFECT$62);
            }
            cTTextEffect2.set((XmlObject)cTTextEffect);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextEffect addNewEffect() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextEffect cTTextEffect = null;
            cTTextEffect = (CTTextEffect)this.get_store().add_element_user(EFFECT$62);
            return cTTextEffect;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetEffect() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(EFFECT$62, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTBorder getBdr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBorder cTBorder = null;
            cTBorder = (CTBorder)((Object)this.get_store().find_element_user(BDR$64, 0));
            if (cTBorder == null) {
                return null;
            }
            return cTBorder;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBdr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BDR$64) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBdr(CTBorder cTBorder) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBorder cTBorder2 = null;
            cTBorder2 = (CTBorder)((Object)this.get_store().find_element_user(BDR$64, 0));
            if (cTBorder2 == null) {
                cTBorder2 = (CTBorder)((Object)this.get_store().add_element_user(BDR$64));
            }
            cTBorder2.set(cTBorder);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTBorder addNewBdr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBorder cTBorder = null;
            cTBorder = (CTBorder)((Object)this.get_store().add_element_user(BDR$64));
            return cTBorder;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBdr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BDR$64, 0);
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
            cTShd = (CTShd)((Object)this.get_store().find_element_user(SHD$66, 0));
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
            return this.get_store().count_elements(SHD$66) != 0;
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
            cTShd2 = (CTShd)((Object)this.get_store().find_element_user(SHD$66, 0));
            if (cTShd2 == null) {
                cTShd2 = (CTShd)((Object)this.get_store().add_element_user(SHD$66));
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
            cTShd = (CTShd)((Object)this.get_store().add_element_user(SHD$66));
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
            this.get_store().remove_element(SHD$66, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFitText getFitText() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFitText cTFitText = null;
            cTFitText = (CTFitText)this.get_store().find_element_user(FITTEXT$68, 0);
            if (cTFitText == null) {
                return null;
            }
            return cTFitText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetFitText() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(FITTEXT$68) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setFitText(CTFitText cTFitText) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFitText cTFitText2 = null;
            cTFitText2 = (CTFitText)this.get_store().find_element_user(FITTEXT$68, 0);
            if (cTFitText2 == null) {
                cTFitText2 = (CTFitText)this.get_store().add_element_user(FITTEXT$68);
            }
            cTFitText2.set((XmlObject)cTFitText);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTFitText addNewFitText() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFitText cTFitText = null;
            cTFitText = (CTFitText)this.get_store().add_element_user(FITTEXT$68);
            return cTFitText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetFitText() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(FITTEXT$68, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTVerticalAlignRun getVertAlign() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVerticalAlignRun cTVerticalAlignRun = null;
            cTVerticalAlignRun = (CTVerticalAlignRun)((Object)this.get_store().find_element_user(VERTALIGN$70, 0));
            if (cTVerticalAlignRun == null) {
                return null;
            }
            return cTVerticalAlignRun;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetVertAlign() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(VERTALIGN$70) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setVertAlign(CTVerticalAlignRun cTVerticalAlignRun) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVerticalAlignRun cTVerticalAlignRun2 = null;
            cTVerticalAlignRun2 = (CTVerticalAlignRun)((Object)this.get_store().find_element_user(VERTALIGN$70, 0));
            if (cTVerticalAlignRun2 == null) {
                cTVerticalAlignRun2 = (CTVerticalAlignRun)((Object)this.get_store().add_element_user(VERTALIGN$70));
            }
            cTVerticalAlignRun2.set(cTVerticalAlignRun);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTVerticalAlignRun addNewVertAlign() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVerticalAlignRun cTVerticalAlignRun = null;
            cTVerticalAlignRun = (CTVerticalAlignRun)((Object)this.get_store().add_element_user(VERTALIGN$70));
            return cTVerticalAlignRun;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetVertAlign() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(VERTALIGN$70, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getRtl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(RTL$72, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetRtl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(RTL$72) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setRtl(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(RTL$72, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(RTL$72));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewRtl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(RTL$72));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetRtl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(RTL$72, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(CS$74, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CS$74) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setCs(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(CS$74, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(CS$74));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(CS$74));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetCs() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CS$74, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTEm getEm() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEm cTEm = null;
            cTEm = (CTEm)this.get_store().find_element_user(EM$76, 0);
            if (cTEm == null) {
                return null;
            }
            return cTEm;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetEm() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(EM$76) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setEm(CTEm cTEm) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEm cTEm2 = null;
            cTEm2 = (CTEm)this.get_store().find_element_user(EM$76, 0);
            if (cTEm2 == null) {
                cTEm2 = (CTEm)this.get_store().add_element_user(EM$76);
            }
            cTEm2.set((XmlObject)cTEm);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTEm addNewEm() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEm cTEm = null;
            cTEm = (CTEm)this.get_store().add_element_user(EM$76);
            return cTEm;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetEm() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(EM$76, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTLanguage getLang() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLanguage cTLanguage = null;
            cTLanguage = (CTLanguage)((Object)this.get_store().find_element_user(LANG$78, 0));
            if (cTLanguage == null) {
                return null;
            }
            return cTLanguage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetLang() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(LANG$78) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setLang(CTLanguage cTLanguage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLanguage cTLanguage2 = null;
            cTLanguage2 = (CTLanguage)((Object)this.get_store().find_element_user(LANG$78, 0));
            if (cTLanguage2 == null) {
                cTLanguage2 = (CTLanguage)((Object)this.get_store().add_element_user(LANG$78));
            }
            cTLanguage2.set(cTLanguage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTLanguage addNewLang() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTLanguage cTLanguage = null;
            cTLanguage = (CTLanguage)((Object)this.get_store().add_element_user(LANG$78));
            return cTLanguage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetLang() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(LANG$78, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTEastAsianLayout getEastAsianLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEastAsianLayout cTEastAsianLayout = null;
            cTEastAsianLayout = (CTEastAsianLayout)this.get_store().find_element_user(EASTASIANLAYOUT$80, 0);
            if (cTEastAsianLayout == null) {
                return null;
            }
            return cTEastAsianLayout;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetEastAsianLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(EASTASIANLAYOUT$80) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setEastAsianLayout(CTEastAsianLayout cTEastAsianLayout) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEastAsianLayout cTEastAsianLayout2 = null;
            cTEastAsianLayout2 = (CTEastAsianLayout)this.get_store().find_element_user(EASTASIANLAYOUT$80, 0);
            if (cTEastAsianLayout2 == null) {
                cTEastAsianLayout2 = (CTEastAsianLayout)this.get_store().add_element_user(EASTASIANLAYOUT$80);
            }
            cTEastAsianLayout2.set((XmlObject)cTEastAsianLayout);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTEastAsianLayout addNewEastAsianLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTEastAsianLayout cTEastAsianLayout = null;
            cTEastAsianLayout = (CTEastAsianLayout)this.get_store().add_element_user(EASTASIANLAYOUT$80);
            return cTEastAsianLayout;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetEastAsianLayout() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(EASTASIANLAYOUT$80, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getSpecVanish() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(SPECVANISH$82, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSpecVanish() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SPECVANISH$82) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSpecVanish(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(SPECVANISH$82, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(SPECVANISH$82));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewSpecVanish() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(SPECVANISH$82));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSpecVanish() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SPECVANISH$82, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff getOMath() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().find_element_user(OMATH$84, 0));
            if (cTOnOff == null) {
                return null;
            }
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetOMath() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(OMATH$84) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setOMath(CTOnOff cTOnOff) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff2 = null;
            cTOnOff2 = (CTOnOff)((Object)this.get_store().find_element_user(OMATH$84, 0));
            if (cTOnOff2 == null) {
                cTOnOff2 = (CTOnOff)((Object)this.get_store().add_element_user(OMATH$84));
            }
            cTOnOff2.set(cTOnOff);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTOnOff addNewOMath() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTOnOff cTOnOff = null;
            cTOnOff = (CTOnOff)((Object)this.get_store().add_element_user(OMATH$84));
            return cTOnOff;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetOMath() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(OMATH$84, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTParaRPrChange getRPrChange() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTParaRPrChange cTParaRPrChange = null;
            cTParaRPrChange = (CTParaRPrChange)this.get_store().find_element_user(RPRCHANGE$86, 0);
            if (cTParaRPrChange == null) {
                return null;
            }
            return cTParaRPrChange;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetRPrChange() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(RPRCHANGE$86) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setRPrChange(CTParaRPrChange cTParaRPrChange) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTParaRPrChange cTParaRPrChange2 = null;
            cTParaRPrChange2 = (CTParaRPrChange)this.get_store().find_element_user(RPRCHANGE$86, 0);
            if (cTParaRPrChange2 == null) {
                cTParaRPrChange2 = (CTParaRPrChange)this.get_store().add_element_user(RPRCHANGE$86);
            }
            cTParaRPrChange2.set((XmlObject)cTParaRPrChange);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTParaRPrChange addNewRPrChange() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTParaRPrChange cTParaRPrChange = null;
            cTParaRPrChange = (CTParaRPrChange)this.get_store().add_element_user(RPRCHANGE$86);
            return cTParaRPrChange;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetRPrChange() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(RPRCHANGE$86, 0);
        }
    }
}

