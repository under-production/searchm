/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import java.util.EventListener;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.mortbay.component.LifeCycle;
import org.mortbay.jetty.SessionIdManager;
import org.mortbay.jetty.servlet.SessionHandler;

public interface SessionManager
extends LifeCycle {
    public static final String __SessionCookieProperty = "org.mortbay.jetty.servlet.SessionCookie";
    public static final String __DefaultSessionCookie = "JSESSIONID";
    public static final String __SessionURLProperty = "org.mortbay.jetty.servlet.SessionURL";
    public static final String __DefaultSessionURL = "jsessionid";
    public static final String __SessionDomainProperty = "org.mortbay.jetty.servlet.SessionDomain";
    public static final String __DefaultSessionDomain = null;
    public static final String __SessionPathProperty = "org.mortbay.jetty.servlet.SessionPath";
    public static final String __MaxAgeProperty = "org.mortbay.jetty.servlet.MaxAge";

    public HttpSession getHttpSession(String var1);

    public HttpSession newHttpSession(HttpServletRequest var1);

    public boolean getSecureCookies();

    public boolean getHttpOnly();

    public int getMaxInactiveInterval();

    public void setMaxInactiveInterval(int var1);

    public void setSessionHandler(SessionHandler var1);

    public void addEventListener(EventListener var1);

    public void removeEventListener(EventListener var1);

    public void clearEventListeners();

    public Cookie getSessionCookie(HttpSession var1, String var2, boolean var3);

    public SessionIdManager getIdManager();

    public SessionIdManager getMetaManager();

    public void setIdManager(SessionIdManager var1);

    public boolean isValid(HttpSession var1);

    public String getNodeId(HttpSession var1);

    public String getClusterId(HttpSession var1);

    public Cookie access(HttpSession var1, boolean var2);

    public void complete(HttpSession var1);

    public void setSessionCookie(String var1);

    public String getSessionCookie();

    public void setSessionURL(String var1);

    public String getSessionURL();

    public String getSessionURLPrefix();

    public void setSessionDomain(String var1);

    public String getSessionDomain();

    public void setSessionPath(String var1);

    public String getSessionPath();

    public void setMaxCookieAge(int var1);

    public int getMaxCookieAge();

    public boolean isUsingCookies();
}

