/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTCommentListImpl$1CommentList
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTComment;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCommentList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTCommentListImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTCommentListImpl
extends XmlComplexContentImpl
implements CTCommentList {
    private static final QName COMMENT$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "comment");

    public CTCommentListImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTComment> getCommentList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new CommentList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTComment[] getCommentArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(COMMENT$0, arrayList);
            CTComment[] cTCommentArray = new CTComment[arrayList.size()];
            arrayList.toArray(cTCommentArray);
            return cTCommentArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTComment getCommentArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComment cTComment = null;
            cTComment = (CTComment)((Object)this.get_store().find_element_user(COMMENT$0, n));
            if (cTComment == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTComment;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfCommentArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(COMMENT$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCommentArray(CTComment[] cTCommentArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTCommentArray, COMMENT$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCommentArray(int n, CTComment cTComment) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComment cTComment2 = null;
            cTComment2 = (CTComment)((Object)this.get_store().find_element_user(COMMENT$0, n));
            if (cTComment2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTComment2.set(cTComment);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTComment insertNewComment(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComment cTComment = null;
            cTComment = (CTComment)((Object)this.get_store().insert_element_user(COMMENT$0, n));
            return cTComment;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTComment addNewComment() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTComment cTComment = null;
            cTComment = (CTComment)((Object)this.get_store().add_element_user(COMMENT$0));
            return cTComment;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeComment(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(COMMENT$0, n);
        }
    }
}

