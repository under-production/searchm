/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTComments;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CommentsDocument;

public class CommentsDocumentImpl
extends XmlComplexContentImpl
implements CommentsDocument {
    private static final QName COMMENTS$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "comments");

    public CommentsDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTComments getComments() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComments cTComments = null;
            cTComments = (CTComments)((Object)this.get_store().find_element_user(COMMENTS$0, 0));
            if (cTComments == null) {
                return null;
            }
            return cTComments;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setComments(CTComments cTComments) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComments cTComments2 = null;
            cTComments2 = (CTComments)((Object)this.get_store().find_element_user(COMMENTS$0, 0));
            if (cTComments2 == null) {
                cTComments2 = (CTComments)((Object)this.get_store().add_element_user(COMMENTS$0));
            }
            cTComments2.set(cTComments);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTComments addNewComments() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComments cTComments = null;
            cTComments = (CTComments)((Object)this.get_store().add_element_user(COMMENTS$0));
            return cTComments;
        }
    }
}

