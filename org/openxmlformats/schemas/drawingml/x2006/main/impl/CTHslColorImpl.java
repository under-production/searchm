/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTAngle
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTComplementTransform
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTGammaTransform
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTGrayscaleTransform
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTInverseGammaTransform
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTInverseTransform
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveFixedAngle
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1AlphaList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1AlphaModList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1AlphaOffList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1BlueList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1BlueModList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1BlueOffList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1CompList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1GammaList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1GrayList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1GreenList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1GreenModList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1GreenOffList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1HueList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1HueModList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1HueOffList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1InvGammaList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1InvList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1LumList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1LumModList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1LumOffList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1RedList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1RedModList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1RedOffList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1SatList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1SatModList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1SatOffList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1ShadeList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl$1TintList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAngle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTComplementTransform;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFixedPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGammaTransform;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGrayscaleTransform;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHslColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTInverseGammaTransform;
import org.openxmlformats.schemas.drawingml.x2006.main.CTInverseTransform;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveFixedAngle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveFixedPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositivePercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveFixedAngle;
import org.openxmlformats.schemas.drawingml.x2006.main.impl.CTHslColorImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTHslColorImpl
extends XmlComplexContentImpl
implements CTHslColor {
    private static final QName TINT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tint");
    private static final QName SHADE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "shade");
    private static final QName COMP$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "comp");
    private static final QName INV$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "inv");
    private static final QName GRAY$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gray");
    private static final QName ALPHA$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alpha");
    private static final QName ALPHAOFF$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaOff");
    private static final QName ALPHAMOD$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "alphaMod");
    private static final QName HUE$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hue");
    private static final QName HUEOFF$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hueOff");
    private static final QName HUEMOD$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hueMod");
    private static final QName SAT$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "sat");
    private static final QName SATOFF$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "satOff");
    private static final QName SATMOD$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "satMod");
    private static final QName LUM$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lum");
    private static final QName LUMOFF$30 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lumOff");
    private static final QName LUMMOD$32 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lumMod");
    private static final QName RED$34 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "red");
    private static final QName REDOFF$36 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "redOff");
    private static final QName REDMOD$38 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "redMod");
    private static final QName GREEN$40 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "green");
    private static final QName GREENOFF$42 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "greenOff");
    private static final QName GREENMOD$44 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "greenMod");
    private static final QName BLUE$46 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blue");
    private static final QName BLUEOFF$48 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blueOff");
    private static final QName BLUEMOD$50 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blueMod");
    private static final QName GAMMA$52 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gamma");
    private static final QName INVGAMMA$54 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "invGamma");
    private static final QName HUE2$56 = new QName("", "hue");
    private static final QName SAT2$58 = new QName("", "sat");
    private static final QName LUM2$60 = new QName("", "lum");

    public CTHslColorImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPositiveFixedPercentage> getTintList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new TintList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage[] getTintArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(TINT$0, arrayList);
            CTPositiveFixedPercentage[] cTPositiveFixedPercentageArray = new CTPositiveFixedPercentage[arrayList.size()];
            arrayList.toArray(cTPositiveFixedPercentageArray);
            return cTPositiveFixedPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage getTintArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage = null;
            cTPositiveFixedPercentage = (CTPositiveFixedPercentage)((Object)this.get_store().find_element_user(TINT$0, n));
            if (cTPositiveFixedPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPositiveFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfTintArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(TINT$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTintArray(CTPositiveFixedPercentage[] cTPositiveFixedPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPositiveFixedPercentageArray, TINT$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setTintArray(int n, CTPositiveFixedPercentage cTPositiveFixedPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage2 = null;
            cTPositiveFixedPercentage2 = (CTPositiveFixedPercentage)((Object)this.get_store().find_element_user(TINT$0, n));
            if (cTPositiveFixedPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPositiveFixedPercentage2.set(cTPositiveFixedPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage insertNewTint(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage = null;
            cTPositiveFixedPercentage = (CTPositiveFixedPercentage)((Object)this.get_store().insert_element_user(TINT$0, n));
            return cTPositiveFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage addNewTint() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage = null;
            cTPositiveFixedPercentage = (CTPositiveFixedPercentage)((Object)this.get_store().add_element_user(TINT$0));
            return cTPositiveFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeTint(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(TINT$0, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPositiveFixedPercentage> getShadeList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new ShadeList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage[] getShadeArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SHADE$2, arrayList);
            CTPositiveFixedPercentage[] cTPositiveFixedPercentageArray = new CTPositiveFixedPercentage[arrayList.size()];
            arrayList.toArray(cTPositiveFixedPercentageArray);
            return cTPositiveFixedPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage getShadeArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage = null;
            cTPositiveFixedPercentage = (CTPositiveFixedPercentage)((Object)this.get_store().find_element_user(SHADE$2, n));
            if (cTPositiveFixedPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPositiveFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfShadeArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SHADE$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setShadeArray(CTPositiveFixedPercentage[] cTPositiveFixedPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPositiveFixedPercentageArray, SHADE$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setShadeArray(int n, CTPositiveFixedPercentage cTPositiveFixedPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage2 = null;
            cTPositiveFixedPercentage2 = (CTPositiveFixedPercentage)((Object)this.get_store().find_element_user(SHADE$2, n));
            if (cTPositiveFixedPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPositiveFixedPercentage2.set(cTPositiveFixedPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage insertNewShade(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage = null;
            cTPositiveFixedPercentage = (CTPositiveFixedPercentage)((Object)this.get_store().insert_element_user(SHADE$2, n));
            return cTPositiveFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage addNewShade() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage = null;
            cTPositiveFixedPercentage = (CTPositiveFixedPercentage)((Object)this.get_store().add_element_user(SHADE$2));
            return cTPositiveFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeShade(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SHADE$2, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTComplementTransform> getCompList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new CompList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTComplementTransform[] getCompArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(COMP$4, arrayList);
            CTComplementTransform[] cTComplementTransformArray = new CTComplementTransform[arrayList.size()];
            arrayList.toArray(cTComplementTransformArray);
            return cTComplementTransformArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTComplementTransform getCompArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComplementTransform cTComplementTransform = null;
            cTComplementTransform = (CTComplementTransform)this.get_store().find_element_user(COMP$4, n);
            if (cTComplementTransform == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTComplementTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfCompArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(COMP$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCompArray(CTComplementTransform[] cTComplementTransformArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTComplementTransformArray, COMP$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCompArray(int n, CTComplementTransform cTComplementTransform) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComplementTransform cTComplementTransform2 = null;
            cTComplementTransform2 = (CTComplementTransform)this.get_store().find_element_user(COMP$4, n);
            if (cTComplementTransform2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTComplementTransform2.set((XmlObject)cTComplementTransform);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTComplementTransform insertNewComp(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComplementTransform cTComplementTransform = null;
            cTComplementTransform = (CTComplementTransform)this.get_store().insert_element_user(COMP$4, n);
            return cTComplementTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTComplementTransform addNewComp() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComplementTransform cTComplementTransform = null;
            cTComplementTransform = (CTComplementTransform)this.get_store().add_element_user(COMP$4);
            return cTComplementTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeComp(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(COMP$4, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTInverseTransform> getInvList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new InvList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTInverseTransform[] getInvArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(INV$6, arrayList);
            CTInverseTransform[] cTInverseTransformArray = new CTInverseTransform[arrayList.size()];
            arrayList.toArray(cTInverseTransformArray);
            return cTInverseTransformArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTInverseTransform getInvArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTInverseTransform cTInverseTransform = null;
            cTInverseTransform = (CTInverseTransform)this.get_store().find_element_user(INV$6, n);
            if (cTInverseTransform == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTInverseTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfInvArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(INV$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setInvArray(CTInverseTransform[] cTInverseTransformArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTInverseTransformArray, INV$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setInvArray(int n, CTInverseTransform cTInverseTransform) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTInverseTransform cTInverseTransform2 = null;
            cTInverseTransform2 = (CTInverseTransform)this.get_store().find_element_user(INV$6, n);
            if (cTInverseTransform2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTInverseTransform2.set((XmlObject)cTInverseTransform);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTInverseTransform insertNewInv(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTInverseTransform cTInverseTransform = null;
            cTInverseTransform = (CTInverseTransform)this.get_store().insert_element_user(INV$6, n);
            return cTInverseTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTInverseTransform addNewInv() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTInverseTransform cTInverseTransform = null;
            cTInverseTransform = (CTInverseTransform)this.get_store().add_element_user(INV$6);
            return cTInverseTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeInv(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(INV$6, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTGrayscaleTransform> getGrayList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new GrayList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGrayscaleTransform[] getGrayArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(GRAY$8, arrayList);
            CTGrayscaleTransform[] cTGrayscaleTransformArray = new CTGrayscaleTransform[arrayList.size()];
            arrayList.toArray(cTGrayscaleTransformArray);
            return cTGrayscaleTransformArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGrayscaleTransform getGrayArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGrayscaleTransform cTGrayscaleTransform = null;
            cTGrayscaleTransform = (CTGrayscaleTransform)this.get_store().find_element_user(GRAY$8, n);
            if (cTGrayscaleTransform == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTGrayscaleTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfGrayArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GRAY$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGrayArray(CTGrayscaleTransform[] cTGrayscaleTransformArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTGrayscaleTransformArray, GRAY$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGrayArray(int n, CTGrayscaleTransform cTGrayscaleTransform) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGrayscaleTransform cTGrayscaleTransform2 = null;
            cTGrayscaleTransform2 = (CTGrayscaleTransform)this.get_store().find_element_user(GRAY$8, n);
            if (cTGrayscaleTransform2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTGrayscaleTransform2.set((XmlObject)cTGrayscaleTransform);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGrayscaleTransform insertNewGray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGrayscaleTransform cTGrayscaleTransform = null;
            cTGrayscaleTransform = (CTGrayscaleTransform)this.get_store().insert_element_user(GRAY$8, n);
            return cTGrayscaleTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGrayscaleTransform addNewGray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGrayscaleTransform cTGrayscaleTransform = null;
            cTGrayscaleTransform = (CTGrayscaleTransform)this.get_store().add_element_user(GRAY$8);
            return cTGrayscaleTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeGray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GRAY$8, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPositiveFixedPercentage> getAlphaList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new AlphaList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage[] getAlphaArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(ALPHA$10, arrayList);
            CTPositiveFixedPercentage[] cTPositiveFixedPercentageArray = new CTPositiveFixedPercentage[arrayList.size()];
            arrayList.toArray(cTPositiveFixedPercentageArray);
            return cTPositiveFixedPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage getAlphaArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage = null;
            cTPositiveFixedPercentage = (CTPositiveFixedPercentage)((Object)this.get_store().find_element_user(ALPHA$10, n));
            if (cTPositiveFixedPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPositiveFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfAlphaArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ALPHA$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAlphaArray(CTPositiveFixedPercentage[] cTPositiveFixedPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPositiveFixedPercentageArray, ALPHA$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAlphaArray(int n, CTPositiveFixedPercentage cTPositiveFixedPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage2 = null;
            cTPositiveFixedPercentage2 = (CTPositiveFixedPercentage)((Object)this.get_store().find_element_user(ALPHA$10, n));
            if (cTPositiveFixedPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPositiveFixedPercentage2.set(cTPositiveFixedPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage insertNewAlpha(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage = null;
            cTPositiveFixedPercentage = (CTPositiveFixedPercentage)((Object)this.get_store().insert_element_user(ALPHA$10, n));
            return cTPositiveFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedPercentage addNewAlpha() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedPercentage cTPositiveFixedPercentage = null;
            cTPositiveFixedPercentage = (CTPositiveFixedPercentage)((Object)this.get_store().add_element_user(ALPHA$10));
            return cTPositiveFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeAlpha(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ALPHA$10, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTFixedPercentage> getAlphaOffList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new AlphaOffList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFixedPercentage[] getAlphaOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(ALPHAOFF$12, arrayList);
            CTFixedPercentage[] cTFixedPercentageArray = new CTFixedPercentage[arrayList.size()];
            arrayList.toArray(cTFixedPercentageArray);
            return cTFixedPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFixedPercentage getAlphaOffArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFixedPercentage cTFixedPercentage = null;
            cTFixedPercentage = (CTFixedPercentage)((Object)this.get_store().find_element_user(ALPHAOFF$12, n));
            if (cTFixedPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfAlphaOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ALPHAOFF$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAlphaOffArray(CTFixedPercentage[] cTFixedPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTFixedPercentageArray, ALPHAOFF$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAlphaOffArray(int n, CTFixedPercentage cTFixedPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFixedPercentage cTFixedPercentage2 = null;
            cTFixedPercentage2 = (CTFixedPercentage)((Object)this.get_store().find_element_user(ALPHAOFF$12, n));
            if (cTFixedPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTFixedPercentage2.set(cTFixedPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFixedPercentage insertNewAlphaOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFixedPercentage cTFixedPercentage = null;
            cTFixedPercentage = (CTFixedPercentage)((Object)this.get_store().insert_element_user(ALPHAOFF$12, n));
            return cTFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFixedPercentage addNewAlphaOff() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFixedPercentage cTFixedPercentage = null;
            cTFixedPercentage = (CTFixedPercentage)((Object)this.get_store().add_element_user(ALPHAOFF$12));
            return cTFixedPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeAlphaOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ALPHAOFF$12, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPositivePercentage> getAlphaModList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new AlphaModList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositivePercentage[] getAlphaModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(ALPHAMOD$14, arrayList);
            CTPositivePercentage[] cTPositivePercentageArray = new CTPositivePercentage[arrayList.size()];
            arrayList.toArray(cTPositivePercentageArray);
            return cTPositivePercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositivePercentage getAlphaModArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositivePercentage cTPositivePercentage = null;
            cTPositivePercentage = (CTPositivePercentage)((Object)this.get_store().find_element_user(ALPHAMOD$14, n));
            if (cTPositivePercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPositivePercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfAlphaModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ALPHAMOD$14);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAlphaModArray(CTPositivePercentage[] cTPositivePercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPositivePercentageArray, ALPHAMOD$14);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setAlphaModArray(int n, CTPositivePercentage cTPositivePercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositivePercentage cTPositivePercentage2 = null;
            cTPositivePercentage2 = (CTPositivePercentage)((Object)this.get_store().find_element_user(ALPHAMOD$14, n));
            if (cTPositivePercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPositivePercentage2.set(cTPositivePercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositivePercentage insertNewAlphaMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositivePercentage cTPositivePercentage = null;
            cTPositivePercentage = (CTPositivePercentage)((Object)this.get_store().insert_element_user(ALPHAMOD$14, n));
            return cTPositivePercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositivePercentage addNewAlphaMod() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositivePercentage cTPositivePercentage = null;
            cTPositivePercentage = (CTPositivePercentage)((Object)this.get_store().add_element_user(ALPHAMOD$14));
            return cTPositivePercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeAlphaMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ALPHAMOD$14, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPositiveFixedAngle> getHueList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new HueList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedAngle[] getHueArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(HUE$16, arrayList);
            CTPositiveFixedAngle[] cTPositiveFixedAngleArray = new CTPositiveFixedAngle[arrayList.size()];
            arrayList.toArray(cTPositiveFixedAngleArray);
            return cTPositiveFixedAngleArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedAngle getHueArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedAngle cTPositiveFixedAngle = null;
            cTPositiveFixedAngle = (CTPositiveFixedAngle)this.get_store().find_element_user(HUE$16, n);
            if (cTPositiveFixedAngle == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPositiveFixedAngle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfHueArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(HUE$16);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setHueArray(CTPositiveFixedAngle[] cTPositiveFixedAngleArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTPositiveFixedAngleArray, HUE$16);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setHueArray(int n, CTPositiveFixedAngle cTPositiveFixedAngle) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedAngle cTPositiveFixedAngle2 = null;
            cTPositiveFixedAngle2 = (CTPositiveFixedAngle)this.get_store().find_element_user(HUE$16, n);
            if (cTPositiveFixedAngle2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPositiveFixedAngle2.set((XmlObject)cTPositiveFixedAngle);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedAngle insertNewHue(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedAngle cTPositiveFixedAngle = null;
            cTPositiveFixedAngle = (CTPositiveFixedAngle)this.get_store().insert_element_user(HUE$16, n);
            return cTPositiveFixedAngle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositiveFixedAngle addNewHue() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositiveFixedAngle cTPositiveFixedAngle = null;
            cTPositiveFixedAngle = (CTPositiveFixedAngle)this.get_store().add_element_user(HUE$16);
            return cTPositiveFixedAngle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeHue(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(HUE$16, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTAngle> getHueOffList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new HueOffList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAngle[] getHueOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(HUEOFF$18, arrayList);
            CTAngle[] cTAngleArray = new CTAngle[arrayList.size()];
            arrayList.toArray(cTAngleArray);
            return cTAngleArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAngle getHueOffArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAngle cTAngle = null;
            cTAngle = (CTAngle)this.get_store().find_element_user(HUEOFF$18, n);
            if (cTAngle == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTAngle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfHueOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(HUEOFF$18);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setHueOffArray(CTAngle[] cTAngleArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTAngleArray, HUEOFF$18);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setHueOffArray(int n, CTAngle cTAngle) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAngle cTAngle2 = null;
            cTAngle2 = (CTAngle)this.get_store().find_element_user(HUEOFF$18, n);
            if (cTAngle2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTAngle2.set((XmlObject)cTAngle);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAngle insertNewHueOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAngle cTAngle = null;
            cTAngle = (CTAngle)this.get_store().insert_element_user(HUEOFF$18, n);
            return cTAngle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTAngle addNewHueOff() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTAngle cTAngle = null;
            cTAngle = (CTAngle)this.get_store().add_element_user(HUEOFF$18);
            return cTAngle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeHueOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(HUEOFF$18, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPositivePercentage> getHueModList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new HueModList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositivePercentage[] getHueModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(HUEMOD$20, arrayList);
            CTPositivePercentage[] cTPositivePercentageArray = new CTPositivePercentage[arrayList.size()];
            arrayList.toArray(cTPositivePercentageArray);
            return cTPositivePercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositivePercentage getHueModArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositivePercentage cTPositivePercentage = null;
            cTPositivePercentage = (CTPositivePercentage)((Object)this.get_store().find_element_user(HUEMOD$20, n));
            if (cTPositivePercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPositivePercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfHueModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(HUEMOD$20);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setHueModArray(CTPositivePercentage[] cTPositivePercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPositivePercentageArray, HUEMOD$20);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setHueModArray(int n, CTPositivePercentage cTPositivePercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositivePercentage cTPositivePercentage2 = null;
            cTPositivePercentage2 = (CTPositivePercentage)((Object)this.get_store().find_element_user(HUEMOD$20, n));
            if (cTPositivePercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPositivePercentage2.set(cTPositivePercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositivePercentage insertNewHueMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositivePercentage cTPositivePercentage = null;
            cTPositivePercentage = (CTPositivePercentage)((Object)this.get_store().insert_element_user(HUEMOD$20, n));
            return cTPositivePercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPositivePercentage addNewHueMod() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPositivePercentage cTPositivePercentage = null;
            cTPositivePercentage = (CTPositivePercentage)((Object)this.get_store().add_element_user(HUEMOD$20));
            return cTPositivePercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeHueMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(HUEMOD$20, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getSatList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new SatList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getSatArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SAT$22, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getSatArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(SAT$22, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfSatArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SAT$22);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSatArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, SAT$22);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSatArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(SAT$22, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewSat(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(SAT$22, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewSat() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(SAT$22));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeSat(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SAT$22, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getSatOffList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new SatOffList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getSatOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SATOFF$24, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getSatOffArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(SATOFF$24, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfSatOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SATOFF$24);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSatOffArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, SATOFF$24);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSatOffArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(SATOFF$24, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewSatOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(SATOFF$24, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewSatOff() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(SATOFF$24));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeSatOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SATOFF$24, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getSatModList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new SatModList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getSatModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SATMOD$26, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getSatModArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(SATMOD$26, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfSatModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SATMOD$26);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSatModArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, SATMOD$26);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSatModArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(SATMOD$26, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewSatMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(SATMOD$26, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewSatMod() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(SATMOD$26));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeSatMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SATMOD$26, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getLumList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new LumList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getLumArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(LUM$28, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getLumArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(LUM$28, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfLumArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(LUM$28);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLumArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, LUM$28);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLumArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(LUM$28, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewLum(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(LUM$28, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewLum() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(LUM$28));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeLum(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(LUM$28, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getLumOffList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new LumOffList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getLumOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(LUMOFF$30, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getLumOffArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(LUMOFF$30, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfLumOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(LUMOFF$30);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLumOffArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, LUMOFF$30);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLumOffArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(LUMOFF$30, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewLumOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(LUMOFF$30, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewLumOff() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(LUMOFF$30));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeLumOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(LUMOFF$30, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getLumModList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new LumModList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getLumModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(LUMMOD$32, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getLumModArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(LUMMOD$32, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfLumModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(LUMMOD$32);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLumModArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, LUMMOD$32);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLumModArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(LUMMOD$32, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewLumMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(LUMMOD$32, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewLumMod() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(LUMMOD$32));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeLumMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(LUMMOD$32, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getRedList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new RedList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getRedArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(RED$34, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getRedArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(RED$34, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfRedArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(RED$34);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRedArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, RED$34);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRedArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(RED$34, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewRed(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(RED$34, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewRed() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(RED$34));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeRed(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(RED$34, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getRedOffList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new RedOffList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getRedOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(REDOFF$36, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getRedOffArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(REDOFF$36, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfRedOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(REDOFF$36);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRedOffArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, REDOFF$36);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRedOffArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(REDOFF$36, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewRedOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(REDOFF$36, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewRedOff() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(REDOFF$36));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeRedOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(REDOFF$36, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getRedModList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new RedModList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getRedModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(REDMOD$38, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getRedModArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(REDMOD$38, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfRedModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(REDMOD$38);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRedModArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, REDMOD$38);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setRedModArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(REDMOD$38, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewRedMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(REDMOD$38, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewRedMod() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(REDMOD$38));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeRedMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(REDMOD$38, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getGreenList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new GreenList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getGreenArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(GREEN$40, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getGreenArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(GREEN$40, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfGreenArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GREEN$40);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGreenArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, GREEN$40);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGreenArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(GREEN$40, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewGreen(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(GREEN$40, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewGreen() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(GREEN$40));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeGreen(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GREEN$40, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getGreenOffList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new GreenOffList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getGreenOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(GREENOFF$42, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getGreenOffArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(GREENOFF$42, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfGreenOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GREENOFF$42);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGreenOffArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, GREENOFF$42);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGreenOffArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(GREENOFF$42, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewGreenOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(GREENOFF$42, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewGreenOff() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(GREENOFF$42));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeGreenOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GREENOFF$42, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getGreenModList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new GreenModList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getGreenModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(GREENMOD$44, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getGreenModArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(GREENMOD$44, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfGreenModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GREENMOD$44);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGreenModArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, GREENMOD$44);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGreenModArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(GREENMOD$44, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewGreenMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(GREENMOD$44, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewGreenMod() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(GREENMOD$44));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeGreenMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GREENMOD$44, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getBlueList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new BlueList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getBlueArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(BLUE$46, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getBlueArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(BLUE$46, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfBlueArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BLUE$46);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBlueArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, BLUE$46);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBlueArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(BLUE$46, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewBlue(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(BLUE$46, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewBlue() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(BLUE$46));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeBlue(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BLUE$46, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getBlueOffList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new BlueOffList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getBlueOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(BLUEOFF$48, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getBlueOffArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(BLUEOFF$48, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfBlueOffArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BLUEOFF$48);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBlueOffArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, BLUEOFF$48);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBlueOffArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(BLUEOFF$48, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewBlueOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(BLUEOFF$48, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewBlueOff() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(BLUEOFF$48));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeBlueOff(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BLUEOFF$48, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPercentage> getBlueModList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new BlueModList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage[] getBlueModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(BLUEMOD$50, arrayList);
            CTPercentage[] cTPercentageArray = new CTPercentage[arrayList.size()];
            arrayList.toArray(cTPercentageArray);
            return cTPercentageArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage getBlueModArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().find_element_user(BLUEMOD$50, n));
            if (cTPercentage == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfBlueModArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(BLUEMOD$50);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBlueModArray(CTPercentage[] cTPercentageArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPercentageArray, BLUEMOD$50);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBlueModArray(int n, CTPercentage cTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage2 = null;
            cTPercentage2 = (CTPercentage)((Object)this.get_store().find_element_user(BLUEMOD$50, n));
            if (cTPercentage2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPercentage2.set(cTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage insertNewBlueMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().insert_element_user(BLUEMOD$50, n));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPercentage addNewBlueMod() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPercentage cTPercentage = null;
            cTPercentage = (CTPercentage)((Object)this.get_store().add_element_user(BLUEMOD$50));
            return cTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeBlueMod(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(BLUEMOD$50, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTGammaTransform> getGammaList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new GammaList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGammaTransform[] getGammaArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(GAMMA$52, arrayList);
            CTGammaTransform[] cTGammaTransformArray = new CTGammaTransform[arrayList.size()];
            arrayList.toArray(cTGammaTransformArray);
            return cTGammaTransformArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGammaTransform getGammaArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGammaTransform cTGammaTransform = null;
            cTGammaTransform = (CTGammaTransform)this.get_store().find_element_user(GAMMA$52, n);
            if (cTGammaTransform == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTGammaTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfGammaArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(GAMMA$52);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGammaArray(CTGammaTransform[] cTGammaTransformArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTGammaTransformArray, GAMMA$52);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setGammaArray(int n, CTGammaTransform cTGammaTransform) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGammaTransform cTGammaTransform2 = null;
            cTGammaTransform2 = (CTGammaTransform)this.get_store().find_element_user(GAMMA$52, n);
            if (cTGammaTransform2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTGammaTransform2.set((XmlObject)cTGammaTransform);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGammaTransform insertNewGamma(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGammaTransform cTGammaTransform = null;
            cTGammaTransform = (CTGammaTransform)this.get_store().insert_element_user(GAMMA$52, n);
            return cTGammaTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTGammaTransform addNewGamma() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTGammaTransform cTGammaTransform = null;
            cTGammaTransform = (CTGammaTransform)this.get_store().add_element_user(GAMMA$52);
            return cTGammaTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeGamma(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(GAMMA$52, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTInverseGammaTransform> getInvGammaList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new InvGammaList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTInverseGammaTransform[] getInvGammaArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(INVGAMMA$54, arrayList);
            CTInverseGammaTransform[] cTInverseGammaTransformArray = new CTInverseGammaTransform[arrayList.size()];
            arrayList.toArray(cTInverseGammaTransformArray);
            return cTInverseGammaTransformArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTInverseGammaTransform getInvGammaArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTInverseGammaTransform cTInverseGammaTransform = null;
            cTInverseGammaTransform = (CTInverseGammaTransform)this.get_store().find_element_user(INVGAMMA$54, n);
            if (cTInverseGammaTransform == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTInverseGammaTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfInvGammaArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(INVGAMMA$54);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setInvGammaArray(CTInverseGammaTransform[] cTInverseGammaTransformArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper((XmlObject[])cTInverseGammaTransformArray, INVGAMMA$54);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setInvGammaArray(int n, CTInverseGammaTransform cTInverseGammaTransform) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTInverseGammaTransform cTInverseGammaTransform2 = null;
            cTInverseGammaTransform2 = (CTInverseGammaTransform)this.get_store().find_element_user(INVGAMMA$54, n);
            if (cTInverseGammaTransform2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTInverseGammaTransform2.set((XmlObject)cTInverseGammaTransform);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTInverseGammaTransform insertNewInvGamma(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTInverseGammaTransform cTInverseGammaTransform = null;
            cTInverseGammaTransform = (CTInverseGammaTransform)this.get_store().insert_element_user(INVGAMMA$54, n);
            return cTInverseGammaTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTInverseGammaTransform addNewInvGamma() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTInverseGammaTransform cTInverseGammaTransform = null;
            cTInverseGammaTransform = (CTInverseGammaTransform)this.get_store().add_element_user(INVGAMMA$54);
            return cTInverseGammaTransform;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeInvGamma(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(INVGAMMA$54, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int getHue2() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(HUE2$56));
            if (simpleValue == null) {
                return 0;
            }
            return simpleValue.getIntValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public STPositiveFixedAngle xgetHue2() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPositiveFixedAngle sTPositiveFixedAngle = null;
            sTPositiveFixedAngle = (STPositiveFixedAngle)((Object)this.get_store().find_attribute_user(HUE2$56));
            return sTPositiveFixedAngle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setHue2(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(HUE2$56));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(HUE2$56));
            }
            simpleValue.setIntValue(n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void xsetHue2(STPositiveFixedAngle sTPositiveFixedAngle) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPositiveFixedAngle sTPositiveFixedAngle2 = null;
            sTPositiveFixedAngle2 = (STPositiveFixedAngle)((Object)this.get_store().find_attribute_user(HUE2$56));
            if (sTPositiveFixedAngle2 == null) {
                sTPositiveFixedAngle2 = (STPositiveFixedAngle)((Object)this.get_store().add_attribute_user(HUE2$56));
            }
            sTPositiveFixedAngle2.set(sTPositiveFixedAngle);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int getSat2() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(SAT2$58));
            if (simpleValue == null) {
                return 0;
            }
            return simpleValue.getIntValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public STPercentage xgetSat2() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPercentage sTPercentage = null;
            sTPercentage = (STPercentage)((Object)this.get_store().find_attribute_user(SAT2$58));
            return sTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSat2(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(SAT2$58));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(SAT2$58));
            }
            simpleValue.setIntValue(n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void xsetSat2(STPercentage sTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPercentage sTPercentage2 = null;
            sTPercentage2 = (STPercentage)((Object)this.get_store().find_attribute_user(SAT2$58));
            if (sTPercentage2 == null) {
                sTPercentage2 = (STPercentage)((Object)this.get_store().add_attribute_user(SAT2$58));
            }
            sTPercentage2.set(sTPercentage);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int getLum2() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(LUM2$60));
            if (simpleValue == null) {
                return 0;
            }
            return simpleValue.getIntValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public STPercentage xgetLum2() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPercentage sTPercentage = null;
            sTPercentage = (STPercentage)((Object)this.get_store().find_attribute_user(LUM2$60));
            return sTPercentage;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLum2(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(LUM2$60));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(LUM2$60));
            }
            simpleValue.setIntValue(n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void xsetLum2(STPercentage sTPercentage) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPercentage sTPercentage2 = null;
            sTPercentage2 = (STPercentage)((Object)this.get_store().find_attribute_user(LUM2$60));
            if (sTPercentage2 == null) {
                sTPercentage2 = (STPercentage)((Object)this.get_store().add_attribute_user(LUM2$60));
            }
            sTPercentage2.set(sTPercentage);
        }
    }
}

