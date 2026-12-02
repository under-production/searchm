/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.apache.xmlbeans.impl.xb.xsdschema.IncludeDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.impl.AnnotatedImpl;

public class IncludeDocumentImpl
extends XmlComplexContentImpl
implements IncludeDocument {
    private static final QName INCLUDE$0 = new QName("http://www.w3.org/2001/XMLSchema", "include");

    public IncludeDocumentImpl(SchemaType sType) {
        super(sType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public IncludeDocument.Include getInclude() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            IncludeDocument.Include target = null;
            target = (IncludeDocument.Include)((Object)this.get_store().find_element_user(INCLUDE$0, 0));
            if (target == null) {
                return null;
            }
            return target;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setInclude(IncludeDocument.Include include) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            IncludeDocument.Include target = null;
            target = (IncludeDocument.Include)((Object)this.get_store().find_element_user(INCLUDE$0, 0));
            if (target == null) {
                target = (IncludeDocument.Include)((Object)this.get_store().add_element_user(INCLUDE$0));
            }
            target.set(include);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public IncludeDocument.Include addNewInclude() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            IncludeDocument.Include target = null;
            target = (IncludeDocument.Include)((Object)this.get_store().add_element_user(INCLUDE$0));
            return target;
        }
    }

    public static class IncludeImpl
    extends AnnotatedImpl
    implements IncludeDocument.Include {
        private static final QName SCHEMALOCATION$0 = new QName("", "schemaLocation");

        public IncludeImpl(SchemaType sType) {
            super(sType);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public String getSchemaLocation() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)((Object)this.get_store().find_attribute_user(SCHEMALOCATION$0));
                if (target == null) {
                    return null;
                }
                return target.getStringValue();
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public XmlAnyURI xgetSchemaLocation() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                XmlAnyURI target = null;
                target = (XmlAnyURI)((Object)this.get_store().find_attribute_user(SCHEMALOCATION$0));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setSchemaLocation(String schemaLocation) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)((Object)this.get_store().find_attribute_user(SCHEMALOCATION$0));
                if (target == null) {
                    target = (SimpleValue)((Object)this.get_store().add_attribute_user(SCHEMALOCATION$0));
                }
                target.setStringValue(schemaLocation);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void xsetSchemaLocation(XmlAnyURI schemaLocation) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                XmlAnyURI target = null;
                target = (XmlAnyURI)((Object)this.get_store().find_attribute_user(SCHEMALOCATION$0));
                if (target == null) {
                    target = (XmlAnyURI)((Object)this.get_store().add_attribute_user(SCHEMALOCATION$0));
                }
                target.set(schemaLocation);
            }
        }
    }
}

