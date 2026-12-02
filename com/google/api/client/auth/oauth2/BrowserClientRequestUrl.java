/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.auth.oauth2.AuthorizationRequestUrl;
import java.util.Collection;
import java.util.Collections;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class BrowserClientRequestUrl
extends AuthorizationRequestUrl {
    public BrowserClientRequestUrl(String encodedAuthorizationServerUrl, String clientId) {
        super(encodedAuthorizationServerUrl, clientId, Collections.singleton("token"));
    }

    @Override
    public BrowserClientRequestUrl setResponseTypes(Collection<String> responseTypes) {
        return (BrowserClientRequestUrl)super.setResponseTypes(responseTypes);
    }

    @Override
    public BrowserClientRequestUrl setRedirectUri(String redirectUri) {
        return (BrowserClientRequestUrl)super.setRedirectUri(redirectUri);
    }

    @Override
    public BrowserClientRequestUrl setScopes(Collection<String> scopes) {
        return (BrowserClientRequestUrl)super.setScopes(scopes);
    }

    @Override
    public BrowserClientRequestUrl setClientId(String clientId) {
        return (BrowserClientRequestUrl)super.setClientId(clientId);
    }

    @Override
    public BrowserClientRequestUrl setState(String state) {
        return (BrowserClientRequestUrl)super.setState(state);
    }

    @Override
    public BrowserClientRequestUrl set(String fieldName, Object value) {
        return (BrowserClientRequestUrl)super.set(fieldName, value);
    }

    @Override
    public BrowserClientRequestUrl clone() {
        return (BrowserClientRequestUrl)super.clone();
    }
}

