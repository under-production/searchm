/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.util;

import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.util.FixedField;
import org.apache.poi.util.LittleEndian;

public class LongField
implements FixedField {
    private long _value;
    private final int _offset;

    public LongField(int offset) throws ArrayIndexOutOfBoundsException {
        if (offset < 0) {
            throw new ArrayIndexOutOfBoundsException("Illegal offset: " + offset);
        }
        this._offset = offset;
    }

    public LongField(int offset, long value) throws ArrayIndexOutOfBoundsException {
        this(offset);
        this.set(value);
    }

    public LongField(int offset, byte[] data2) throws ArrayIndexOutOfBoundsException {
        this(offset);
        this.readFromBytes(data2);
    }

    public LongField(int offset, long value, byte[] data2) throws ArrayIndexOutOfBoundsException {
        this(offset);
        this.set(value, data2);
    }

    public long get() {
        return this._value;
    }

    public void set(long value) {
        this._value = value;
    }

    public void set(long value, byte[] data2) throws ArrayIndexOutOfBoundsException {
        this._value = value;
        this.writeToBytes(data2);
    }

    public void readFromBytes(byte[] data2) throws ArrayIndexOutOfBoundsException {
        this._value = LittleEndian.getLong(data2, this._offset);
    }

    public void readFromStream(InputStream stream) throws IOException, LittleEndian.BufferUnderrunException {
        this._value = LittleEndian.readLong(stream);
    }

    public void writeToBytes(byte[] data2) throws ArrayIndexOutOfBoundsException {
        LittleEndian.putLong(data2, this._offset, this._value);
    }

    public String toString() {
        return String.valueOf(this._value);
    }
}

