/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.apache.xmlbeans.impl.xb.xsdschema.WhiteSpaceDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.impl.FacetImpl;

public class WhiteSpaceDocumentImpl
extends XmlComplexContentImpl
implements WhiteSpaceDocument {
    private static final QName WHITESPACE$0 = new QName("http://www.w3.org/2001/XMLSchema", "whiteSpace");

    public WhiteSpaceDocumentImpl(SchemaType sType) {
        super(sType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public WhiteSpaceDocument.WhiteSpace getWhiteSpace() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            WhiteSpaceDocument.WhiteSpace target = null;
            target = (WhiteSpaceDocument.WhiteSpace)((Object)this.get_store().find_element_user(WHITESPACE$0, 0));
            if (target == null) {
                return null;
            }
            return target;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setWhiteSpace(WhiteSpaceDocument.WhiteSpace whiteSpace) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            WhiteSpaceDocument.WhiteSpace target = null;
            target = (WhiteSpaceDocument.WhiteSpace)((Object)this.get_store().find_element_user(WHITESPACE$0, 0));
            if (target == null) {
                target = (WhiteSpaceDocument.WhiteSpace)((Object)this.get_store().add_element_user(WHITESPACE$0));
            }
            target.set(whiteSpace);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public WhiteSpaceDocument.WhiteSpace addNewWhiteSpace() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            WhiteSpaceDocument.WhiteSpace target = null;
            target = (WhiteSpaceDocument.WhiteSpace)((Object)this.get_store().add_element_user(WHITESPACE$0));
            return target;
        }
    }

    public static class WhiteSpaceImpl
    extends FacetImpl
    implements WhiteSpaceDocument.WhiteSpace {
        public WhiteSpaceImpl(SchemaType sType) {
            super(sType);
        }

        public static class ValueImpl
        extends JavaStringEnumerationHolderEx
        implements WhiteSpaceDocument.WhiteSpace.Value {
            public ValueImpl(SchemaType sType) {
                super(sType, false);
            }

            protected ValueImpl(SchemaType sType, boolean b) {
                super(sType, b);
            }
        }
    }
}

