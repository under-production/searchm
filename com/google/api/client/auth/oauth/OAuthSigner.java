/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.auth.oauth;

import com.google.api.client.util.Beta;
import java.security.GeneralSecurityException;

@Beta
public interface OAuthSigner {
    public String getSignatureMethod();

    public String computeSignature(String var1) throws GeneralSecurityException;
}

