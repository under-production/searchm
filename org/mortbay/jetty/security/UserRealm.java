/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.security;

import java.security.Principal;
import org.mortbay.jetty.Request;

public interface UserRealm {
    public String getName();

    public Principal getPrincipal(String var1);

    public Principal authenticate(String var1, Object var2, Request var3);

    public boolean reauthenticate(Principal var1);

    public boolean isUserInRole(Principal var1, String var2);

    public void disassociate(Principal var1);

    public Principal pushRole(Principal var1, String var2);

    public Principal popRole(Principal var1);

    public void logout(Principal var1);
}

