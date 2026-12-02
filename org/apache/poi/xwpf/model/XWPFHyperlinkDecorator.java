/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xwpf.model;

import org.apache.poi.xwpf.model.XWPFParagraphDecorator;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHyperlink;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTR;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTText;

@Deprecated
public class XWPFHyperlinkDecorator
extends XWPFParagraphDecorator {
    private StringBuffer hyperlinkText = new StringBuffer();

    public XWPFHyperlinkDecorator(XWPFParagraphDecorator nextDecorator, boolean outputHyperlinkUrls) {
        this(nextDecorator.paragraph, nextDecorator, outputHyperlinkUrls);
    }

    public XWPFHyperlinkDecorator(XWPFParagraph prgrph, XWPFParagraphDecorator nextDecorator, boolean outputHyperlinkUrls) {
        super(prgrph, nextDecorator);
        for (CTHyperlink link : this.paragraph.getCTP().getHyperlinkList()) {
            for (CTR r : link.getRList()) {
                for (CTText text : r.getTList()) {
                    this.hyperlinkText.append(text.getStringValue());
                }
            }
            if (!outputHyperlinkUrls || this.paragraph.getDocument().getHyperlinkByID(link.getId()) == null) continue;
            this.hyperlinkText.append(" <" + this.paragraph.getDocument().getHyperlinkByID(link.getId()).getURL() + ">");
        }
    }

    public String getText() {
        return super.getText() + this.hyperlinkText;
    }
}

