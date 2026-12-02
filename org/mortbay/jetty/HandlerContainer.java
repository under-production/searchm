/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import org.mortbay.component.LifeCycle;
import org.mortbay.jetty.Handler;

public interface HandlerContainer
extends LifeCycle {
    public void addHandler(Handler var1);

    public void removeHandler(Handler var1);

    public Handler[] getChildHandlers();

    public Handler[] getChildHandlersByClass(Class var1);

    public Handler getChildHandlerByClass(Class var1);
}

