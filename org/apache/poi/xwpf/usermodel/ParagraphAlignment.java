/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xwpf.usermodel;

import java.util.HashMap;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum ParagraphAlignment {
    LEFT(1),
    CENTER(2),
    RIGHT(3),
    BOTH(4),
    MEDIUM_KASHIDA(5),
    DISTRIBUTE(6),
    NUM_TAB(7),
    HIGH_KASHIDA(8),
    LOW_KASHIDA(9),
    THAI_DISTRIBUTE(10);

    private final int value;
    private static Map<Integer, ParagraphAlignment> imap;

    private ParagraphAlignment(int val) {
        this.value = val;
    }

    public int getValue() {
        return this.value;
    }

    public static ParagraphAlignment valueOf(int type2) {
        ParagraphAlignment err = imap.get(new Integer(type2));
        if (err == null) {
            throw new IllegalArgumentException("Unknown paragraph alignment: " + type2);
        }
        return err;
    }

    static {
        imap = new HashMap<Integer, ParagraphAlignment>();
        for (ParagraphAlignment p : ParagraphAlignment.values()) {
            imap.put(new Integer(p.getValue()), p);
        }
    }
}

