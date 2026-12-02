/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.filesystem;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentEntry;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import org.apache.poi.poifs.filesystem.DocumentNode;
import org.apache.poi.poifs.filesystem.NPOIFSDocument;
import org.apache.poi.poifs.property.DocumentProperty;
import org.apache.poi.util.LittleEndian;

public final class NDocumentInputStream
extends DocumentInputStream {
    private int _current_offset;
    private int _current_block_count;
    private int _marked_offset;
    private int _marked_offset_count;
    private int _document_size;
    private boolean _closed;
    private NPOIFSDocument _document;
    private Iterator<ByteBuffer> _data;
    private ByteBuffer _buffer;

    public NDocumentInputStream(DocumentEntry document) throws IOException {
        if (!(document instanceof DocumentNode)) {
            throw new IOException("Cannot open internal document storage, " + document + " not a Document Node");
        }
        this._current_offset = 0;
        this._current_block_count = 0;
        this._marked_offset = 0;
        this._marked_offset_count = 0;
        this._document_size = document.getSize();
        this._closed = false;
        DocumentNode doc = (DocumentNode)document;
        DocumentProperty property = (DocumentProperty)doc.getProperty();
        this._document = new NPOIFSDocument(property, ((DirectoryNode)doc.getParent()).getNFileSystem());
        this._data = this._document.getBlockIterator();
    }

    public NDocumentInputStream(NPOIFSDocument document) {
        this._current_offset = 0;
        this._current_block_count = 0;
        this._marked_offset = 0;
        this._marked_offset_count = 0;
        this._document_size = document.getSize();
        this._closed = false;
        this._document = document;
        this._data = this._document.getBlockIterator();
    }

    public int available() {
        if (this._closed) {
            throw new IllegalStateException("cannot perform requested operation on a closed stream");
        }
        return this._document_size - this._current_offset;
    }

    public void close() {
        this._closed = true;
    }

    public void mark(int ignoredReadlimit) {
        this._marked_offset = this._current_offset;
        this._marked_offset_count = Math.max(0, this._current_block_count - 1);
    }

    public int read() throws IOException {
        this.dieIfClosed();
        if (this.atEOD()) {
            return -1;
        }
        byte[] b = new byte[1];
        int result = this.read(b, 0, 1);
        if (result >= 0) {
            if (b[0] < 0) {
                return b[0] + 256;
            }
            return b[0];
        }
        return result;
    }

    public int read(byte[] b, int off, int len) throws IOException {
        this.dieIfClosed();
        if (b == null) {
            throw new IllegalArgumentException("buffer must not be null");
        }
        if (off < 0 || len < 0 || b.length < off + len) {
            throw new IndexOutOfBoundsException("can't read past buffer boundaries");
        }
        if (len == 0) {
            return 0;
        }
        if (this.atEOD()) {
            return -1;
        }
        int limit = Math.min(this.available(), len);
        this.readFully(b, off, limit);
        return limit;
    }

    public void reset() {
        if (this._marked_offset == 0 && this._marked_offset_count == 0) {
            this._current_block_count = this._marked_offset_count;
            this._current_offset = this._marked_offset;
            this._data = this._document.getBlockIterator();
            this._buffer = null;
            return;
        }
        this._data = this._document.getBlockIterator();
        this._current_offset = 0;
        for (int i = 0; i < this._marked_offset_count; ++i) {
            this._buffer = this._data.next();
            this._current_offset += this._buffer.remaining();
        }
        this._current_block_count = this._marked_offset_count;
        if (this._current_offset != this._marked_offset) {
            this._buffer = this._data.next();
            ++this._current_block_count;
            int skipBy = this._marked_offset - this._current_offset;
            this._buffer.position(this._buffer.position() + skipBy);
        }
        this._current_offset = this._marked_offset;
    }

    public long skip(long n) throws IOException {
        this.dieIfClosed();
        if (n < 0L) {
            return 0L;
        }
        int new_offset = this._current_offset + (int)n;
        if (new_offset < this._current_offset) {
            new_offset = this._document_size;
        } else if (new_offset > this._document_size) {
            new_offset = this._document_size;
        }
        long rval = new_offset - this._current_offset;
        byte[] skip = new byte[(int)rval];
        this.readFully(skip);
        return rval;
    }

    private void dieIfClosed() throws IOException {
        if (this._closed) {
            throw new IOException("cannot perform requested operation on a closed stream");
        }
    }

    private boolean atEOD() {
        return this._current_offset == this._document_size;
    }

    private void checkAvaliable(int requestedSize) {
        if (this._closed) {
            throw new IllegalStateException("cannot perform requested operation on a closed stream");
        }
        if (requestedSize > this._document_size - this._current_offset) {
            throw new RuntimeException("Buffer underrun - requested " + requestedSize + " bytes but " + (this._document_size - this._current_offset) + " was available");
        }
    }

    public void readFully(byte[] buf, int off, int len) {
        int limit;
        this.checkAvaliable(len);
        for (int read = 0; read < len; read += limit) {
            if (this._buffer == null || this._buffer.remaining() == 0) {
                ++this._current_block_count;
                this._buffer = this._data.next();
            }
            limit = Math.min(len - read, this._buffer.remaining());
            this._buffer.get(buf, off + read, limit);
            this._current_offset += limit;
        }
    }

    public byte readByte() {
        return (byte)this.readUByte();
    }

    public double readDouble() {
        return Double.longBitsToDouble(this.readLong());
    }

    public long readLong() {
        this.checkAvaliable(8);
        byte[] data2 = new byte[8];
        this.readFully(data2, 0, 8);
        return LittleEndian.getLong(data2, 0);
    }

    public short readShort() {
        this.checkAvaliable(2);
        byte[] data2 = new byte[2];
        this.readFully(data2, 0, 2);
        return LittleEndian.getShort(data2);
    }

    public int readInt() {
        this.checkAvaliable(4);
        byte[] data2 = new byte[4];
        this.readFully(data2, 0, 4);
        return LittleEndian.getInt(data2);
    }

    public int readUShort() {
        this.checkAvaliable(2);
        byte[] data2 = new byte[2];
        this.readFully(data2, 0, 2);
        return LittleEndian.getUShort(data2);
    }

    public int readUByte() {
        this.checkAvaliable(1);
        byte[] data2 = new byte[1];
        this.readFully(data2, 0, 1);
        if (data2[0] >= 0) {
            return data2[0];
        }
        return data2[0] + 256;
    }
}

