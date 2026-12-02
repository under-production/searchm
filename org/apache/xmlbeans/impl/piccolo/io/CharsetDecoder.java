/*
 * Decompiled with CFR 0.152.
 */
package org.apache.xmlbeans.impl.piccolo.io;

import java.io.CharConversionException;

public interface CharsetDecoder {
    public int minBytesPerChar();

    public int maxBytesPerChar();

    public void decode(byte[] var1, int var2, int var3, char[] var4, int var5, int var6, int[] var7) throws CharConversionException;

    public CharsetDecoder newCharsetDecoder();

    public void reset();
}

