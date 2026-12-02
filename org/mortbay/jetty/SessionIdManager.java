/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.mortbay.component.LifeCycle;

public interface SessionIdManager
extends LifeCycle {
    public boolean idInUse(String var1);

    public void addSession(HttpSession var1);

    public void removeSession(HttpSession var1);

    public void invalidateAll(String var1);

    public String newSessionId(HttpServletRequest var1, long var2);

    public String getWorkerName();

    public String getClusterId(String var1);

    public String getNodeId(String var1, HttpServletRequest var2);
}

