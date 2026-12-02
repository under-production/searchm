/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public enum FontCharset {
    ANSI(0),
    DEFAULT(1),
    SYMBOL(2),
    MAC(77),
    SHIFTJIS(128),
    HANGEUL(129),
    JOHAB(130),
    GB2312(134),
    CHINESEBIG5(136),
    GREEK(161),
    TURKISH(162),
    VIETNAMESE(163),
    HEBREW(177),
    ARABIC(178),
    BALTIC(186),
    RUSSIAN(204),
    THAI(222),
    EASTEUROPE(238),
    OEM(255);

    private int charset;
    private static FontCharset[] _table;

    private FontCharset(int value) {
        this.charset = value;
    }

    public int getValue() {
        return this.charset;
    }

    public static FontCharset valueOf(int value) {
        if (value >= _table.length) {
            return null;
        }
        return _table[value];
    }

    static {
        _table = new FontCharset[256];
        FontCharset[] arr$ = FontCharset.values();
        int len$ = arr$.length;
        for (int i$ = 0; i$ < len$; ++i$) {
            FontCharset c;
            FontCharset._table[c.getValue()] = c = arr$[i$];
        }
    }
}

