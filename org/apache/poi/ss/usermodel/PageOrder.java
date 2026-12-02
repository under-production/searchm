/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum PageOrder {
    DOWN_THEN_OVER(1),
    OVER_THEN_DOWN(2);

    private int order;
    private static PageOrder[] _table;

    private PageOrder(int order) {
        this.order = order;
    }

    public int getValue() {
        return this.order;
    }

    public static PageOrder valueOf(int value) {
        return _table[value];
    }

    static {
        _table = new PageOrder[3];
        PageOrder[] arr$ = PageOrder.values();
        int len$ = arr$.length;
        for (int i$ = 0; i$ < len$; ++i$) {
            PageOrder c;
            PageOrder._table[c.getValue()] = c = arr$[i$];
        }
    }
}

