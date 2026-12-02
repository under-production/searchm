/*
 * Decompiled with CFR 0.152.
 */
package com.google.common.util.concurrent;

import com.google.common.util.concurrent.ForwardingExecutorService;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import java.util.concurrent.Callable;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public abstract class ForwardingListeningExecutorService
extends ForwardingExecutorService
implements ListeningExecutorService {
    protected ForwardingListeningExecutorService() {
    }

    @Override
    protected abstract ListeningExecutorService delegate();

    @Override
    public <T> ListenableFuture<T> submit(Callable<T> task2) {
        return this.delegate().submit(task2);
    }

    @Override
    public ListenableFuture<?> submit(Runnable task2) {
        return this.delegate().submit(task2);
    }

    @Override
    public <T> ListenableFuture<T> submit(Runnable task2, T result) {
        return this.delegate().submit(task2, result);
    }
}

