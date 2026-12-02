/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.io;

import org.mortbay.io.Buffer;
import org.mortbay.io.Buffers;
import org.mortbay.io.ByteArrayBuffer;

public class SimpleBuffers
implements Buffers {
    Buffer[] _buffers;

    public SimpleBuffers(Buffer[] buffers) {
        this._buffers = buffers;
    }

    public Buffer getBuffer(int size) {
        if (this._buffers != null) {
            for (int i = 0; i < this._buffers.length; ++i) {
                if (this._buffers[i] == null || this._buffers[i].capacity() != size) continue;
                Buffer b = this._buffers[i];
                this._buffers[i] = null;
                return b;
            }
        }
        return new ByteArrayBuffer(size);
    }

    public void returnBuffer(Buffer buffer) {
        buffer.clear();
        if (this._buffers != null) {
            for (int i = 0; i < this._buffers.length; ++i) {
                if (this._buffers[i] != null) continue;
                this._buffers[i] = buffer;
            }
        }
    }
}

