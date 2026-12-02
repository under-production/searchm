/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import java.util.ArrayList;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.apache.xmlbeans.impl.xb.xsdschema.AnnotationDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.AppinfoDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.DocumentationDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.impl.OpenAttrsImpl;

public class AnnotationDocumentImpl
extends XmlComplexContentImpl
implements AnnotationDocument {
    private static final QName ANNOTATION$0 = new QName("http://www.w3.org/2001/XMLSchema", "annotation");

    public AnnotationDocumentImpl(SchemaType sType) {
        super(sType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public AnnotationDocument.Annotation getAnnotation() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            AnnotationDocument.Annotation target = null;
            target = (AnnotationDocument.Annotation)((Object)this.get_store().find_element_user(ANNOTATION$0, 0));
            if (target == null) {
                return null;
            }
            return target;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setAnnotation(AnnotationDocument.Annotation annotation) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            AnnotationDocument.Annotation target = null;
            target = (AnnotationDocument.Annotation)((Object)this.get_store().find_element_user(ANNOTATION$0, 0));
            if (target == null) {
                target = (AnnotationDocument.Annotation)((Object)this.get_store().add_element_user(ANNOTATION$0));
            }
            target.set(annotation);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public AnnotationDocument.Annotation addNewAnnotation() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            AnnotationDocument.Annotation target = null;
            target = (AnnotationDocument.Annotation)((Object)this.get_store().add_element_user(ANNOTATION$0));
            return target;
        }
    }

    public static class AnnotationImpl
    extends OpenAttrsImpl
    implements AnnotationDocument.Annotation {
        private static final QName APPINFO$0 = new QName("http://www.w3.org/2001/XMLSchema", "appinfo");
        private static final QName DOCUMENTATION$2 = new QName("http://www.w3.org/2001/XMLSchema", "documentation");
        private static final QName ID$4 = new QName("", "id");

        public AnnotationImpl(SchemaType sType) {
            super(sType);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public AppinfoDocument.Appinfo[] getAppinfoArray() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                ArrayList targetList = new ArrayList();
                this.get_store().find_all_element_users(APPINFO$0, targetList);
                AppinfoDocument.Appinfo[] result = new AppinfoDocument.Appinfo[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public AppinfoDocument.Appinfo getAppinfoArray(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                AppinfoDocument.Appinfo target = null;
                target = (AppinfoDocument.Appinfo)((Object)this.get_store().find_element_user(APPINFO$0, i));
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public int sizeOfAppinfoArray() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                return this.get_store().count_elements(APPINFO$0);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setAppinfoArray(AppinfoDocument.Appinfo[] appinfoArray) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.arraySetterHelper(appinfoArray, APPINFO$0);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setAppinfoArray(int i, AppinfoDocument.Appinfo appinfo) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                AppinfoDocument.Appinfo target = null;
                target = (AppinfoDocument.Appinfo)((Object)this.get_store().find_element_user(APPINFO$0, i));
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                target.set(appinfo);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public AppinfoDocument.Appinfo insertNewAppinfo(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                AppinfoDocument.Appinfo target = null;
                target = (AppinfoDocument.Appinfo)((Object)this.get_store().insert_element_user(APPINFO$0, i));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public AppinfoDocument.Appinfo addNewAppinfo() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                AppinfoDocument.Appinfo target = null;
                target = (AppinfoDocument.Appinfo)((Object)this.get_store().add_element_user(APPINFO$0));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void removeAppinfo(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.get_store().remove_element(APPINFO$0, i);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public DocumentationDocument.Documentation[] getDocumentationArray() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                ArrayList targetList = new ArrayList();
                this.get_store().find_all_element_users(DOCUMENTATION$2, targetList);
                DocumentationDocument.Documentation[] result = new DocumentationDocument.Documentation[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public DocumentationDocument.Documentation getDocumentationArray(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                DocumentationDocument.Documentation target = null;
                target = (DocumentationDocument.Documentation)((Object)this.get_store().find_element_user(DOCUMENTATION$2, i));
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public int sizeOfDocumentationArray() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                return this.get_store().count_elements(DOCUMENTATION$2);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setDocumentationArray(DocumentationDocument.Documentation[] documentationArray) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.arraySetterHelper(documentationArray, DOCUMENTATION$2);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setDocumentationArray(int i, DocumentationDocument.Documentation documentation) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                DocumentationDocument.Documentation target = null;
                target = (DocumentationDocument.Documentation)((Object)this.get_store().find_element_user(DOCUMENTATION$2, i));
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                target.set(documentation);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public DocumentationDocument.Documentation insertNewDocumentation(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                DocumentationDocument.Documentation target = null;
                target = (DocumentationDocument.Documentation)((Object)this.get_store().insert_element_user(DOCUMENTATION$2, i));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public DocumentationDocument.Documentation addNewDocumentation() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                DocumentationDocument.Documentation target = null;
                target = (DocumentationDocument.Documentation)((Object)this.get_store().add_element_user(DOCUMENTATION$2));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void removeDocumentation(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.get_store().remove_element(DOCUMENTATION$2, i);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public String getId() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)((Object)this.get_store().find_attribute_user(ID$4));
                if (target == null) {
                    return null;
                }
                return target.getStringValue();
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public XmlID xgetId() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                XmlID target = null;
                target = (XmlID)((Object)this.get_store().find_attribute_user(ID$4));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public boolean isSetId() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                return this.get_store().find_attribute_user(ID$4) != null;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setId(String id) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)((Object)this.get_store().find_attribute_user(ID$4));
                if (target == null) {
                    target = (SimpleValue)((Object)this.get_store().add_attribute_user(ID$4));
                }
                target.setStringValue(id);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void xsetId(XmlID id) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                XmlID target = null;
                target = (XmlID)((Object)this.get_store().find_attribute_user(ID$4));
                if (target == null) {
                    target = (XmlID)((Object)this.get_store().add_attribute_user(ID$4));
                }
                target.set(id);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void unsetId() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.get_store().remove_attribute(ID$4);
            }
        }
    }
}

