/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import org.mortbay.component.LifeCycle;
import org.mortbay.jetty.Request;
import org.mortbay.jetty.Response;

public interface RequestLog
extends LifeCycle {
    public void log(Request var1, Response var2);
}

