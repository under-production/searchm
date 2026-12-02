/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.util.ajax;

import org.mortbay.log.Log;
import org.mortbay.util.ajax.Continuation;

public class WaitingContinuation
implements Continuation {
    Object _mutex;
    Object _object;
    boolean _new = true;
    boolean _resumed = false;
    boolean _pending = false;

    public WaitingContinuation() {
        this._mutex = this;
    }

    public WaitingContinuation(Object mutex) {
        this._mutex = mutex == null ? this : mutex;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void resume() {
        Object object = this._mutex;
        synchronized (object) {
            this._resumed = true;
            this._mutex.notify();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void reset() {
        Object object = this._mutex;
        synchronized (object) {
            this._resumed = false;
            this._pending = false;
            this._mutex.notify();
        }
    }

    public boolean isNew() {
        return this._new;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public boolean suspend(long timeout) {
        Object object = this._mutex;
        synchronized (object) {
            void var4_6;
            this._new = false;
            this._pending = true;
            try {
                boolean result;
                block8: {
                    try {
                        if (this._resumed || timeout < 0L) break block8;
                        if (timeout == 0L) {
                            this._mutex.wait();
                            break block8;
                        }
                        if (timeout <= 0L) break block8;
                        this._mutex.wait(timeout);
                    }
                    catch (InterruptedException e) {
                        Log.ignore(e);
                        Object var7_4 = null;
                        result = this._resumed;
                        this._resumed = false;
                        this._pending = false;
                    }
                }
                Object var7_3 = null;
                result = this._resumed;
                this._resumed = false;
                this._pending = false;
            }
            catch (Throwable throwable) {
                Object var7_5 = null;
                boolean result = this._resumed;
                this._resumed = false;
                this._pending = false;
                throw throwable;
            }
            return (boolean)var4_6;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isPending() {
        Object object = this._mutex;
        synchronized (object) {
            return this._pending;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isResumed() {
        Object object = this._mutex;
        synchronized (object) {
            return this._resumed;
        }
    }

    public Object getObject() {
        return this._object;
    }

    public void setObject(Object object) {
        this._object = object;
    }

    public Object getMutex() {
        return this._mutex;
    }

    public void setMutex(Object mutex) {
        if (this._pending && mutex != this._mutex) {
            throw new IllegalStateException();
        }
        this._mutex = mutex == null ? this : mutex;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public String toString() {
        WaitingContinuation waitingContinuation = this;
        synchronized (waitingContinuation) {
            return "WaitingContinuation@" + this.hashCode() + (this._new ? ",new" : "") + (this._pending ? ",pending" : "") + (this._resumed ? ",resumed" : "");
        }
    }
}

