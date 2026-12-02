/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DArcTo;
import org.openxmlformats.schemas.drawingml.x2006.main.STAdjAngle;
import org.openxmlformats.schemas.drawingml.x2006.main.STAdjCoordinate;

public class CTPath2DArcToImpl
extends XmlComplexContentImpl
implements CTPath2DArcTo {
    private static final QName WR$0 = new QName("", "wR");
    private static final QName HR$2 = new QName("", "hR");
    private static final QName STANG$4 = new QName("", "stAng");
    private static final QName SWANG$6 = new QName("", "swAng");

    public CTPath2DArcToImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Object getWR() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(WR$0));
            if (simpleValue == null) {
                return null;
            }
            return simpleValue.getObjectValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STAdjCoordinate xgetWR() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STAdjCoordinate sTAdjCoordinate = null;
            sTAdjCoordinate = (STAdjCoordinate)((Object)this.get_store().find_attribute_user(WR$0));
            return sTAdjCoordinate;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setWR(Object object) {
        Object object2 = this.monitor();
        synchronized (object2) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(WR$0));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(WR$0));
            }
            simpleValue.setObjectValue(object);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetWR(STAdjCoordinate sTAdjCoordinate) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STAdjCoordinate sTAdjCoordinate2 = null;
            sTAdjCoordinate2 = (STAdjCoordinate)((Object)this.get_store().find_attribute_user(WR$0));
            if (sTAdjCoordinate2 == null) {
                sTAdjCoordinate2 = (STAdjCoordinate)((Object)this.get_store().add_attribute_user(WR$0));
            }
            sTAdjCoordinate2.set(sTAdjCoordinate);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Object getHR() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(HR$2));
            if (simpleValue == null) {
                return null;
            }
            return simpleValue.getObjectValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STAdjCoordinate xgetHR() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STAdjCoordinate sTAdjCoordinate = null;
            sTAdjCoordinate = (STAdjCoordinate)((Object)this.get_store().find_attribute_user(HR$2));
            return sTAdjCoordinate;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setHR(Object object) {
        Object object2 = this.monitor();
        synchronized (object2) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(HR$2));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(HR$2));
            }
            simpleValue.setObjectValue(object);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetHR(STAdjCoordinate sTAdjCoordinate) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STAdjCoordinate sTAdjCoordinate2 = null;
            sTAdjCoordinate2 = (STAdjCoordinate)((Object)this.get_store().find_attribute_user(HR$2));
            if (sTAdjCoordinate2 == null) {
                sTAdjCoordinate2 = (STAdjCoordinate)((Object)this.get_store().add_attribute_user(HR$2));
            }
            sTAdjCoordinate2.set(sTAdjCoordinate);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Object getStAng() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(STANG$4));
            if (simpleValue == null) {
                return null;
            }
            return simpleValue.getObjectValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STAdjAngle xgetStAng() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STAdjAngle sTAdjAngle = null;
            sTAdjAngle = (STAdjAngle)((Object)this.get_store().find_attribute_user(STANG$4));
            return sTAdjAngle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setStAng(Object object) {
        Object object2 = this.monitor();
        synchronized (object2) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(STANG$4));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(STANG$4));
            }
            simpleValue.setObjectValue(object);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetStAng(STAdjAngle sTAdjAngle) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STAdjAngle sTAdjAngle2 = null;
            sTAdjAngle2 = (STAdjAngle)((Object)this.get_store().find_attribute_user(STANG$4));
            if (sTAdjAngle2 == null) {
                sTAdjAngle2 = (STAdjAngle)((Object)this.get_store().add_attribute_user(STANG$4));
            }
            sTAdjAngle2.set(sTAdjAngle);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Object getSwAng() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(SWANG$6));
            if (simpleValue == null) {
                return null;
            }
            return simpleValue.getObjectValue();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public STAdjAngle xgetSwAng() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STAdjAngle sTAdjAngle = null;
            sTAdjAngle = (STAdjAngle)((Object)this.get_store().find_attribute_user(SWANG$6));
            return sTAdjAngle;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSwAng(Object object) {
        Object object2 = this.monitor();
        synchronized (object2) {
            this.check_orphaned();
            SimpleValue simpleValue = null;
            simpleValue = (SimpleValue)((Object)this.get_store().find_attribute_user(SWANG$6));
            if (simpleValue == null) {
                simpleValue = (SimpleValue)((Object)this.get_store().add_attribute_user(SWANG$6));
            }
            simpleValue.setObjectValue(object);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void xsetSwAng(STAdjAngle sTAdjAngle) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            STAdjAngle sTAdjAngle2 = null;
            sTAdjAngle2 = (STAdjAngle)((Object)this.get_store().find_attribute_user(SWANG$6));
            if (sTAdjAngle2 == null) {
                sTAdjAngle2 = (STAdjAngle)((Object)this.get_store().add_attribute_user(SWANG$6));
            }
            sTAdjAngle2.set(sTAdjAngle);
        }
    }
}

