/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.io;

import java.io.IOException;

public interface Connection {
    public void handle() throws IOException;

    public boolean isIdle();
}

