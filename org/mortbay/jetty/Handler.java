/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.mortbay.component.LifeCycle;
import org.mortbay.jetty.Server;

public interface Handler
extends LifeCycle {
    public static final int DEFAULT = 0;
    public static final int REQUEST = 1;
    public static final int FORWARD = 2;
    public static final int INCLUDE = 4;
    public static final int ERROR = 8;
    public static final int ALL = 15;

    public void handle(String var1, HttpServletRequest var2, HttpServletResponse var3, int var4) throws IOException, ServletException;

    public void setServer(Server var1);

    public Server getServer();

    public void destroy();
}

