/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum FontFamily {
    NOT_APPLICABLE(0),
    ROMAN(1),
    SWISS(2),
    MODERN(3),
    SCRIPT(4),
    DECORATIVE(5);

    private int family;
    private static FontFamily[] _table;

    private FontFamily(int value) {
        this.family = value;
    }

    public int getValue() {
        return this.family;
    }

    public static FontFamily valueOf(int family) {
        return _table[family];
    }

    static {
        _table = new FontFamily[6];
        FontFamily[] arr$ = FontFamily.values();
        int len$ = arr$.length;
        for (int i$ = 0; i$ < len$; ++i$) {
            FontFamily c;
            FontFamily._table[c.getValue()] = c = arr$[i$];
        }
    }
}

