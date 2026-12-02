/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTVector;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.CTVectorVariant;

public class CTVectorVariantImpl
extends XmlComplexContentImpl
implements CTVectorVariant {
    private static final QName VECTOR$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "vector");

    public CTVectorVariantImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTVector getVector() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVector cTVector = null;
            cTVector = (CTVector)((Object)this.get_store().find_element_user(VECTOR$0, 0));
            if (cTVector == null) {
                return null;
            }
            return cTVector;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setVector(CTVector cTVector) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVector cTVector2 = null;
            cTVector2 = (CTVector)((Object)this.get_store().find_element_user(VECTOR$0, 0));
            if (cTVector2 == null) {
                cTVector2 = (CTVector)((Object)this.get_store().add_element_user(VECTOR$0));
            }
            cTVector2.set(cTVector);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTVector addNewVector() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVector cTVector = null;
            cTVector = (CTVector)((Object)this.get_store().add_element_user(VECTOR$0));
            return cTVector;
        }
    }
}

