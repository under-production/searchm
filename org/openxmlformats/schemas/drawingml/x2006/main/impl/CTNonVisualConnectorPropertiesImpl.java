/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTConnectorLocking
 *  org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList
 */
package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnection;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnectorLocking;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualConnectorProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;

public class CTNonVisualConnectorPropertiesImpl
extends XmlComplexContentImpl
implements CTNonVisualConnectorProperties {
    private static final QName CXNSPLOCKS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cxnSpLocks");
    private static final QName STCXN$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "stCxn");
    private static final QName ENDCXN$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "endCxn");
    private static final QName EXTLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");

    public CTNonVisualConnectorPropertiesImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTConnectorLocking getCxnSpLocks() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnectorLocking cTConnectorLocking = null;
            cTConnectorLocking = (CTConnectorLocking)this.get_store().find_element_user(CXNSPLOCKS$0, 0);
            if (cTConnectorLocking == null) {
                return null;
            }
            return cTConnectorLocking;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetCxnSpLocks() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CXNSPLOCKS$0) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setCxnSpLocks(CTConnectorLocking cTConnectorLocking) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnectorLocking cTConnectorLocking2 = null;
            cTConnectorLocking2 = (CTConnectorLocking)this.get_store().find_element_user(CXNSPLOCKS$0, 0);
            if (cTConnectorLocking2 == null) {
                cTConnectorLocking2 = (CTConnectorLocking)this.get_store().add_element_user(CXNSPLOCKS$0);
            }
            cTConnectorLocking2.set((XmlObject)cTConnectorLocking);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTConnectorLocking addNewCxnSpLocks() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnectorLocking cTConnectorLocking = null;
            cTConnectorLocking = (CTConnectorLocking)this.get_store().add_element_user(CXNSPLOCKS$0);
            return cTConnectorLocking;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetCxnSpLocks() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CXNSPLOCKS$0, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTConnection getStCxn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnection cTConnection = null;
            cTConnection = (CTConnection)((Object)this.get_store().find_element_user(STCXN$2, 0));
            if (cTConnection == null) {
                return null;
            }
            return cTConnection;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetStCxn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(STCXN$2) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setStCxn(CTConnection cTConnection) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnection cTConnection2 = null;
            cTConnection2 = (CTConnection)((Object)this.get_store().find_element_user(STCXN$2, 0));
            if (cTConnection2 == null) {
                cTConnection2 = (CTConnection)((Object)this.get_store().add_element_user(STCXN$2));
            }
            cTConnection2.set(cTConnection);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTConnection addNewStCxn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnection cTConnection = null;
            cTConnection = (CTConnection)((Object)this.get_store().add_element_user(STCXN$2));
            return cTConnection;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetStCxn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(STCXN$2, 0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTConnection getEndCxn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnection cTConnection = null;
            cTConnection = (CTConnection)((Object)this.get_store().find_element_user(ENDCXN$4, 0));
            if (cTConnection == null) {
                return null;
            }
            return cTConnection;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isSetEndCxn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(ENDCXN$4) != 0;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setEndCxn(CTConnection cTConnection) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnection cTConnection2 = null;
            cTConnection2 = (CTConnection)((Object)this.get_store().find_element_user(ENDCXN$4, 0));
            if (cTConnection2 == null) {
                cTConnection2 = (CTConnection)((Object)this.get_store().add_element_user(ENDCXN$4));
            }
            cTConnection2.set(cTConnection);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTConnection addNewEndCxn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTConnection cTConnection = null;
            cTConnection = (CTConnection)((Object)this.get_store().add_element_user(ENDCXN$4));
            return cTConnection;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void unsetEndCxn() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(ENDCXN$4, 0);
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
            cTOfficeArtExtensionList = (CTOfficeArtExtensionList)this.get_store().find_element_user(EXTLST$6, 0);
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
            return this.get_store().count_elements(EXTLST$6) != 0;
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
            cTOfficeArtExtensionList2 = (CTOfficeArtExtensionList)this.get_store().find_element_user(EXTLST$6, 0);
            if (cTOfficeArtExtensionList2 == null) {
                cTOfficeArtExtensionList2 = (CTOfficeArtExtensionList)this.get_store().add_element_user(EXTLST$6);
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
            cTOfficeArtExtensionList = (CTOfficeArtExtensionList)this.get_store().add_element_user(EXTLST$6);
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
            this.get_store().remove_element(EXTLST$6, 0);
        }
    }
}

