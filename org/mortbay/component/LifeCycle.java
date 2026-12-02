/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.component;

import java.util.EventListener;

public interface LifeCycle {
    public void start() throws Exception;

    public void stop() throws Exception;

    public boolean isRunning();

    public boolean isStarted();

    public boolean isStarting();

    public boolean isStopping();

    public boolean isStopped();

    public boolean isFailed();

    public void addLifeCycleListener(Listener var1);

    public void removeLifeCycleListener(Listener var1);

    public static interface Listener
    extends EventListener {
        public void lifeCycleStarting(LifeCycle var1);

        public void lifeCycleStarted(LifeCycle var1);

        public void lifeCycleFailure(LifeCycle var1, Throwable var2);

        public void lifeCycleStopping(LifeCycle var1);

        public void lifeCycleStopped(LifeCycle var1);
    }
}

