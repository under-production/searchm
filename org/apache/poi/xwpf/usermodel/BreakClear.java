/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xwpf.usermodel;

import java.util.HashMap;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum BreakClear {
    NONE(1),
    LEFT(2),
    RIGHT(3),
    ALL(4);

    private final int value;
    private static Map<Integer, BreakClear> imap;

    private BreakClear(int val) {
        this.value = val;
    }

    public int getValue() {
        return this.value;
    }

    public static BreakClear valueOf(int type2) {
        BreakClear bType = imap.get(new Integer(type2));
        if (bType == null) {
            throw new IllegalArgumentException("Unknown break clear type: " + type2);
        }
        return bType;
    }

    static {
        imap = new HashMap<Integer, BreakClear>();
        for (BreakClear p : BreakClear.values()) {
            imap.put(new Integer(p.getValue()), p);
        }
    }
}

