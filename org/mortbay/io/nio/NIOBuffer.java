/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.io.nio;

import java.nio.ByteBuffer;
import org.mortbay.io.Buffer;

public interface NIOBuffer
extends Buffer {
    public ByteBuffer getByteBuffer();

    public boolean isDirect();
}

