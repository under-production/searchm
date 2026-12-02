/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xwpf.usermodel;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTComment;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTP;

public class XWPFComment {
    protected String id;
    protected String author;
    protected StringBuffer text = new StringBuffer();

    public XWPFComment(CTComment comment, XWPFDocument document) {
        this.id = comment.getId().toString();
        this.author = comment.getAuthor();
        for (CTP ctp : comment.getPList()) {
            XWPFParagraph p = new XWPFParagraph(ctp, document);
            this.text.append(p.getText());
        }
    }

    public String getId() {
        return this.id;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getText() {
        return this.text.toString();
    }
}

