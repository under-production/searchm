/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.nio;

import org.mortbay.io.AbstractBuffer;
import org.mortbay.io.Buffer;
import org.mortbay.io.nio.DirectNIOBuffer;
import org.mortbay.io.nio.IndirectNIOBuffer;
import org.mortbay.jetty.AbstractConnector;
import org.mortbay.jetty.nio.NIOConnector;

public abstract class AbstractNIOConnector
extends AbstractConnector
implements NIOConnector {
    private boolean _useDirectBuffers = true;

    public boolean getUseDirectBuffers() {
        return this._useDirectBuffers;
    }

    public void setUseDirectBuffers(boolean direct) {
        this._useDirectBuffers = direct;
    }

    protected Buffer newBuffer(int size) {
        AbstractBuffer buf = null;
        buf = size == this.getHeaderBufferSize() ? new IndirectNIOBuffer(size) : (this._useDirectBuffers ? new DirectNIOBuffer(size) : new IndirectNIOBuffer(size));
        return buf;
    }
}

