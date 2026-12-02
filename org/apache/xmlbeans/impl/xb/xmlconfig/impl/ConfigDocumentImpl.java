/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.xb.xmlconfig.impl;

import java.util.ArrayList;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument;
import org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig;
import org.apache.xmlbeans.impl.xb.xmlconfig.Nsconfig;
import org.apache.xmlbeans.impl.xb.xmlconfig.Qnameconfig;

public class ConfigDocumentImpl
extends XmlComplexContentImpl
implements ConfigDocument {
    private static final QName CONFIG$0 = new QName("http://xml.apache.org/xmlbeans/2004/02/xbean/config", "config");

    public ConfigDocumentImpl(SchemaType sType) {
        super(sType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public ConfigDocument.Config getConfig() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ConfigDocument.Config target = null;
            target = (ConfigDocument.Config)((Object)this.get_store().find_element_user(CONFIG$0, 0));
            if (target == null) {
                return null;
            }
            return target;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setConfig(ConfigDocument.Config config) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ConfigDocument.Config target = null;
            target = (ConfigDocument.Config)((Object)this.get_store().find_element_user(CONFIG$0, 0));
            if (target == null) {
                target = (ConfigDocument.Config)((Object)this.get_store().add_element_user(CONFIG$0));
            }
            target.set(config);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public ConfigDocument.Config addNewConfig() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ConfigDocument.Config target = null;
            target = (ConfigDocument.Config)((Object)this.get_store().add_element_user(CONFIG$0));
            return target;
        }
    }

    public static class ConfigImpl
    extends XmlComplexContentImpl
    implements ConfigDocument.Config {
        private static final QName NAMESPACE$0 = new QName("http://xml.apache.org/xmlbeans/2004/02/xbean/config", "namespace");
        private static final QName QNAME$2 = new QName("http://xml.apache.org/xmlbeans/2004/02/xbean/config", "qname");
        private static final QName EXTENSION$4 = new QName("http://xml.apache.org/xmlbeans/2004/02/xbean/config", "extension");

        public ConfigImpl(SchemaType sType) {
            super(sType);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Nsconfig[] getNamespaceArray() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                ArrayList targetList = new ArrayList();
                this.get_store().find_all_element_users(NAMESPACE$0, targetList);
                Nsconfig[] result = new Nsconfig[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Nsconfig getNamespaceArray(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Nsconfig target = null;
                target = (Nsconfig)((Object)this.get_store().find_element_user(NAMESPACE$0, i));
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public int sizeOfNamespaceArray() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                return this.get_store().count_elements(NAMESPACE$0);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setNamespaceArray(Nsconfig[] namespaceArray) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.arraySetterHelper(namespaceArray, NAMESPACE$0);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setNamespaceArray(int i, Nsconfig namespace) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Nsconfig target = null;
                target = (Nsconfig)((Object)this.get_store().find_element_user(NAMESPACE$0, i));
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                target.set(namespace);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Nsconfig insertNewNamespace(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Nsconfig target = null;
                target = (Nsconfig)((Object)this.get_store().insert_element_user(NAMESPACE$0, i));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Nsconfig addNewNamespace() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Nsconfig target = null;
                target = (Nsconfig)((Object)this.get_store().add_element_user(NAMESPACE$0));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void removeNamespace(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.get_store().remove_element(NAMESPACE$0, i);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Qnameconfig[] getQnameArray() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                ArrayList targetList = new ArrayList();
                this.get_store().find_all_element_users(QNAME$2, targetList);
                Qnameconfig[] result = new Qnameconfig[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Qnameconfig getQnameArray(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Qnameconfig target = null;
                target = (Qnameconfig)((Object)this.get_store().find_element_user(QNAME$2, i));
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public int sizeOfQnameArray() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                return this.get_store().count_elements(QNAME$2);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setQnameArray(Qnameconfig[] qnameArray) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.arraySetterHelper(qnameArray, QNAME$2);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setQnameArray(int i, Qnameconfig qname) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Qnameconfig target = null;
                target = (Qnameconfig)((Object)this.get_store().find_element_user(QNAME$2, i));
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                target.set(qname);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Qnameconfig insertNewQname(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Qnameconfig target = null;
                target = (Qnameconfig)((Object)this.get_store().insert_element_user(QNAME$2, i));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Qnameconfig addNewQname() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Qnameconfig target = null;
                target = (Qnameconfig)((Object)this.get_store().add_element_user(QNAME$2));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void removeQname(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.get_store().remove_element(QNAME$2, i);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Extensionconfig[] getExtensionArray() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                ArrayList targetList = new ArrayList();
                this.get_store().find_all_element_users(EXTENSION$4, targetList);
                Extensionconfig[] result = new Extensionconfig[targetList.size()];
                targetList.toArray(result);
                return result;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Extensionconfig getExtensionArray(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Extensionconfig target = null;
                target = (Extensionconfig)((Object)this.get_store().find_element_user(EXTENSION$4, i));
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public int sizeOfExtensionArray() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                return this.get_store().count_elements(EXTENSION$4);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setExtensionArray(Extensionconfig[] extensionArray) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.arraySetterHelper(extensionArray, EXTENSION$4);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void setExtensionArray(int i, Extensionconfig extension) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Extensionconfig target = null;
                target = (Extensionconfig)((Object)this.get_store().find_element_user(EXTENSION$4, i));
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                target.set(extension);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Extensionconfig insertNewExtension(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Extensionconfig target = null;
                target = (Extensionconfig)((Object)this.get_store().insert_element_user(EXTENSION$4, i));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public Extensionconfig addNewExtension() {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                Extensionconfig target = null;
                target = (Extensionconfig)((Object)this.get_store().add_element_user(EXTENSION$4));
                return target;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void removeExtension(int i) {
            Object object = this.monitor();
            synchronized (object) {
                this.check_orphaned();
                this.get_store().remove_element(EXTENSION$4, i);
            }
        }
    }
}

