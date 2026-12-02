/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.security;

import java.io.IOException;
import java.io.Serializable;
import java.security.Principal;
import org.mortbay.jetty.Request;
import org.mortbay.jetty.Response;
import org.mortbay.jetty.security.UserRealm;

public interface Authenticator
extends Serializable {
    public Principal authenticate(UserRealm var1, String var2, Request var3, Response var4) throws IOException;

    public String getAuthMethod();
}

