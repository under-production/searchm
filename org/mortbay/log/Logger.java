/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.log;

public interface Logger {
    public boolean isDebugEnabled();

    public void setDebugEnabled(boolean var1);

    public void info(String var1, Object var2, Object var3);

    public void debug(String var1, Throwable var2);

    public void debug(String var1, Object var2, Object var3);

    public void warn(String var1, Object var2, Object var3);

    public void warn(String var1, Throwable var2);

    public Logger getLogger(String var1);
}

