/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum PrintOrientation {
    DEFAULT(1),
    PORTRAIT(2),
    LANDSCAPE(3);

    private int orientation;
    private static PrintOrientation[] _table;

    private PrintOrientation(int orientation) {
        this.orientation = orientation;
    }

    public int getValue() {
        return this.orientation;
    }

    public static PrintOrientation valueOf(int value) {
        return _table[value];
    }

    static {
        _table = new PrintOrientation[4];
        PrintOrientation[] arr$ = PrintOrientation.values();
        int len$ = arr$.length;
        for (int i$ = 0; i$ < len$; ++i$) {
            PrintOrientation c;
            PrintOrientation._table[c.getValue()] = c = arr$[i$];
        }
    }
}

