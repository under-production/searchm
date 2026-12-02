/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

public class WriterOutputStream
extends OutputStream {
    protected Writer _writer;
    protected String _encoding;
    private byte[] _buf = new byte[1];

    public WriterOutputStream(Writer writer, String encoding) {
        this._writer = writer;
        this._encoding = encoding;
    }

    public WriterOutputStream(Writer writer) {
        this._writer = writer;
    }

    public void close() throws IOException {
        this._writer.close();
        this._writer = null;
        this._encoding = null;
    }

    public void flush() throws IOException {
        this._writer.flush();
    }

    public void write(byte[] b) throws IOException {
        if (this._encoding == null) {
            this._writer.write(new String(b));
        } else {
            this._writer.write(new String(b, this._encoding));
        }
    }

    public void write(byte[] b, int off, int len) throws IOException {
        if (this._encoding == null) {
            this._writer.write(new String(b, off, len));
        } else {
            this._writer.write(new String(b, off, len, this._encoding));
        }
    }

    public synchronized void write(int b) throws IOException {
        this._buf[0] = (byte)b;
        this.write(this._buf);
    }
}

