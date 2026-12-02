/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import java.io.IOException;
import org.mortbay.io.Buffer;
import org.mortbay.jetty.HttpFields;

public interface Generator {
    public static final boolean LAST = true;
    public static final boolean MORE = false;

    public void addContent(Buffer var1, boolean var2) throws IOException;

    public boolean addContent(byte var1) throws IOException;

    public void complete() throws IOException;

    public void completeHeader(HttpFields var1, boolean var2) throws IOException;

    public long flush() throws IOException;

    public int getContentBufferSize();

    public long getContentWritten();

    public boolean isContentWritten();

    public void increaseContentBufferSize(int var1);

    public boolean isBufferFull();

    public boolean isCommitted();

    public boolean isComplete();

    public boolean isPersistent();

    public void reset(boolean var1);

    public void resetBuffer();

    public void sendError(int var1, String var2, String var3, boolean var4) throws IOException;

    public void setHead(boolean var1);

    public void setRequest(String var1, String var2);

    public void setResponse(int var1, String var2);

    public void setSendServerVersion(boolean var1);

    public void setVersion(int var1);

    public boolean isIdle();

    public void setContentLength(long var1);

    public void setPersistent(boolean var1);
}

