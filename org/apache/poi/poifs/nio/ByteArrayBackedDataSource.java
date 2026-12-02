/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.nio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import org.apache.poi.poifs.nio.DataSource;

public class ByteArrayBackedDataSource
extends DataSource {
    private byte[] buffer;
    private long size;

    public ByteArrayBackedDataSource(byte[] data2, int size) {
        this.buffer = data2;
        this.size = size;
    }

    public ByteArrayBackedDataSource(byte[] data2) {
        this(data2, data2.length);
    }

    public ByteBuffer read(int length, long position) {
        if (position >= this.size) {
            throw new IndexOutOfBoundsException("Unable to read " + length + " bytes from " + position + " in stream of length " + this.size);
        }
        int toRead = (int)Math.min((long)length, this.size - position);
        return ByteBuffer.wrap(this.buffer, (int)position, toRead);
    }

    public void write(ByteBuffer src, long position) {
        long endPosition = position + (long)src.capacity();
        if (endPosition > (long)this.buffer.length) {
            this.extend(endPosition);
        }
        src.get(this.buffer, (int)position, src.capacity());
        if (endPosition > this.size) {
            this.size = endPosition;
        }
    }

    private void extend(long length) {
        long difference = length - (long)this.buffer.length;
        if ((double)difference < (double)this.buffer.length * 0.25) {
            difference = (long)((double)this.buffer.length * 0.25);
        }
        if (difference < 4096L) {
            difference = 4096L;
        }
        byte[] nb = new byte[(int)(difference + (long)this.buffer.length)];
        System.arraycopy(this.buffer, 0, nb, 0, (int)this.size);
        this.buffer = nb;
    }

    public void copyTo(OutputStream stream) throws IOException {
        stream.write(this.buffer, 0, (int)this.size);
    }

    public long size() {
        return this.size;
    }

    public void close() {
        this.buffer = null;
        this.size = -1L;
    }
}

