/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTPath2DImpl$1ArcToList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTPath2DImpl$1CloseList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTPath2DImpl$1CubicBezToList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTPath2DImpl$1LnToList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTPath2DImpl$1MoveToList
 *  org.openxmlformats.schemas.drawingml.x2006.main.impl.CTPath2DImpl$1QuadBezToList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2D;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DArcTo;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DClose;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DCubicBezierTo;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DLineTo;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DMoveTo;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DQuadBezierTo;
import org.openxmlformats.schemas.drawingml.x2006.main.STPathFillMode;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveCoordinate;
import org.openxmlformats.schemas.drawingml.x2006.main.impl.CTPath2DImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTPath2DImpl
extends XmlComplexContentImpl
implements CTPath2D {
    private static final QName CLOSE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "close");
    private static final QName MOVETO$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "moveTo");
    private static final QName LNTO$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnTo");
    private static final QName ARCTO$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "arcTo");
    private static final QName QUADBEZTO$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "quadBezTo");
    private static final QName CUBICBEZTO$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cubicBezTo");
    private static final QName W$12 = new QName("", "w");
    private static final QName H$14 = new QName("", "h");
    private static final QName FILL$16 = new QName("", "fill");
    private static final QName STROKE$18 = new QName("", "stroke");
    private static final QName EXTRUSIONOK$20 = new QName("", "extrusionOk");

    public CTPath2DImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPath2DClose> getCloseList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new CloseList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DClose[] getCloseArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(CLOSE$0, arrayList);
            CTPath2DClose[] cTPath2DCloseArray = new CTPath2DClose[arrayList.size()];
            arrayList.toArray(cTPath2DCloseArray);
            return cTPath2DCloseArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DClose getCloseArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DClose cTPath2DClose = null;
            cTPath2DClose = (CTPath2DClose)((Object)this.get_store().find_element_user(CLOSE$0, n));
            if (cTPath2DClose == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPath2DClose;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfCloseArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CLOSE$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCloseArray(CTPath2DClose[] cTPath2DCloseArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPath2DCloseArray, CLOSE$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCloseArray(int n, CTPath2DClose cTPath2DClose) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DClose cTPath2DClose2 = null;
            cTPath2DClose2 = (CTPath2DClose)((Object)this.get_store().find_element_user(CLOSE$0, n));
            if (cTPath2DClose2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPath2DClose2.set(cTPath2DClose);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DClose insertNewClose(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DClose cTPath2DClose = null;
            cTPath2DClose = (CTPath2DClose)((Object)this.get_store().insert_element_user(CLOSE$0, n));
            return cTPath2DClose;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DClose addNewClose() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DClose cTPath2DClose = null;
            cTPath2DClose = (CTPath2DClose)((Object)this.get_store().add_element_user(CLOSE$0));
            return cTPath2DClose;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeClose(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CLOSE$0, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPath2DMoveTo> getMoveToList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new MoveToList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DMoveTo[] getMoveToArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(MOVETO$2, arrayList);
            CTPath2DMoveTo[] cTPath2DMoveToArray = new CTPath2DMoveTo[arrayList.size()];
            arrayList.toArray(cTPath2DMoveToArray);
            return cTPath2DMoveToArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DMoveTo getMoveToArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DMoveTo cTPath2DMoveTo = null;
            cTPath2DMoveTo = (CTPath2DMoveTo)((Object)this.get_store().find_element_user(MOVETO$2, n));
            if (cTPath2DMoveTo == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPath2DMoveTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfMoveToArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(MOVETO$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setMoveToArray(CTPath2DMoveTo[] cTPath2DMoveToArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPath2DMoveToArray, MOVETO$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setMoveToArray(int n, CTPath2DMoveTo cTPath2DMoveTo) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DMoveTo cTPath2DMoveTo2 = null;
            cTPath2DMoveTo2 = (CTPath2DMoveTo)((Object)this.get_store().find_element_user(MOVETO$2, n));
            if (cTPath2DMoveTo2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPath2DMoveTo2.set(cTPath2DMoveTo);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DMoveTo insertNewMoveTo(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DMoveTo cTPath2DMoveTo = null;
            cTPath2DMoveTo = (CTPath2DMoveTo)((Object)this.get_store().insert_element_user(MOVETO$2, n));
            return cTPath2DMoveTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DMoveTo addNewMoveTo() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DMoveTo cTPath2DMoveTo = null;
            cTPath2DMoveTo = (CTPath2DMoveTo)((Object)this.get_store().add_element_user(MOVETO$2));
            return cTPath2DMoveTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeMoveTo(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(MOVETO$2, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPath2DLineTo> getLnToList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new LnToList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DLineTo[] getLnToArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(LNTO$4, arrayList);
            CTPath2DLineTo[] cTPath2DLineToArray = new CTPath2DLineTo[arrayList.size()];
            arrayList.toArray(cTPath2DLineToArray);
            return cTPath2DLineToArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DLineTo getLnToArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DLineTo cTPath2DLineTo = null;
            cTPath2DLineTo = (CTPath2DLineTo)((Object)this.get_store().find_element_user(LNTO$4, n));
            if (cTPath2DLineTo == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPath2DLineTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfLnToArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(LNTO$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLnToArray(CTPath2DLineTo[] cTPath2DLineToArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPath2DLineToArray, LNTO$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setLnToArray(int n, CTPath2DLineTo cTPath2DLineTo) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DLineTo cTPath2DLineTo2 = null;
            cTPath2DLineTo2 = (CTPath2DLineTo)((Object)this.get_store().find_element_user(LNTO$4, n));
            if (cTPath2DLineTo2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPath2DLineTo2.set(cTPath2DLineTo);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DLineTo insertNewLnTo(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DLineTo cTPath2DLineTo = null;
            cTPath2DLineTo = (CTPath2DLineTo)((Object)this.get_store().insert_element_user(LNTO$4, n));
            return cTPath2DLineTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DLineTo addNewLnTo() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DLineTo cTPath2DLineTo = null;
            cTPath2DLineTo = (CTPath2DLineTo)((Object)this.get_store().add_element_user(LNTO$4));
            return cTPath2DLineTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeLnTo(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(LNTO$4, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPath2DArcTo> getArcToList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new ArcToList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DArcTo[] getArcToArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(ARCTO$6, arrayList);
            CTPath2DArcTo[] cTPath2DArcToArray = new CTPath2DArcTo[arrayList.size()];
            arrayList.toArray(cTPath2DArcToArray);
            return cTPath2DArcToArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DArcTo getArcToArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DArcTo cTPath2DArcTo = null;
            cTPath2DArcTo = (CTPath2DArcTo)((Object)this.get_store().find_element_user(ARCTO$6, n));
            if (cTPath2DArcTo == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPath2DArcTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfArcToArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ARCTO$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setArcToArray(CTPath2DArcTo[] cTPath2DArcToArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPath2DArcToArray, ARCTO$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setArcToArray(int n, CTPath2DArcTo cTPath2DArcTo) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DArcTo cTPath2DArcTo2 = null;
            cTPath2DArcTo2 = (CTPath2DArcTo)((Object)this.get_store().find_element_user(ARCTO$6, n));
            if (cTPath2DArcTo2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPath2DArcTo2.set(cTPath2DArcTo);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DArcTo insertNewArcTo(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DArcTo cTPath2DArcTo = null;
            cTPath2DArcTo = (CTPath2DArcTo)((Object)this.get_store().insert_element_user(ARCTO$6, n));
            return cTPath2DArcTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DArcTo addNewArcTo() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DArcTo cTPath2DArcTo = null;
            cTPath2DArcTo = (CTPath2DArcTo)((Object)this.get_store().add_element_user(ARCTO$6));
            return cTPath2DArcTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeArcTo(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ARCTO$6, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPath2DQuadBezierTo> getQuadBezToList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new QuadBezToList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DQuadBezierTo[] getQuadBezToArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(QUADBEZTO$8, arrayList);
            CTPath2DQuadBezierTo[] cTPath2DQuadBezierToArray = new CTPath2DQuadBezierTo[arrayList.size()];
            arrayList.toArray(cTPath2DQuadBezierToArray);
            return cTPath2DQuadBezierToArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DQuadBezierTo getQuadBezToArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DQuadBezierTo cTPath2DQuadBezierTo = null;
            cTPath2DQuadBezierTo = (CTPath2DQuadBezierTo)((Object)this.get_store().find_element_user(QUADBEZTO$8, n));
            if (cTPath2DQuadBezierTo == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPath2DQuadBezierTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfQuadBezToArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(QUADBEZTO$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setQuadBezToArray(CTPath2DQuadBezierTo[] cTPath2DQuadBezierToArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPath2DQuadBezierToArray, QUADBEZTO$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setQuadBezToArray(int n, CTPath2DQuadBezierTo cTPath2DQuadBezierTo) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DQuadBezierTo cTPath2DQuadBezierTo2 = null;
            cTPath2DQuadBezierTo2 = (CTPath2DQuadBezierTo)((Object)this.get_store().find_element_user(QUADBEZTO$8, n));
            if (cTPath2DQuadBezierTo2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPath2DQuadBezierTo2.set(cTPath2DQuadBezierTo);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DQuadBezierTo insertNewQuadBezTo(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DQuadBezierTo cTPath2DQuadBezierTo = null;
            cTPath2DQuadBezierTo = (CTPath2DQuadBezierTo)((Object)this.get_store().insert_element_user(QUADBEZTO$8, n));
            return cTPath2DQuadBezierTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DQuadBezierTo addNewQuadBezTo() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DQuadBezierTo cTPath2DQuadBezierTo = null;
            cTPath2DQuadBezierTo = (CTPath2DQuadBezierTo)((Object)this.get_store().add_element_user(QUADBEZTO$8));
            return cTPath2DQuadBezierTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeQuadBezTo(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(QUADBEZTO$8, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTPath2DCubicBezierTo> getCubicBezToList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new CubicBezToList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DCubicBezierTo[] getCubicBezToArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(CUBICBEZTO$10, arrayList);
            CTPath2DCubicBezierTo[] cTPath2DCubicBezierToArray = new CTPath2DCubicBezierTo[arrayList.size()];
            arrayList.toArray(cTPath2DCubicBezierToArray);
            return cTPath2DCubicBezierToArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DCubicBezierTo getCubicBezToArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DCubicBezierTo cTPath2DCubicBezierTo = null;
            cTPath2DCubicBezierTo = (CTPath2DCubicBezierTo)((Object)this.get_store().find_element_user(CUBICBEZTO$10, n));
            if (cTPath2DCubicBezierTo == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTPath2DCubicBezierTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfCubicBezToArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CUBICBEZTO$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCubicBezToArray(CTPath2DCubicBezierTo[] cTPath2DCubicBezierToArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTPath2DCubicBezierToArray, CUBICBEZTO$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCubicBezToArray(int n, CTPath2DCubicBezierTo cTPath2DCubicBezierTo) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DCubicBezierTo cTPath2DCubicBezierTo2 = null;
            cTPath2DCubicBezierTo2 = (CTPath2DCubicBezierTo)((Object)this.get_store().find_element_user(CUBICBEZTO$10, n));
            if (cTPath2DCubicBezierTo2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTPath2DCubicBezierTo2.set(cTPath2DCubicBezierTo);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DCubicBezierTo insertNewCubicBezTo(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DCubicBezierTo cTPath2DCubicBezierTo = null;
            cTPath2DCubicBezierTo = (CTPath2DCubicBezierTo)((Object)this.get_store().insert_element_user(CUBICBEZTO$10, n));
            return cTPath2DCubicBezierTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTPath2DCubicBezierTo addNewCubicBezTo() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTPath2DCubicBezierTo cTPath2DCubicBezierTo = null;
            cTPath2DCubicBezierTo = (CTPath2DCubicBezierTo)((Object)this.get_store().add_element_user(CUBICBEZTO$10));
            return cTPath2DCubicBezierTo;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeCubicBezTo(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CUBICBEZTO$10, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public long getW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(W$12));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_default_attribute_value(W$12));
            }
            if (simpleValue == null) {
                return 0L;
            }
            return simpleValue.getLongValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public STPositiveCoordinate xgetW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPositiveCoordinate sTPositiveCoordinate = null;
            sTPositiveCoordinate = (STPositiveCoordinate)((Object)this.get_store().find_attribute_user(W$12));
            if (sTPositiveCoordinate == null) {
                sTPositiveCoordinate = (STPositiveCoordinate)this.get_default_attribute_value(W$12);
            }
            return sTPositiveCoordinate;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(W$12) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setW(long l) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(W$12));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(W$12));
            }
            simpleValue.setLongValue(l);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void xsetW(STPositiveCoordinate sTPositiveCoordinate) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPositiveCoordinate sTPositiveCoordinate2 = null;
            sTPositiveCoordinate2 = (STPositiveCoordinate)((Object)this.get_store().find_attribute_user(W$12));
            if (sTPositiveCoordinate2 == null) {
                sTPositiveCoordinate2 = (STPositiveCoordinate)((Object)this.get_store().add_attribute_user(W$12));
            }
            sTPositiveCoordinate2.set(sTPositiveCoordinate);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetW() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(W$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public long getH() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(H$14));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_default_attribute_value(H$14));
            }
            if (simpleValue == null) {
                return 0L;
            }
            return simpleValue.getLongValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public STPositiveCoordinate xgetH() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPositiveCoordinate sTPositiveCoordinate = null;
            sTPositiveCoordinate = (STPositiveCoordinate)((Object)this.get_store().find_attribute_user(H$14));
            if (sTPositiveCoordinate == null) {
                sTPositiveCoordinate = (STPositiveCoordinate)this.get_default_attribute_value(H$14);
            }
            return sTPositiveCoordinate;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetH() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(H$14) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setH(long l) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(H$14));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(H$14));
            }
            simpleValue.setLongValue(l);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void xsetH(STPositiveCoordinate sTPositiveCoordinate) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPositiveCoordinate sTPositiveCoordinate2 = null;
            sTPositiveCoordinate2 = (STPositiveCoordinate)((Object)this.get_store().find_attribute_user(H$14));
            if (sTPositiveCoordinate2 == null) {
                sTPositiveCoordinate2 = (STPositiveCoordinate)((Object)this.get_store().add_attribute_user(H$14));
            }
            sTPositiveCoordinate2.set(sTPositiveCoordinate);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetH() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(H$14);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public STPathFillMode.Enum getFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(FILL$16));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_default_attribute_value(FILL$16));
            }
            if (simpleValue == null) {
                return null;
            }
            return (STPathFillMode.Enum)simpleValue.getEnumValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public STPathFillMode xgetFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPathFillMode sTPathFillMode = null;
            sTPathFillMode = (STPathFillMode)((Object)this.get_store().find_attribute_user(FILL$16));
            if (sTPathFillMode == null) {
                sTPathFillMode = (STPathFillMode)this.get_default_attribute_value(FILL$16);
            }
            return sTPathFillMode;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(FILL$16) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setFill(STPathFillMode.Enum enum_) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(FILL$16));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(FILL$16));
            }
            simpleValue.setEnumValue(enum_);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void xsetFill(STPathFillMode sTPathFillMode) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STPathFillMode sTPathFillMode2 = null;
            sTPathFillMode2 = (STPathFillMode)((Object)this.get_store().find_attribute_user(FILL$16));
            if (sTPathFillMode2 == null) {
                sTPathFillMode2 = (STPathFillMode)((Object)this.get_store().add_attribute_user(FILL$16));
            }
            sTPathFillMode2.set(sTPathFillMode);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetFill() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(FILL$16);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean getStroke() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(STROKE$18));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_default_attribute_value(STROKE$18));
            }
            if (simpleValue == null) {
                return false;
            }
            return simpleValue.getBooleanValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public XmlBoolean xgetStroke() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean = null;
            xmlBoolean = (XmlBoolean)((Object)this.get_store().find_attribute_user(STROKE$18));
            if (xmlBoolean == null) {
                xmlBoolean = (XmlBoolean)this.get_default_attribute_value(STROKE$18);
            }
            return xmlBoolean;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetStroke() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(STROKE$18) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setStroke(boolean bl) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(STROKE$18));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(STROKE$18));
            }
            simpleValue.setBooleanValue(bl);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void xsetStroke(XmlBoolean xmlBoolean) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean2 = null;
            xmlBoolean2 = (XmlBoolean)((Object)this.get_store().find_attribute_user(STROKE$18));
            if (xmlBoolean2 == null) {
                xmlBoolean2 = (XmlBoolean)((Object)this.get_store().add_attribute_user(STROKE$18));
            }
            xmlBoolean2.set(xmlBoolean);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetStroke() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(STROKE$18);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean getExtrusionOk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(EXTRUSIONOK$20));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_default_attribute_value(EXTRUSIONOK$20));
            }
            if (simpleValue == null) {
                return false;
            }
            return simpleValue.getBooleanValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public XmlBoolean xgetExtrusionOk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean = null;
            xmlBoolean = (XmlBoolean)((Object)this.get_store().find_attribute_user(EXTRUSIONOK$20));
            if (xmlBoolean == null) {
                xmlBoolean = (XmlBoolean)this.get_default_attribute_value(EXTRUSIONOK$20);
            }
            return xmlBoolean;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isSetExtrusionOk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(EXTRUSIONOK$20) != null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setExtrusionOk(boolean bl) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(EXTRUSIONOK$20));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(EXTRUSIONOK$20));
            }
            simpleValue.setBooleanValue(bl);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void xsetExtrusionOk(XmlBoolean xmlBoolean) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            XmlBoolean xmlBoolean2 = null;
            xmlBoolean2 = (XmlBoolean)((Object)this.get_store().find_attribute_user(EXTRUSIONOK$20));
            if (xmlBoolean2 == null) {
                xmlBoolean2 = (XmlBoolean)((Object)this.get_store().add_attribute_user(EXTRUSIONOK$20));
            }
            xmlBoolean2.set(xmlBoolean);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void unsetExtrusionOk() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_attribute(EXTRUSIONOK$20);
        }
    }
}

