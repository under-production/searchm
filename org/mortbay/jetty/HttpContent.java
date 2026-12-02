/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import java.io.IOException;
import java.io.InputStream;
import org.mortbay.io.Buffer;
import org.mortbay.resource.Resource;

public interface HttpContent {
    public Buffer getContentType();

    public Buffer getLastModified();

    public Buffer getBuffer();

    public Resource getResource();

    public long getContentLength();

    public InputStream getInputStream() throws IOException;

    public void release();
}

