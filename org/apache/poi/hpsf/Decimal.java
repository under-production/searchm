/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

@Internal
class Decimal {
    static final int SIZE = 16;
    private short field_1_wReserved;
    private byte field_2_scale;
    private byte field_3_sign;
    private int field_4_hi32;
    private long field_5_lo64;

    Decimal(byte[] data2, int startOffset) {
        int offset = startOffset;
        this.field_1_wReserved = LittleEndian.getShort(data2, offset);
        this.field_2_scale = data2[offset += 2];
        this.field_3_sign = data2[++offset];
        this.field_4_hi32 = LittleEndian.getInt(data2, ++offset);
        this.field_5_lo64 = LittleEndian.getLong(data2, offset += 4);
        offset += 8;
    }
}

