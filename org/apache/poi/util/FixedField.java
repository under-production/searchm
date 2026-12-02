/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.util;

import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.util.LittleEndian;

public interface FixedField {
    public void readFromBytes(byte[] var1) throws ArrayIndexOutOfBoundsException;

    public void readFromStream(InputStream var1) throws IOException, LittleEndian.BufferUnderrunException;

    public void writeToBytes(byte[] var1) throws ArrayIndexOutOfBoundsException;

    public String toString();
}

