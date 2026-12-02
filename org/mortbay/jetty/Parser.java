/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import java.io.IOException;

public interface Parser {
    public void reset(boolean var1);

    public boolean isComplete();

    public long parseAvailable() throws IOException;

    public boolean isMoreInBuffer() throws IOException;

    public boolean isIdle();
}

