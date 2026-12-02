/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.util.Beta;
import java.io.IOException;

@Deprecated
@Beta
public interface CredentialStore {
    public boolean load(String var1, Credential var2) throws IOException;

    public void store(String var1, Credential var2) throws IOException;

    public void delete(String var1, Credential var2) throws IOException;
}

