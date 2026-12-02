/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xwpf.usermodel;

import java.util.HashMap;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum TextAlignment {
    TOP(1),
    CENTER(2),
    BASELINE(3),
    BOTTOM(4),
    AUTO(5);

    private final int value;
    private static Map<Integer, TextAlignment> imap;

    private TextAlignment(int val) {
        this.value = val;
    }

    public int getValue() {
        return this.value;
    }

    public static TextAlignment valueOf(int type2) {
        TextAlignment align = imap.get(new Integer(type2));
        if (align == null) {
            throw new IllegalArgumentException("Unknown text alignment: " + type2);
        }
        return align;
    }

    static {
        imap = new HashMap<Integer, TextAlignment>();
        for (TextAlignment p : TextAlignment.values()) {
            imap.put(new Integer(p.getValue()), p);
        }
    }
}

