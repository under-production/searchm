/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTTextBlipBullet
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletColorFollowText
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletSizeFollowText
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletTypefaceFollowText
 *  org.openxmlformats.schemas.drawingml.x2006.main.STTextFontAlignType
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextAutonumberBullet;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBlipBullet;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletColorFollowText;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletSizeFollowText;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletSizePercent;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletSizePoint;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBulletTypefaceFollowText;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharBullet;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextFont;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextNoBullet;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextSpacing;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextTabStopList;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate32;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextAlignType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextFontAlignType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextIndent;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextIndentLevelType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextMargin;

public class CTTextParagraphPropertiesImpl
extends XmlComplexContentImpl
implements CTTextParagraphProperties {
    private static final QName LNSPC$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnSpc");
    private static final QName SPCBEF$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "spcBef");
    private static final QName SPCAFT$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "spcAft");
    private static final QName BUCLRTX$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buClrTx");
    private static final QName BUCLR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buClr");
    private static final QName BUSZTX$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buSzTx");
    private static final QName BUSZPCT$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buSzPct");
    private static final QName BUSZPTS$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buSzPts");
    private static final QName BUFONTTX$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buFontTx");
    private static final QName BUFONT$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buFont");
    private static final QName BUNONE$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buNone");
    private static final QName BUAUTONUM$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buAutoNum");
    private static final QName BUCHAR$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buChar");
    private static final QName BUBLIP$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "buBlip");
    private static final QName TABLST$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tabLst");
    private static final QName DEFRPR$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "defRPr");
    private static final QName EXTLST$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
    private static final QName MARL$34 = new QName("", "marL");
    private static final QName MARR$36 = new QName("", "marR");
    private static final QName LVL$38 = new QName("", "lvl");
    private static final QName INDENT$40 = new QName("", "indent");
    private static final QName ALGN$42 = new QName("", "algn");
    private static final QName DEFTABSZ$44 = new QName("", "defTabSz");
    private static final QName RTL$46 = new QName("", "rtl");
    private static final QName EALNBRK$48 = new QName("", "eaLnBrk");
    private static final QName FONTALGN$50 = new QName("", "fontAlgn");
    private static final QName LATINLNBRK$52 = new QName("", "latinLnBrk");
    private static final QName HANGINGPUNCT$54 = new QName("", "hangingPunct");

    public CTTextParagraphPropertiesImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextSpacing getLnSpc() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextSpacing cTTextSpacing = null;
            cTTextSpacing = (CTTextSpacing)((Object)this.get_store().find_element_user(LNSPC$0, 0));
            if (cTTextSpacing == null) {
                return null;
            }
            return cTTextSpacing;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetLnSpc() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(LNSPC$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setLnSpc(CTTextSpacing cTTextSpacing) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextSpacing cTTextSpacing2 = null;
            cTTextSpacing2 = (CTTextSpacing)((Object)this.get_store().find_element_user(LNSPC$0, 0));
            if (cTTextSpacing2 == null) {
                cTTextSpacing2 = (CTTextSpacing)((Object)this.get_store().add_element_user(LNSPC$0));
            }
            cTTextSpacing2.set(cTTextSpacing);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextSpacing addNewLnSpc() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextSpacing cTTextSpacing = null;
            cTTextSpacing = (CTTextSpacing)((Object)this.get_store().add_element_user(LNSPC$0));
            return cTTextSpacing;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetLnSpc() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(LNSPC$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextSpacing getSpcBef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextSpacing cTTextSpacing = null;
            cTTextSpacing = (CTTextSpacing)((Object)this.get_store().find_element_user(SPCBEF$2, 0));
            if (cTTextSpacing == null) {
                return null;
            }
            return cTTextSpacing;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSpcBef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SPCBEF$2) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSpcBef(CTTextSpacing cTTextSpacing) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextSpacing cTTextSpacing2 = null;
            cTTextSpacing2 = (CTTextSpacing)((Object)this.get_store().find_element_user(SPCBEF$2, 0));
            if (cTTextSpacing2 == null) {
                cTTextSpacing2 = (CTTextSpacing)((Object)this.get_store().add_element_user(SPCBEF$2));
            }
            cTTextSpacing2.set(cTTextSpacing);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextSpacing addNewSpcBef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextSpacing cTTextSpacing = null;
            cTTextSpacing = (CTTextSpacing)((Object)this.get_store().add_element_user(SPCBEF$2));
            return cTTextSpacing;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSpcBef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SPCBEF$2, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextSpacing getSpcAft() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextSpacing cTTextSpacing = null;
            cTTextSpacing = (CTTextSpacing)((Object)this.get_store().find_element_user(SPCAFT$4, 0));
            if (cTTextSpacing == null) {
                return null;
            }
            return cTTextSpacing;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetSpcAft() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SPCAFT$4) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSpcAft(CTTextSpacing cTTextSpacing) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextSpacing cTTextSpacing2 = null;
            cTTextSpacing2 = (CTTextSpacing)((Object)this.get_store().find_element_user(SPCAFT$4, 0));
            if (cTTextSpacing2 == null) {
                cTTextSpacing2 = (CTTextSpacing)((Object)this.get_store().add_element_user(SPCAFT$4));
            }
            cTTextSpacing2.set(cTTextSpacing);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextSpacing addNewSpcAft() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextSpacing cTTextSpacing = null;
            cTTextSpacing = (CTTextSpacing)((Object)this.get_store().add_element_user(SPCAFT$4));
            return cTTextSpacing;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetSpcAft() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SPCAFT$4, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBulletColorFollowText getBuClrTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletColorFollowText cTTextBulletColorFollowText = null;
            cTTextBulletColorFollowText = (CTTextBulletColorFollowText)this.get_store().find_element_user(BUCLRTX$6, 0);
            if (cTTextBulletColorFollowText == null) {
                return null;
            }
            return cTTextBulletColorFollowText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuClrTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUCLRTX$6) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuClrTx(CTTextBulletColorFollowText cTTextBulletColorFollowText) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletColorFollowText cTTextBulletColorFollowText2 = null;
            cTTextBulletColorFollowText2 = (CTTextBulletColorFollowText)this.get_store().find_element_user(BUCLRTX$6, 0);
            if (cTTextBulletColorFollowText2 == null) {
                cTTextBulletColorFollowText2 = (CTTextBulletColorFollowText)this.get_store().add_element_user(BUCLRTX$6);
            }
            cTTextBulletColorFollowText2.set((XmlObject)cTTextBulletColorFollowText);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBulletColorFollowText addNewBuClrTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletColorFollowText cTTextBulletColorFollowText = null;
            cTTextBulletColorFollowText = (CTTextBulletColorFollowText)this.get_store().add_element_user(BUCLRTX$6);
            return cTTextBulletColorFollowText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuClrTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUCLRTX$6, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTColor getBuClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColor cTColor = null;
            cTColor = (CTColor)((Object)this.get_store().find_element_user(BUCLR$8, 0));
            if (cTColor == null) {
                return null;
            }
            return cTColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUCLR$8) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuClr(CTColor cTColor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColor cTColor2 = null;
            cTColor2 = (CTColor)((Object)this.get_store().find_element_user(BUCLR$8, 0));
            if (cTColor2 == null) {
                cTColor2 = (CTColor)((Object)this.get_store().add_element_user(BUCLR$8));
            }
            cTColor2.set(cTColor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTColor addNewBuClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColor cTColor = null;
            cTColor = (CTColor)((Object)this.get_store().add_element_user(BUCLR$8));
            return cTColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuClr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUCLR$8, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBulletSizeFollowText getBuSzTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletSizeFollowText cTTextBulletSizeFollowText = null;
            cTTextBulletSizeFollowText = (CTTextBulletSizeFollowText)this.get_store().find_element_user(BUSZTX$10, 0);
            if (cTTextBulletSizeFollowText == null) {
                return null;
            }
            return cTTextBulletSizeFollowText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuSzTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUSZTX$10) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuSzTx(CTTextBulletSizeFollowText cTTextBulletSizeFollowText) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletSizeFollowText cTTextBulletSizeFollowText2 = null;
            cTTextBulletSizeFollowText2 = (CTTextBulletSizeFollowText)this.get_store().find_element_user(BUSZTX$10, 0);
            if (cTTextBulletSizeFollowText2 == null) {
                cTTextBulletSizeFollowText2 = (CTTextBulletSizeFollowText)this.get_store().add_element_user(BUSZTX$10);
            }
            cTTextBulletSizeFollowText2.set((XmlObject)cTTextBulletSizeFollowText);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBulletSizeFollowText addNewBuSzTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletSizeFollowText cTTextBulletSizeFollowText = null;
            cTTextBulletSizeFollowText = (CTTextBulletSizeFollowText)this.get_store().add_element_user(BUSZTX$10);
            return cTTextBulletSizeFollowText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuSzTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUSZTX$10, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBulletSizePercent getBuSzPct() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletSizePercent cTTextBulletSizePercent = null;
            cTTextBulletSizePercent = (CTTextBulletSizePercent)((Object)this.get_store().find_element_user(BUSZPCT$12, 0));
            if (cTTextBulletSizePercent == null) {
                return null;
            }
            return cTTextBulletSizePercent;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuSzPct() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUSZPCT$12) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuSzPct(CTTextBulletSizePercent cTTextBulletSizePercent) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletSizePercent cTTextBulletSizePercent2 = null;
            cTTextBulletSizePercent2 = (CTTextBulletSizePercent)((Object)this.get_store().find_element_user(BUSZPCT$12, 0));
            if (cTTextBulletSizePercent2 == null) {
                cTTextBulletSizePercent2 = (CTTextBulletSizePercent)((Object)this.get_store().add_element_user(BUSZPCT$12));
            }
            cTTextBulletSizePercent2.set(cTTextBulletSizePercent);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBulletSizePercent addNewBuSzPct() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletSizePercent cTTextBulletSizePercent = null;
            cTTextBulletSizePercent = (CTTextBulletSizePercent)((Object)this.get_store().add_element_user(BUSZPCT$12));
            return cTTextBulletSizePercent;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuSzPct() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUSZPCT$12, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBulletSizePoint getBuSzPts() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletSizePoint cTTextBulletSizePoint = null;
            cTTextBulletSizePoint = (CTTextBulletSizePoint)((Object)this.get_store().find_element_user(BUSZPTS$14, 0));
            if (cTTextBulletSizePoint == null) {
                return null;
            }
            return cTTextBulletSizePoint;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuSzPts() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUSZPTS$14) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuSzPts(CTTextBulletSizePoint cTTextBulletSizePoint) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletSizePoint cTTextBulletSizePoint2 = null;
            cTTextBulletSizePoint2 = (CTTextBulletSizePoint)((Object)this.get_store().find_element_user(BUSZPTS$14, 0));
            if (cTTextBulletSizePoint2 == null) {
                cTTextBulletSizePoint2 = (CTTextBulletSizePoint)((Object)this.get_store().add_element_user(BUSZPTS$14));
            }
            cTTextBulletSizePoint2.set(cTTextBulletSizePoint);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBulletSizePoint addNewBuSzPts() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletSizePoint cTTextBulletSizePoint = null;
            cTTextBulletSizePoint = (CTTextBulletSizePoint)((Object)this.get_store().add_element_user(BUSZPTS$14));
            return cTTextBulletSizePoint;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuSzPts() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUSZPTS$14, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBulletTypefaceFollowText getBuFontTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletTypefaceFollowText cTTextBulletTypefaceFollowText = null;
            cTTextBulletTypefaceFollowText = (CTTextBulletTypefaceFollowText)this.get_store().find_element_user(BUFONTTX$16, 0);
            if (cTTextBulletTypefaceFollowText == null) {
                return null;
            }
            return cTTextBulletTypefaceFollowText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuFontTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUFONTTX$16) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuFontTx(CTTextBulletTypefaceFollowText cTTextBulletTypefaceFollowText) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletTypefaceFollowText cTTextBulletTypefaceFollowText2 = null;
            cTTextBulletTypefaceFollowText2 = (CTTextBulletTypefaceFollowText)this.get_store().find_element_user(BUFONTTX$16, 0);
            if (cTTextBulletTypefaceFollowText2 == null) {
                cTTextBulletTypefaceFollowText2 = (CTTextBulletTypefaceFollowText)this.get_store().add_element_user(BUFONTTX$16);
            }
            cTTextBulletTypefaceFollowText2.set((XmlObject)cTTextBulletTypefaceFollowText);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBulletTypefaceFollowText addNewBuFontTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBulletTypefaceFollowText cTTextBulletTypefaceFollowText = null;
            cTTextBulletTypefaceFollowText = (CTTextBulletTypefaceFollowText)this.get_store().add_element_user(BUFONTTX$16);
            return cTTextBulletTypefaceFollowText;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuFontTx() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUFONTTX$16, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextFont getBuFont() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextFont cTTextFont = null;
            cTTextFont = (CTTextFont)((Object)this.get_store().find_element_user(BUFONT$18, 0));
            if (cTTextFont == null) {
                return null;
            }
            return cTTextFont;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuFont() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUFONT$18) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuFont(CTTextFont cTTextFont) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextFont cTTextFont2 = null;
            cTTextFont2 = (CTTextFont)((Object)this.get_store().find_element_user(BUFONT$18, 0));
            if (cTTextFont2 == null) {
                cTTextFont2 = (CTTextFont)((Object)this.get_store().add_element_user(BUFONT$18));
            }
            cTTextFont2.set(cTTextFont);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextFont addNewBuFont() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextFont cTTextFont = null;
            cTTextFont = (CTTextFont)((Object)this.get_store().add_element_user(BUFONT$18));
            return cTTextFont;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuFont() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUFONT$18, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextNoBullet getBuNone() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextNoBullet cTTextNoBullet = null;
            cTTextNoBullet = (CTTextNoBullet)((Object)this.get_store().find_element_user(BUNONE$20, 0));
            if (cTTextNoBullet == null) {
                return null;
            }
            return cTTextNoBullet;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuNone() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUNONE$20) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuNone(CTTextNoBullet cTTextNoBullet) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextNoBullet cTTextNoBullet2 = null;
            cTTextNoBullet2 = (CTTextNoBullet)((Object)this.get_store().find_element_user(BUNONE$20, 0));
            if (cTTextNoBullet2 == null) {
                cTTextNoBullet2 = (CTTextNoBullet)((Object)this.get_store().add_element_user(BUNONE$20));
            }
            cTTextNoBullet2.set(cTTextNoBullet);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextNoBullet addNewBuNone() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextNoBullet cTTextNoBullet = null;
            cTTextNoBullet = (CTTextNoBullet)((Object)this.get_store().add_element_user(BUNONE$20));
            return cTTextNoBullet;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuNone() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUNONE$20, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextAutonumberBullet getBuAutoNum() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextAutonumberBullet cTTextAutonumberBullet = null;
            cTTextAutonumberBullet = (CTTextAutonumberBullet)((Object)this.get_store().find_element_user(BUAUTONUM$22, 0));
            if (cTTextAutonumberBullet == null) {
                return null;
            }
            return cTTextAutonumberBullet;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuAutoNum() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUAUTONUM$22) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuAutoNum(CTTextAutonumberBullet cTTextAutonumberBullet) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextAutonumberBullet cTTextAutonumberBullet2 = null;
            cTTextAutonumberBullet2 = (CTTextAutonumberBullet)((Object)this.get_store().find_element_user(BUAUTONUM$22, 0));
            if (cTTextAutonumberBullet2 == null) {
                cTTextAutonumberBullet2 = (CTTextAutonumberBullet)((Object)this.get_store().add_element_user(BUAUTONUM$22));
            }
            cTTextAutonumberBullet2.set(cTTextAutonumberBullet);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextAutonumberBullet addNewBuAutoNum() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextAutonumberBullet cTTextAutonumberBullet = null;
            cTTextAutonumberBullet = (CTTextAutonumberBullet)((Object)this.get_store().add_element_user(BUAUTONUM$22));
            return cTTextAutonumberBullet;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuAutoNum() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUAUTONUM$22, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextCharBullet getBuChar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextCharBullet cTTextCharBullet = null;
            cTTextCharBullet = (CTTextCharBullet)((Object)this.get_store().find_element_user(BUCHAR$24, 0));
            if (cTTextCharBullet == null) {
                return null;
            }
            return cTTextCharBullet;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuChar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUCHAR$24) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuChar(CTTextCharBullet cTTextCharBullet) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextCharBullet cTTextCharBullet2 = null;
            cTTextCharBullet2 = (CTTextCharBullet)((Object)this.get_store().find_element_user(BUCHAR$24, 0));
            if (cTTextCharBullet2 == null) {
                cTTextCharBullet2 = (CTTextCharBullet)((Object)this.get_store().add_element_user(BUCHAR$24));
            }
            cTTextCharBullet2.set(cTTextCharBullet);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextCharBullet addNewBuChar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextCharBullet cTTextCharBullet = null;
            cTTextCharBullet = (CTTextCharBullet)((Object)this.get_store().add_element_user(BUCHAR$24));
            return cTTextCharBullet;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuChar() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUCHAR$24, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBlipBullet getBuBlip() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBlipBullet cTTextBlipBullet = null;
            cTTextBlipBullet = (CTTextBlipBullet)this.get_store().find_element_user(BUBLIP$26, 0);
            if (cTTextBlipBullet == null) {
                return null;
            }
            return cTTextBlipBullet;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetBuBlip() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BUBLIP$26) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setBuBlip(CTTextBlipBullet cTTextBlipBullet) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBlipBullet cTTextBlipBullet2 = null;
            cTTextBlipBullet2 = (CTTextBlipBullet)this.get_store().find_element_user(BUBLIP$26, 0);
            if (cTTextBlipBullet2 == null) {
                cTTextBlipBullet2 = (CTTextBlipBullet)this.get_store().add_element_user(BUBLIP$26);
            }
            cTTextBlipBullet2.set((XmlObject)cTTextBlipBullet);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextBlipBullet addNewBuBlip() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextBlipBullet cTTextBlipBullet = null;
            cTTextBlipBullet = (CTTextBlipBullet)this.get_store().add_element_user(BUBLIP$26);
            return cTTextBlipBullet;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetBuBlip() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BUBLIP$26, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextTabStopList getTabLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextTabStopList cTTextTabStopList = null;
            cTTextTabStopList = (CTTextTabStopList)((Object)this.get_store().find_element_user(TABLST$28, 0));
            if (cTTextTabStopList == null) {
                return null;
            }
            return cTTextTabStopList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetTabLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TABLST$28) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setTabLst(CTTextTabStopList cTTextTabStopList) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextTabStopList cTTextTabStopList2 = null;
            cTTextTabStopList2 = (CTTextTabStopList)((Object)this.get_store().find_element_user(TABLST$28, 0));
            if (cTTextTabStopList2 == null) {
                cTTextTabStopList2 = (CTTextTabStopList)((Object)this.get_store().add_element_user(TABLST$28));
            }
            cTTextTabStopList2.set(cTTextTabStopList);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextTabStopList addNewTabLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextTabStopList cTTextTabStopList = null;
            cTTextTabStopList = (CTTextTabStopList)((Object)this.get_store().add_element_user(TABLST$28));
            return cTTextTabStopList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetTabLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TABLST$28, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextCharacterProperties getDefRPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextCharacterProperties cTTextCharacterProperties = null;
            cTTextCharacterProperties = (CTTextCharacterProperties)((Object)this.get_store().find_element_user(DEFRPR$30, 0));
            if (cTTextCharacterProperties == null) {
                return null;
            }
            return cTTextCharacterProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetDefRPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(DEFRPR$30) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setDefRPr(CTTextCharacterProperties cTTextCharacterProperties) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextCharacterProperties cTTextCharacterProperties2 = null;
            cTTextCharacterProperties2 = (CTTextCharacterProperties)((Object)this.get_store().find_element_user(DEFRPR$30, 0));
            if (cTTextCharacterProperties2 == null) {
                cTTextCharacterProperties2 = (CTTextCharacterProperties)((Object)this.get_store().add_element_user(DEFRPR$30));
            }
            cTTextCharacterProperties2.set(cTTextCharacterProperties);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTTextCharacterProperties addNewDefRPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTTextCharacterProperties cTTextCharacterProperties = null;
            cTTextCharacterProperties = (CTTextCharacterProperties)((Object)this.get_store().add_element_user(DEFRPR$30));
            return cTTextCharacterProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetDefRPr() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(DEFRPR$30, 0);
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
            cTOfficeArtExtensionList = (CTOfficeArtExtensionList)this.get_store().find_element_user(EXTLST$32, 0);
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
            return this.get_store().count_elements(EXTLST$32) != 0;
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
            cTOfficeArtExtensionList2 = (CTOfficeArtExtensionList)this.get_store().find_element_user(EXTLST$32, 0);
            if (cTOfficeArtExtensionList2 == null) {
                cTOfficeArtExtensionList2 = (CTOfficeArtExtensionList)this.get_store().add_element_user(EXTLST$32);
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
            cTOfficeArtExtensionList = (CTOfficeArtExtensionList)this.get_store().add_element_user(EXTLST$32);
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
            this.get_store().remove_element(EXTLST$32, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int getMarL() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(MARL$34));
            if (simpleValue == null) {
                return 0;
            }
            return simpleValue.getIntValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STTextMargin xgetMarL() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextMargin sTTextMargin = null;
            sTTextMargin = (STTextMargin)((Object)this.get_store().find_attribute_user(MARL$34));
            return sTTextMargin;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetMarL() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MARL$34) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setMarL(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(MARL$34));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(MARL$34));
            }
            simpleValue.setIntValue(n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetMarL(STTextMargin sTTextMargin) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextMargin sTTextMargin2 = null;
            sTTextMargin2 = (STTextMargin)((Object)this.get_store().find_attribute_user(MARL$34));
            if (sTTextMargin2 == null) {
                sTTextMargin2 = (STTextMargin)((Object)this.get_store().add_attribute_user(MARL$34));
            }
            sTTextMargin2.set(sTTextMargin);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetMarL() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(MARL$34);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int getMarR() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(MARR$36));
            if (simpleValue == null) {
                return 0;
            }
            return simpleValue.getIntValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STTextMargin xgetMarR() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextMargin sTTextMargin = null;
            sTTextMargin = (STTextMargin)((Object)this.get_store().find_attribute_user(MARR$36));
            return sTTextMargin;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetMarR() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(MARR$36) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setMarR(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(MARR$36));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(MARR$36));
            }
            simpleValue.setIntValue(n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetMarR(STTextMargin sTTextMargin) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextMargin sTTextMargin2 = null;
            sTTextMargin2 = (STTextMargin)((Object)this.get_store().find_attribute_user(MARR$36));
            if (sTTextMargin2 == null) {
                sTTextMargin2 = (STTextMargin)((Object)this.get_store().add_attribute_user(MARR$36));
            }
            sTTextMargin2.set(sTTextMargin);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetMarR() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(MARR$36);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int getLvl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(LVL$38));
            if (simpleValue == null) {
                return 0;
            }
            return simpleValue.getIntValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STTextIndentLevelType xgetLvl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextIndentLevelType sTTextIndentLevelType = null;
            sTTextIndentLevelType = (STTextIndentLevelType)((Object)this.get_store().find_attribute_user(LVL$38));
            return sTTextIndentLevelType;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetLvl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(LVL$38) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setLvl(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(LVL$38));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(LVL$38));
            }
            simpleValue.setIntValue(n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetLvl(STTextIndentLevelType sTTextIndentLevelType) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextIndentLevelType sTTextIndentLevelType2 = null;
            sTTextIndentLevelType2 = (STTextIndentLevelType)((Object)this.get_store().find_attribute_user(LVL$38));
            if (sTTextIndentLevelType2 == null) {
                sTTextIndentLevelType2 = (STTextIndentLevelType)((Object)this.get_store().add_attribute_user(LVL$38));
            }
            sTTextIndentLevelType2.set(sTTextIndentLevelType);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetLvl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(LVL$38);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int getIndent() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(INDENT$40));
            if (simpleValue == null) {
                return 0;
            }
            return simpleValue.getIntValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STTextIndent xgetIndent() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextIndent sTTextIndent = null;
            sTTextIndent = (STTextIndent)((Object)this.get_store().find_attribute_user(INDENT$40));
            return sTTextIndent;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetIndent() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(INDENT$40) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setIndent(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(INDENT$40));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(INDENT$40));
            }
            simpleValue.setIntValue(n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetIndent(STTextIndent sTTextIndent) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextIndent sTTextIndent2 = null;
            sTTextIndent2 = (STTextIndent)((Object)this.get_store().find_attribute_user(INDENT$40));
            if (sTTextIndent2 == null) {
                sTTextIndent2 = (STTextIndent)((Object)this.get_store().add_attribute_user(INDENT$40));
            }
            sTTextIndent2.set(sTTextIndent);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetIndent() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(INDENT$40);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STTextAlignType.Enum getAlgn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(ALGN$42));
            if (simpleValue == null) {
                return null;
            }
            return (STTextAlignType.Enum)simpleValue.getEnumValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STTextAlignType xgetAlgn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextAlignType sTTextAlignType = null;
            sTTextAlignType = (STTextAlignType)((Object)this.get_store().find_attribute_user(ALGN$42));
            return sTTextAlignType;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetAlgn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ALGN$42) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setAlgn(STTextAlignType.Enum enum_) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(ALGN$42));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(ALGN$42));
            }
            simpleValue.setEnumValue(enum_);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetAlgn(STTextAlignType sTTextAlignType) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextAlignType sTTextAlignType2 = null;
            sTTextAlignType2 = (STTextAlignType)((Object)this.get_store().find_attribute_user(ALGN$42));
            if (sTTextAlignType2 == null) {
                sTTextAlignType2 = (STTextAlignType)((Object)this.get_store().add_attribute_user(ALGN$42));
            }
            sTTextAlignType2.set(sTTextAlignType);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetAlgn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(ALGN$42);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int getDefTabSz() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(DEFTABSZ$44));
            if (simpleValue == null) {
                return 0;
            }
            return simpleValue.getIntValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STCoordinate32 xgetDefTabSz() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STCoordinate32 sTCoordinate32 = null;
            sTCoordinate32 = (STCoordinate32)((Object)this.get_store().find_attribute_user(DEFTABSZ$44));
            return sTCoordinate32;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetDefTabSz() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(DEFTABSZ$44) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setDefTabSz(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(DEFTABSZ$44));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(DEFTABSZ$44));
            }
            simpleValue.setIntValue(n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetDefTabSz(STCoordinate32 sTCoordinate32) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STCoordinate32 sTCoordinate322 = null;
            sTCoordinate322 = (STCoordinate32)((Object)this.get_store().find_attribute_user(DEFTABSZ$44));
            if (sTCoordinate322 == null) {
                sTCoordinate322 = (STCoordinate32)((Object)this.get_store().add_attribute_user(DEFTABSZ$44));
            }
            sTCoordinate322.set(sTCoordinate32);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetDefTabSz() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(DEFTABSZ$44);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean getRtl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(RTL$46));
            if (simpleValue == null) {
                return false;
            }
            return simpleValue.getBooleanValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public XmlBoolean xgetRtl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean = null;
            xmlBoolean = (XmlBoolean)((Object)this.get_store().find_attribute_user(RTL$46));
            return xmlBoolean;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetRtl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(RTL$46) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setRtl(boolean bl) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(RTL$46));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(RTL$46));
            }
            simpleValue.setBooleanValue(bl);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetRtl(XmlBoolean xmlBoolean) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean2 = null;
            xmlBoolean2 = (XmlBoolean)((Object)this.get_store().find_attribute_user(RTL$46));
            if (xmlBoolean2 == null) {
                xmlBoolean2 = (XmlBoolean)((Object)this.get_store().add_attribute_user(RTL$46));
            }
            xmlBoolean2.set(xmlBoolean);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetRtl() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(RTL$46);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean getEaLnBrk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(EALNBRK$48));
            if (simpleValue == null) {
                return false;
            }
            return simpleValue.getBooleanValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public XmlBoolean xgetEaLnBrk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean = null;
            xmlBoolean = (XmlBoolean)((Object)this.get_store().find_attribute_user(EALNBRK$48));
            return xmlBoolean;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetEaLnBrk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(EALNBRK$48) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setEaLnBrk(boolean bl) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(EALNBRK$48));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(EALNBRK$48));
            }
            simpleValue.setBooleanValue(bl);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetEaLnBrk(XmlBoolean xmlBoolean) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean2 = null;
            xmlBoolean2 = (XmlBoolean)((Object)this.get_store().find_attribute_user(EALNBRK$48));
            if (xmlBoolean2 == null) {
                xmlBoolean2 = (XmlBoolean)((Object)this.get_store().add_attribute_user(EALNBRK$48));
            }
            xmlBoolean2.set(xmlBoolean);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetEaLnBrk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(EALNBRK$48);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STTextFontAlignType.Enum getFontAlgn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(FONTALGN$50));
            if (simpleValue == null) {
                return null;
            }
            return (STTextFontAlignType.Enum)simpleValue.getEnumValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STTextFontAlignType xgetFontAlgn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextFontAlignType sTTextFontAlignType = null;
            sTTextFontAlignType = (STTextFontAlignType)this.get_store().find_attribute_user(FONTALGN$50);
            return sTTextFontAlignType;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetFontAlgn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(FONTALGN$50) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setFontAlgn(STTextFontAlignType.Enum enum_) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(FONTALGN$50));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(FONTALGN$50));
            }
            simpleValue.setEnumValue(enum_);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetFontAlgn(STTextFontAlignType sTTextFontAlignType) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STTextFontAlignType sTTextFontAlignType2 = null;
            sTTextFontAlignType2 = (STTextFontAlignType)this.get_store().find_attribute_user(FONTALGN$50);
            if (sTTextFontAlignType2 == null) {
                sTTextFontAlignType2 = (STTextFontAlignType)this.get_store().add_attribute_user(FONTALGN$50);
            }
            sTTextFontAlignType2.set((XmlObject)sTTextFontAlignType);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetFontAlgn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(FONTALGN$50);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean getLatinLnBrk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(LATINLNBRK$52));
            if (simpleValue == null) {
                return false;
            }
            return simpleValue.getBooleanValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public XmlBoolean xgetLatinLnBrk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean = null;
            xmlBoolean = (XmlBoolean)((Object)this.get_store().find_attribute_user(LATINLNBRK$52));
            return xmlBoolean;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetLatinLnBrk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(LATINLNBRK$52) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setLatinLnBrk(boolean bl) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(LATINLNBRK$52));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(LATINLNBRK$52));
            }
            simpleValue.setBooleanValue(bl);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetLatinLnBrk(XmlBoolean xmlBoolean) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean2 = null;
            xmlBoolean2 = (XmlBoolean)((Object)this.get_store().find_attribute_user(LATINLNBRK$52));
            if (xmlBoolean2 == null) {
                xmlBoolean2 = (XmlBoolean)((Object)this.get_store().add_attribute_user(LATINLNBRK$52));
            }
            xmlBoolean2.set(xmlBoolean);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetLatinLnBrk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(LATINLNBRK$52);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean getHangingPunct() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(HANGINGPUNCT$54));
            if (simpleValue == null) {
                return false;
            }
            return simpleValue.getBooleanValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public XmlBoolean xgetHangingPunct() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean = null;
            xmlBoolean = (XmlBoolean)((Object)this.get_store().find_attribute_user(HANGINGPUNCT$54));
            return xmlBoolean;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetHangingPunct() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(HANGINGPUNCT$54) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setHangingPunct(boolean bl) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(HANGINGPUNCT$54));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(HANGINGPUNCT$54));
            }
            simpleValue.setBooleanValue(bl);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetHangingPunct(XmlBoolean xmlBoolean) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean2 = null;
            xmlBoolean2 = (XmlBoolean)((Object)this.get_store().find_attribute_user(HANGINGPUNCT$54));
            if (xmlBoolean2 == null) {
                xmlBoolean2 = (XmlBoolean)((Object)this.get_store().add_attribute_user(HANGINGPUNCT$54));
            }
            xmlBoolean2.set(xmlBoolean);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetHangingPunct() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(HANGINGPUNCT$54);
        }
    }
}

