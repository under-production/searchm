/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xwpf.usermodel;

import java.util.HashMap;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum UnderlinePatterns {
    SINGLE(1),
    WORDS(2),
    DOUBLE(3),
    THICK(4),
    DOTTED(5),
    DOTTED_HEAVY(6),
    DASH(7),
    DASHED_HEAVY(8),
    DASH_LONG(9),
    DASH_LONG_HEAVY(10),
    DOT_DASH(11),
    DASH_DOT_HEAVY(12),
    DOT_DOT_DASH(13),
    DASH_DOT_DOT_HEAVY(14),
    WAVE(15),
    WAVY_HEAVY(16),
    WAVY_DOUBLE(17),
    NONE(18);

    private final int value;
    private static Map<Integer, UnderlinePatterns> imap;

    private UnderlinePatterns(int val) {
        this.value = val;
    }

    public int getValue() {
        return this.value;
    }

    public static UnderlinePatterns valueOf(int type2) {
        UnderlinePatterns align = imap.get(new Integer(type2));
        if (align == null) {
            throw new IllegalArgumentException("Unknown underline pattern: " + type2);
        }
        return align;
    }

    static {
        imap = new HashMap<Integer, UnderlinePatterns>();
        for (UnderlinePatterns p : UnderlinePatterns.values()) {
            imap.put(new Integer(p.getValue()), p);
        }
    }
}

