/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.util.ajax;

import javax.servlet.http.HttpServletRequest;
import org.mortbay.util.ajax.Continuation;
import org.mortbay.util.ajax.WaitingContinuation;

public class ContinuationSupport {
    public static Continuation getContinuation(HttpServletRequest request, Object lock) {
        Continuation continuation2 = (Continuation)request.getAttribute("org.mortbay.jetty.ajax.Continuation");
        if (continuation2 == null) {
            continuation2 = new WaitingContinuation(lock);
        } else if (continuation2 instanceof WaitingContinuation && lock != null) {
            ((WaitingContinuation)continuation2).setMutex(lock);
        }
        return continuation2;
    }
}

