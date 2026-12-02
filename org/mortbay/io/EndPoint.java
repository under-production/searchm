/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.io;

import java.io.IOException;
import org.mortbay.io.Buffer;

public interface EndPoint {
    public void shutdownOutput() throws IOException;

    public void close() throws IOException;

    public int fill(Buffer var1) throws IOException;

    public int flush(Buffer var1) throws IOException;

    public int flush(Buffer var1, Buffer var2, Buffer var3) throws IOException;

    public String getLocalAddr();

    public String getLocalHost();

    public int getLocalPort();

    public String getRemoteAddr();

    public String getRemoteHost();

    public int getRemotePort();

    public boolean isBlocking();

    public boolean isBufferred();

    public boolean blockReadable(long var1) throws IOException;

    public boolean blockWritable(long var1) throws IOException;

    public boolean isOpen();

    public Object getTransport();

    public boolean isBufferingInput();

    public boolean isBufferingOutput();

    public void flush() throws IOException;
}

