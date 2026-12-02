/*
 * Decompiled with CFR 0.152.
 */
package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList;
import org.openxmlformats.schemas.presentationml.x2006.main.CmAuthorLstDocument;

public class CmAuthorLstDocumentImpl
extends XmlComplexContentImpl
implements CmAuthorLstDocument {
    private static final QName CMAUTHORLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cmAuthorLst");

    public CmAuthorLstDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTCommentAuthorList getCmAuthorLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTCommentAuthorList cTCommentAuthorList = null;
            cTCommentAuthorList = (CTCommentAuthorList)((Object)this.get_store().find_element_user(CMAUTHORLST$0, 0));
            if (cTCommentAuthorList == null) {
                return null;
            }
            return cTCommentAuthorList;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void setCmAuthorLst(CTCommentAuthorList cTCommentAuthorList) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTCommentAuthorList cTCommentAuthorList2 = null;
            cTCommentAuthorList2 = (CTCommentAuthorList)((Object)this.get_store().find_element_user(CMAUTHORLST$0, 0));
            if (cTCommentAuthorList2 == null) {
                cTCommentAuthorList2 = (CTCommentAuthorList)((Object)this.get_store().add_element_user(CMAUTHORLST$0));
            }
            cTCommentAuthorList2.set(cTCommentAuthorList);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public CTCommentAuthorList addNewCmAuthorLst() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTCommentAuthorList cTCommentAuthorList = null;
            cTCommentAuthorList = (CTCommentAuthorList)((Object)this.get_store().add_element_user(CMAUTHORLST$0));
            return cTCommentAuthorList;
        }
    }
}

