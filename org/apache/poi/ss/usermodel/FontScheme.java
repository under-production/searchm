/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum FontScheme {
    NONE(1),
    MAJOR(2),
    MINOR(3);

    private int value;
    private static FontScheme[] _table;

    private FontScheme(int val) {
        this.value = val;
    }

    public int getValue() {
        return this.value;
    }

    public static FontScheme valueOf(int value) {
        return _table[value];
    }

    static {
        _table = new FontScheme[4];
        FontScheme[] arr$ = FontScheme.values();
        int len$ = arr$.length;
        for (int i$ = 0; i$ < len$; ++i$) {
            FontScheme c;
            FontScheme._table[c.getValue()] = c = arr$[i$];
        }
    }
}

