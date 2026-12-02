/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.chart.CTMultiLvlStrRef
 */
package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTMultiLvlStrRef;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumData;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumRef;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrData;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrRef;

public class CTAxDataSourceImpl
extends XmlComplexContentImpl
implements CTAxDataSource {
    private static final QName MULTILVLSTRREF$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "multiLvlStrRef");
    private static final QName NUMREF$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "numRef");
    private static final QName NUMLIT$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "numLit");
    private static final QName STRREF$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "strRef");
    private static final QName STRLIT$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "strLit");

    public CTAxDataSourceImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTMultiLvlStrRef getMultiLvlStrRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTMultiLvlStrRef cTMultiLvlStrRef = null;
            cTMultiLvlStrRef = (CTMultiLvlStrRef)this.get_store().find_element_user(MULTILVLSTRREF$0, 0);
            if (cTMultiLvlStrRef == null) {
                return null;
            }
            return cTMultiLvlStrRef;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetMultiLvlStrRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(MULTILVLSTRREF$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setMultiLvlStrRef(CTMultiLvlStrRef cTMultiLvlStrRef) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTMultiLvlStrRef cTMultiLvlStrRef2 = null;
            cTMultiLvlStrRef2 = (CTMultiLvlStrRef)this.get_store().find_element_user(MULTILVLSTRREF$0, 0);
            if (cTMultiLvlStrRef2 == null) {
                cTMultiLvlStrRef2 = (CTMultiLvlStrRef)this.get_store().add_element_user(MULTILVLSTRREF$0);
            }
            cTMultiLvlStrRef2.set((XmlObject)cTMultiLvlStrRef);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTMultiLvlStrRef addNewMultiLvlStrRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTMultiLvlStrRef cTMultiLvlStrRef = null;
            cTMultiLvlStrRef = (CTMultiLvlStrRef)this.get_store().add_element_user(MULTILVLSTRREF$0);
            return cTMultiLvlStrRef;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetMultiLvlStrRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(MULTILVLSTRREF$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNumRef getNumRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNumRef cTNumRef = null;
            cTNumRef = (CTNumRef)((Object)this.get_store().find_element_user(NUMREF$2, 0));
            if (cTNumRef == null) {
                return null;
            }
            return cTNumRef;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetNumRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(NUMREF$2) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setNumRef(CTNumRef cTNumRef) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNumRef cTNumRef2 = null;
            cTNumRef2 = (CTNumRef)((Object)this.get_store().find_element_user(NUMREF$2, 0));
            if (cTNumRef2 == null) {
                cTNumRef2 = (CTNumRef)((Object)this.get_store().add_element_user(NUMREF$2));
            }
            cTNumRef2.set(cTNumRef);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNumRef addNewNumRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNumRef cTNumRef = null;
            cTNumRef = (CTNumRef)((Object)this.get_store().add_element_user(NUMREF$2));
            return cTNumRef;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetNumRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(NUMREF$2, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNumData getNumLit() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNumData cTNumData = null;
            cTNumData = (CTNumData)((Object)this.get_store().find_element_user(NUMLIT$4, 0));
            if (cTNumData == null) {
                return null;
            }
            return cTNumData;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetNumLit() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(NUMLIT$4) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setNumLit(CTNumData cTNumData) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNumData cTNumData2 = null;
            cTNumData2 = (CTNumData)((Object)this.get_store().find_element_user(NUMLIT$4, 0));
            if (cTNumData2 == null) {
                cTNumData2 = (CTNumData)((Object)this.get_store().add_element_user(NUMLIT$4));
            }
            cTNumData2.set(cTNumData);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNumData addNewNumLit() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNumData cTNumData = null;
            cTNumData = (CTNumData)((Object)this.get_store().add_element_user(NUMLIT$4));
            return cTNumData;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetNumLit() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(NUMLIT$4, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTStrRef getStrRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStrRef cTStrRef = null;
            cTStrRef = (CTStrRef)((Object)this.get_store().find_element_user(STRREF$6, 0));
            if (cTStrRef == null) {
                return null;
            }
            return cTStrRef;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetStrRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(STRREF$6) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setStrRef(CTStrRef cTStrRef) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStrRef cTStrRef2 = null;
            cTStrRef2 = (CTStrRef)((Object)this.get_store().find_element_user(STRREF$6, 0));
            if (cTStrRef2 == null) {
                cTStrRef2 = (CTStrRef)((Object)this.get_store().add_element_user(STRREF$6));
            }
            cTStrRef2.set(cTStrRef);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTStrRef addNewStrRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStrRef cTStrRef = null;
            cTStrRef = (CTStrRef)((Object)this.get_store().add_element_user(STRREF$6));
            return cTStrRef;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetStrRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(STRREF$6, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTStrData getStrLit() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStrData cTStrData = null;
            cTStrData = (CTStrData)((Object)this.get_store().find_element_user(STRLIT$8, 0));
            if (cTStrData == null) {
                return null;
            }
            return cTStrData;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetStrLit() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(STRLIT$8) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setStrLit(CTStrData cTStrData) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStrData cTStrData2 = null;
            cTStrData2 = (CTStrData)((Object)this.get_store().find_element_user(STRLIT$8, 0));
            if (cTStrData2 == null) {
                cTStrData2 = (CTStrData)((Object)this.get_store().add_element_user(STRLIT$8));
            }
            cTStrData2.set(cTStrData);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTStrData addNewStrLit() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTStrData cTStrData = null;
            cTStrData = (CTStrData)((Object)this.get_store().add_element_user(STRLIT$8));
            return cTStrData;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetStrLit() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(STRLIT$8, 0);
        }
    }
}

