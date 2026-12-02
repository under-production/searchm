/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public interface Buffer
extends Cloneable {
    public static final int IMMUTABLE = 0;
    public static final int READONLY = 1;
    public static final int READWRITE = 2;
    public static final boolean VOLATILE = true;
    public static final boolean NON_VOLATILE = false;

    public byte[] array();

    public byte[] asArray();

    public Buffer buffer();

    public Buffer asNonVolatileBuffer();

    public Buffer asReadOnlyBuffer();

    public Buffer asImmutableBuffer();

    public Buffer asMutableBuffer();

    public int capacity();

    public int space();

    public void clear();

    public void compact();

    public byte get();

    public int get(byte[] var1, int var2, int var3);

    public Buffer get(int var1);

    public int getIndex();

    public boolean hasContent();

    public boolean equalsIgnoreCase(Buffer var1);

    public boolean isImmutable();

    public boolean isReadOnly();

    public boolean isVolatile();

    public int length();

    public void mark();

    public void mark(int var1);

    public int markIndex();

    public byte peek();

    public byte peek(int var1);

    public Buffer peek(int var1, int var2);

    public int peek(int var1, byte[] var2, int var3, int var4);

    public int poke(int var1, Buffer var2);

    public void poke(int var1, byte var2);

    public int poke(int var1, byte[] var2, int var3, int var4);

    public int put(Buffer var1);

    public void put(byte var1);

    public int put(byte[] var1, int var2, int var3);

    public int put(byte[] var1);

    public int putIndex();

    public void reset();

    public void setGetIndex(int var1);

    public void setMarkIndex(int var1);

    public void setPutIndex(int var1);

    public int skip(int var1);

    public Buffer slice();

    public Buffer sliceFromMark();

    public Buffer sliceFromMark(int var1);

    public String toDetailString();

    public void writeTo(OutputStream var1) throws IOException;

    public int readFrom(InputStream var1, int var2) throws IOException;

    public static interface CaseInsensitve {
    }
}

