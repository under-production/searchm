/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

@Internal
class Blob {
    private byte[] _value;

    Blob(byte[] data2, int offset) {
        int size = LittleEndian.getInt(data2, offset);
        if (size == 0) {
            this._value = new byte[0];
            return;
        }
        this._value = LittleEndian.getByteArray(data2, offset + 4, size);
    }

    int getSize() {
        return 4 + this._value.length;
    }
}

