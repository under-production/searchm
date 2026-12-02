/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumData;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumRef;

public class CTNumDataSourceImpl
extends XmlComplexContentImpl
implements CTNumDataSource {
    private static final QName NUMREF$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "numRef");
    private static final QName NUMLIT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "numLit");

    public CTNumDataSourceImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTNumRef getNumRef() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTNumRef cTNumRef = null;
            cTNumRef = (CTNumRef)((Object)this.get_store().find_element_user(NUMREF$0, 0));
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
            return this.get_store().count_elements(NUMREF$0) != 0;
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
            cTNumRef2 = (CTNumRef)((Object)this.get_store().find_element_user(NUMREF$0, 0));
            if (cTNumRef2 == null) {
                cTNumRef2 = (CTNumRef)((Object)this.get_store().add_element_user(NUMREF$0));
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
            cTNumRef = (CTNumRef)((Object)this.get_store().add_element_user(NUMREF$0));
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
            this.get_store().remove_element(NUMREF$0, 0);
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
            cTNumData = (CTNumData)((Object)this.get_store().find_element_user(NUMLIT$2, 0));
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
            return this.get_store().count_elements(NUMLIT$2) != 0;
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
            cTNumData2 = (CTNumData)((Object)this.get_store().find_element_user(NUMLIT$2, 0));
            if (cTNumData2 == null) {
                cTNumData2 = (CTNumData)((Object)this.get_store().add_element_user(NUMLIT$2));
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
            cTNumData = (CTNumData)((Object)this.get_store().add_element_user(NUMLIT$2));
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
            this.get_store().remove_element(NUMLIT$2, 0);
        }
    }
}

