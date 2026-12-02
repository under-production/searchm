/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleContentDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleExtensionType;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleRestrictionType;
import org.apache.xmlbeans.impl.xb.xsdschema.impl.AnnotatedImpl;

public class SimpleContentDocumentImpl
extends XmlComplexContentImpl
implements SimpleContentDocument {
    private static final QName SIMPLECONTENT$0 = new QName("http://www.w3.org/2001/XMLSchema", "simpleContent");

    public SimpleContentDocumentImpl(SchemaType sType) {
        super(sType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public SimpleContentDocument.SimpleContent getSimpleContent() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleContentDocument.SimpleContent target = null;
            target = (SimpleContentDocument.SimpleContent)((Object)this.get_store().find_element_user(SIMPLECONTENT$0, 0));
            if (target == null) {
                return null;
            }
            return target;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setSimpleContent(SimpleContentDocument.SimpleContent simpleContent) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleContentDocument.SimpleContent target = null;
            target = (SimpleContentDocument.SimpleContent)((Object)this.get_store().find_element_user(SIMPLECONTENT$0, 0));
            if (target == null) {
                target = (SimpleContentDocument.SimpleContent)((Object)this.get_store().add_element_user(SIMPLECONTENT$0));
            }
            target.set(simpleContent);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public SimpleContentDocument.SimpleContent addNewSimpleContent() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            SimpleContentDocument.SimpleContent target = null;
            target = (SimpleContentDocument.SimpleContent)((Object)this.get_store().add_element_user(SIMPLECONTENT$0));
            return target;
        }
    }

    public static class SimpleContentImpl
    extends AnnotatedImpl
    implements SimpleContentDocument.SimpleContent {
        private static final QName RESTRICTION$0 = new QName("http://www.w3.org/2001/XMLSchema", "restriction");
        private static final QName EXTENSION$2 = new QName("http://www.w3.org/2001/XMLSchema", "extension");

        public SimpleContentImpl(SchemaType sType) {
            super(sType);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public SimpleRestrictionType getRestriction() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                SimpleRestrictionType target = null;
                target = (SimpleRestrictionType)((Object)this.get_store().find_element_user(RESTRICTION$0, 0));
                if (target == null) {
                    return null;
                }
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public boolean isSetRestriction() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                return this.get_store().count_elements(RESTRICTION$0) != 0;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setRestriction(SimpleRestrictionType restriction) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                SimpleRestrictionType target = null;
                target = (SimpleRestrictionType)((Object)this.get_store().find_element_user(RESTRICTION$0, 0));
                if (target == null) {
                    target = (SimpleRestrictionType)((Object)this.get_store().add_element_user(RESTRICTION$0));
                }
                target.set(restriction);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public SimpleRestrictionType addNewRestriction() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                SimpleRestrictionType target = null;
                target = (SimpleRestrictionType)((Object)this.get_store().add_element_user(RESTRICTION$0));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void unsetRestriction() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.get_store().remove_element(RESTRICTION$0, 0);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public SimpleExtensionType getExtension() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                SimpleExtensionType target = null;
                target = (SimpleExtensionType)((Object)this.get_store().find_element_user(EXTENSION$2, 0));
                if (target == null) {
                    return null;
                }
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public boolean isSetExtension() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                return this.get_store().count_elements(EXTENSION$2) != 0;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setExtension(SimpleExtensionType extension) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                SimpleExtensionType target = null;
                target = (SimpleExtensionType)((Object)this.get_store().find_element_user(EXTENSION$2, 0));
                if (target == null) {
                    target = (SimpleExtensionType)((Object)this.get_store().add_element_user(EXTENSION$2));
                }
                target.set(extension);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public SimpleExtensionType addNewExtension() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                SimpleExtensionType target = null;
                target = (SimpleExtensionType)((Object)this.get_store().add_element_user(EXTENSION$2));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void unsetExtension() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.get_store().remove_element(EXTENSION$2, 0);
            }
        }
    }
}

