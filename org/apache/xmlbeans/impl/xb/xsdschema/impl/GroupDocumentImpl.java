/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.apache.xmlbeans.impl.xb.xsdschema.GroupDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.NamedGroup;

public class GroupDocumentImpl
extends XmlComplexContentImpl
implements GroupDocument {
    private static final QName GROUP$0 = new QName("http://www.w3.org/2001/XMLSchema", "group");

    public GroupDocumentImpl(SchemaType sType) {
        super(sType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public NamedGroup getGroup() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            NamedGroup target = null;
            target = (NamedGroup)((Object)this.get_store().find_element_user(GROUP$0, 0));
            if (target == null) {
                return null;
            }
            return target;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setGroup(NamedGroup group) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            NamedGroup target = null;
            target = (NamedGroup)((Object)this.get_store().find_element_user(GROUP$0, 0));
            if (target == null) {
                target = (NamedGroup)((Object)this.get_store().add_element_user(GROUP$0));
            }
            target.set(group);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public NamedGroup addNewGroup() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            NamedGroup target = null;
            target = (NamedGroup)((Object)this.get_store().add_element_user(GROUP$0));
            return target;
        }
    }
}

