/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.thread;

public interface ThreadPool {
    public boolean dispatch(Runnable var1);

    public void join() throws InterruptedException;

    public int getThreads();

    public int getIdleThreads();

    public boolean isLowOnThreads();
}

