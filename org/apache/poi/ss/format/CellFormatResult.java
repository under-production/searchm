/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.format;

import java.awt.Color;

public class CellFormatResult {
    public final boolean applies;
    public final String text;
    public final Color textColor;

    public CellFormatResult(boolean applies, String text, Color textColor) {
        this.applies = applies;
        this.text = text;
        this.textColor = applies ? textColor : null;
    }
}

