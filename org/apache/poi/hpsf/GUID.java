/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

@Internal
class GUID {
    static final int SIZE = 16;
    private int _data1;
    private short _data2;
    private short _data3;
    private long _data4;

    GUID(byte[] data2, int offset) {
        this._data1 = LittleEndian.getInt(data2, offset + 0);
        this._data2 = LittleEndian.getShort(data2, offset + 4);
        this._data3 = LittleEndian.getShort(data2, offset + 6);
        this._data4 = LittleEndian.getLong(data2, offset + 8);
    }
}

