/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.thread;

import org.mortbay.log.Log;

public class Timeout {
    private Object _lock;
    private long _duration;
    private volatile long _now = System.currentTimeMillis();
    private Task _head = new Task();

    public Timeout() {
        this._lock = new Object();
        this._head._timeout = this;
    }

    public Timeout(Object lock) {
        this._lock = lock;
        this._head._timeout = this;
    }

    public long getDuration() {
        return this._duration;
    }

    public void setDuration(long duration) {
        this._duration = duration;
    }

    public long setNow() {
        this._now = System.currentTimeMillis();
        return this._now;
    }

    public long getNow() {
        return this._now;
    }

    public void setNow(long now) {
        this._now = now;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Task expired() {
        long now = this._now;
        Object object = this._lock;
        synchronized (object) {
            long _expiry = now - this._duration;
            if (this._head._next != this._head) {
                Task task2 = this._head._next;
                if (task2._timestamp > _expiry) {
                    return null;
                }
                task2.unlink();
                task2._expired = true;
                return task2;
            }
            return null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void tick() {
        long expiry = this._now - this._duration;
        Task task2 = null;
        block5: while (true) {
            try {
                while (true) {
                    Object object = this._lock;
                    synchronized (object) {
                        task2 = this._head._next;
                        if (task2 == this._head || task2._timestamp > expiry) {
                            break block5;
                        }
                        task2.unlink();
                        task2._expired = true;
                        task2.expire();
                    }
                    task2.expired();
                }
            }
            catch (Throwable th) {
                Log.warn("EXCEPTION ", th);
                continue;
            }
            break;
        }
    }

    public void tick(long now) {
        this._now = now;
        this.tick();
    }

    public void schedule(Task task2) {
        this.schedule(task2, 0L);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void schedule(Task task2, long delay) {
        Object object = this._lock;
        synchronized (object) {
            if (task2._timestamp != 0L) {
                task2.unlink();
                task2._timestamp = 0L;
            }
            task2._timeout = this;
            task2._expired = false;
            task2._delay = delay;
            task2._timestamp = this._now + delay;
            Task last = this._head._prev;
            while (last != this._head && last._timestamp > task2._timestamp) {
                last = last._prev;
            }
            last.link(task2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void cancelAll() {
        Object object = this._lock;
        synchronized (object) {
            this._head._next = this._head._prev = this._head;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean isEmpty() {
        Object object = this._lock;
        synchronized (object) {
            return this._head._next == this._head;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public long getTimeToNext() {
        Object object = this._lock;
        synchronized (object) {
            if (this._head._next == this._head) {
                return -1L;
            }
            long to_next = this._duration + this._head._next._timestamp - this._now;
            long l = to_next < 0L ? 0L : to_next;
            return l;
        }
    }

    public String toString() {
        StringBuffer buf = new StringBuffer();
        buf.append(super.toString());
        Task task2 = this._head._next;
        while (task2 != this._head) {
            buf.append("-->");
            buf.append(task2);
            task2 = task2._next;
        }
        return buf.toString();
    }

    public static class Task {
        Task _next = this._prev = this;
        Task _prev;
        Timeout _timeout;
        long _delay;
        long _timestamp = 0L;
        boolean _expired = false;

        public long getTimestamp() {
            return this._timestamp;
        }

        public long getAge() {
            long now;
            Timeout t = this._timeout;
            if (t != null && (now = t._now) != 0L && this._timestamp != 0L) {
                return now - this._timestamp;
            }
            return 0L;
        }

        private void unlink() {
            this._next._prev = this._prev;
            this._prev._next = this._next;
            this._next = this._prev = this;
            this._expired = false;
        }

        private void link(Task task2) {
            Task next_next = this._next;
            this._next._prev = task2;
            this._next = task2;
            this._next._next = next_next;
            this._next._prev = this;
        }

        public void schedule(Timeout timer) {
            timer.schedule(this);
        }

        public void schedule(Timeout timer, long delay) {
            timer.schedule(this, delay);
        }

        public void reschedule() {
            Timeout timeout = this._timeout;
            if (timeout != null) {
                timeout.schedule(this, this._delay);
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void cancel() {
            Timeout timeout = this._timeout;
            if (timeout != null) {
                Object object = timeout._lock;
                synchronized (object) {
                    this.unlink();
                    this._timestamp = 0L;
                }
            }
        }

        public boolean isExpired() {
            return this._expired;
        }

        public boolean isScheduled() {
            return this._next != this;
        }

        public void expire() {
        }

        public void expired() {
        }
    }
}

