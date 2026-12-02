/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroupDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.NamedAttributeGroup;

public class AttributeGroupDocumentImpl
extends XmlComplexContentImpl
implements AttributeGroupDocument {
    private static final QName ATTRIBUTEGROUP$0 = new QName("http://www.w3.org/2001/XMLSchema", "attributeGroup");

    public AttributeGroupDocumentImpl(SchemaType sType) {
        super(sType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public NamedAttributeGroup getAttributeGroup() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            NamedAttributeGroup target = null;
            target = (NamedAttributeGroup)((Object)this.get_store().find_element_user(ATTRIBUTEGROUP$0, 0));
            if (target == null) {
                return null;
            }
            return target;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setAttributeGroup(NamedAttributeGroup attributeGroup) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            NamedAttributeGroup target = null;
            target = (NamedAttributeGroup)((Object)this.get_store().find_element_user(ATTRIBUTEGROUP$0, 0));
            if (target == null) {
                target = (NamedAttributeGroup)((Object)this.get_store().add_element_user(ATTRIBUTEGROUP$0));
            }
            target.set(attributeGroup);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public NamedAttributeGroup addNewAttributeGroup() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            NamedAttributeGroup target = null;
            target = (NamedAttributeGroup)((Object)this.get_store().add_element_user(ATTRIBUTEGROUP$0));
            return target;
        }
    }
}

