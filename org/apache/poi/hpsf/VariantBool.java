/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

@Internal
class VariantBool {
    private static final POILogger logger = POILogFactory.getLogger(VariantBool.class);
    static final int SIZE = 2;
    private boolean _value;

    VariantBool(byte[] data2, int offset) {
        short value = LittleEndian.getShort(data2, offset);
        if (value == 0) {
            this._value = false;
            return;
        }
        if (value == 65535) {
            this._value = true;
            return;
        }
        logger.log(5, (Object)"VARIANT_BOOL value '", (Object)value, "' is incorrect");
        this._value = value != 0;
    }

    boolean getValue() {
        return this._value;
    }

    void setValue(boolean value) {
        this._value = value;
    }
}

