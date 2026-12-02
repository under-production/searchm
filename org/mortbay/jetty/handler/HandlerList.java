/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.mortbay.jetty.Handler;
import org.mortbay.jetty.HttpConnection;
import org.mortbay.jetty.Request;
import org.mortbay.jetty.handler.HandlerCollection;

public class HandlerList
extends HandlerCollection {
    public void handle(String target, HttpServletRequest request, HttpServletResponse response, int dispatch) throws IOException, ServletException {
        Handler[] handlers = this.getHandlers();
        if (handlers != null && this.isStarted()) {
            Request base_request = HttpConnection.getCurrentConnection().getRequest();
            for (int i = 0; i < handlers.length; ++i) {
                handlers[i].handle(target, request, response, dispatch);
                if (!base_request.isHandled()) continue;
                return;
            }
        }
    }
}

