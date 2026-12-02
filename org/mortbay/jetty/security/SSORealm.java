/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.security;

import java.security.Principal;
import org.mortbay.jetty.Request;
import org.mortbay.jetty.Response;
import org.mortbay.jetty.security.Credential;

public interface SSORealm {
    public Credential getSingleSignOn(Request var1, Response var2);

    public void setSingleSignOn(Request var1, Response var2, Principal var3, Credential var4);

    public void clearSingleSignOn(String var1);
}

