/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import org.apache.poi.hpsf.CodePageString;
import org.apache.poi.util.Internal;

@Internal
class IndirectPropertyName {
    private CodePageString _value;

    IndirectPropertyName(byte[] data2, int offset) {
        this._value = new CodePageString(data2, offset);
    }

    int getSize() {
        return this._value.getSize();
    }
}

