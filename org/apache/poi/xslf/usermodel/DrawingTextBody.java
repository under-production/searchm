/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.usermodel;

import java.util.List;
import org.apache.poi.xslf.usermodel.DrawingParagraph;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraph;

public class DrawingTextBody {
    private final CTTextBody textBody;

    public DrawingTextBody(CTTextBody textBody) {
        this.textBody = textBody;
    }

    public DrawingParagraph[] getParagraphs() {
        List<CTTextParagraph> paragraphs = this.textBody.getPList();
        DrawingParagraph[] o = new DrawingParagraph[paragraphs.size()];
        for (int i = 0; i < o.length; ++i) {
            o[i] = new DrawingParagraph(paragraphs.get(i));
        }
        return o;
    }
}

