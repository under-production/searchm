/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xwpf.usermodel;

import java.util.HashMap;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum BreakType {
    PAGE(1),
    COLUMN(2),
    TEXT_WRAPPING(3);

    private final int value;
    private static Map<Integer, BreakType> imap;

    private BreakType(int val) {
        this.value = val;
    }

    public int getValue() {
        return this.value;
    }

    public static BreakType valueOf(int type2) {
        BreakType bType = imap.get(new Integer(type2));
        if (bType == null) {
            throw new IllegalArgumentException("Unknown break type: " + type2);
        }
        return bType;
    }

    static {
        imap = new HashMap<Integer, BreakType>();
        for (BreakType p : BreakType.values()) {
            imap.put(new Integer(p.getValue()), p);
        }
    }
}

