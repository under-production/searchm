/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.log;

import org.mortbay.log.Logger;
import org.slf4j.LoggerFactory;

public class Slf4jLog
implements Logger {
    private org.slf4j.Logger logger;

    public Slf4jLog() throws Exception {
        this("org.mortbay.log");
    }

    public Slf4jLog(String name) {
        this.logger = LoggerFactory.getLogger(name);
    }

    public void debug(String msg, Object arg0, Object arg1) {
        this.logger.debug(msg, arg0, arg1);
    }

    public void debug(String msg, Throwable th) {
        this.logger.debug(msg, th);
    }

    public boolean isDebugEnabled() {
        return this.logger.isDebugEnabled();
    }

    public void info(String msg, Object arg0, Object arg1) {
        this.logger.info(msg, arg0, arg1);
    }

    public void warn(String msg, Object arg0, Object arg1) {
        this.logger.warn(msg, arg0, arg1);
    }

    public void warn(String msg, Throwable th) {
        if (th instanceof RuntimeException || th instanceof Error) {
            this.logger.error(msg, th);
        } else {
            this.logger.warn(msg, th);
        }
    }

    public Logger getLogger(String name) {
        return new Slf4jLog(name);
    }

    public String toString() {
        return this.logger.toString();
    }

    public void setDebugEnabled(boolean enabled) {
        this.warn("setDebugEnabled not implemented", null, null);
    }
}

