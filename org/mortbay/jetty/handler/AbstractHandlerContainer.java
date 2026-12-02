/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.handler;

import org.mortbay.jetty.Handler;
import org.mortbay.jetty.HandlerContainer;
import org.mortbay.jetty.handler.AbstractHandler;
import org.mortbay.util.LazyList;

public abstract class AbstractHandlerContainer
extends AbstractHandler
implements HandlerContainer {
    public Handler[] getChildHandlers() {
        Object list = this.expandChildren(null, null);
        return (Handler[])LazyList.toArray(list, Handler.class);
    }

    public Handler[] getChildHandlersByClass(Class byclass) {
        Object list = this.expandChildren(null, byclass);
        return (Handler[])LazyList.toArray(list, Handler.class);
    }

    public Handler getChildHandlerByClass(Class byclass) {
        Object list = this.expandChildren(null, byclass);
        if (list == null) {
            return null;
        }
        return (Handler)LazyList.get(list, 0);
    }

    protected Object expandChildren(Object list, Class byClass) {
        return list;
    }

    protected Object expandHandler(Handler handler, Object list, Class byClass) {
        if (handler == null) {
            return list;
        }
        if (handler != null && (byClass == null || byClass.isAssignableFrom(handler.getClass()))) {
            list = LazyList.add(list, handler);
        }
        if (handler instanceof AbstractHandlerContainer) {
            list = ((AbstractHandlerContainer)handler).expandChildren(list, byClass);
        } else if (handler instanceof HandlerContainer) {
            HandlerContainer container = (HandlerContainer)((Object)handler);
            Object[] handlers = byClass == null ? container.getChildHandlers() : container.getChildHandlersByClass(byClass);
            list = LazyList.addArray(list, handlers);
        }
        return list;
    }
}

