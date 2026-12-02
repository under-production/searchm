/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xwpf.usermodel;

import java.util.Iterator;
import org.apache.poi.xwpf.usermodel.XWPFStyles;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLatentStyles;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLsdException;

public class XWPFLatentStyles {
    private CTLatentStyles latentStyles;
    protected XWPFStyles styles;

    protected XWPFLatentStyles() {
    }

    protected XWPFLatentStyles(CTLatentStyles latentStyles) {
        this(latentStyles, null);
    }

    protected XWPFLatentStyles(CTLatentStyles latentStyles, XWPFStyles styles) {
        this.latentStyles = latentStyles;
        this.styles = styles;
    }

    protected boolean isLatentStyle(String latentStyleID) {
        Iterator<CTLsdException> i$ = this.latentStyles.getLsdExceptionList().iterator();
        if (i$.hasNext()) {
            CTLsdException lsd = i$.next();
            if (lsd.getName().equals(latentStyleID)) {
                // empty if block
            }
            return true;
        }
        return false;
    }
}

