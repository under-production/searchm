/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.CTProperties;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.PropertiesDocument;

public class PropertiesDocumentImpl
extends XmlComplexContentImpl
implements PropertiesDocument {
    private static final QName PROPERTIES$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Properties");

    public PropertiesDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTProperties getProperties() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTProperties cTProperties = null;
            cTProperties = (CTProperties)((Object)this.get_store().find_element_user(PROPERTIES$0, 0));
            if (cTProperties == null) {
                return null;
            }
            return cTProperties;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setProperties(CTProperties cTProperties) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTProperties cTProperties2 = null;
            cTProperties2 = (CTProperties)((Object)this.get_store().find_element_user(PROPERTIES$0, 0));
            if (cTProperties2 == null) {
                cTProperties2 = (CTProperties)((Object)this.get_store().add_element_user(PROPERTIES$0));
            }
            cTProperties2.set(cTProperties);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTProperties addNewProperties() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTProperties cTProperties = null;
            cTProperties = (CTProperties)((Object)this.get_store().add_element_user(PROPERTIES$0));
            return cTProperties;
        }
    }
}

