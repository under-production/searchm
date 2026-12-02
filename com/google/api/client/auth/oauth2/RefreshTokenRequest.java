/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.auth.oauth2.TokenRequest;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;
import java.util.Collection;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class RefreshTokenRequest
extends TokenRequest {
    @Key(value="refresh_token")
    private String refreshToken;

    public RefreshTokenRequest(HttpTransport transport, JsonFactory jsonFactory, GenericUrl tokenServerUrl, String refreshToken) {
        super(transport, jsonFactory, tokenServerUrl, "refresh_token");
        this.setRefreshToken(refreshToken);
    }

    @Override
    public RefreshTokenRequest setRequestInitializer(HttpRequestInitializer requestInitializer) {
        return (RefreshTokenRequest)super.setRequestInitializer(requestInitializer);
    }

    @Override
    public RefreshTokenRequest setTokenServerUrl(GenericUrl tokenServerUrl) {
        return (RefreshTokenRequest)super.setTokenServerUrl(tokenServerUrl);
    }

    @Override
    public RefreshTokenRequest setScopes(Collection<String> scopes) {
        return (RefreshTokenRequest)super.setScopes(scopes);
    }

    @Override
    public RefreshTokenRequest setGrantType(String grantType) {
        return (RefreshTokenRequest)super.setGrantType(grantType);
    }

    @Override
    public RefreshTokenRequest setClientAuthentication(HttpExecuteInterceptor clientAuthentication) {
        return (RefreshTokenRequest)super.setClientAuthentication(clientAuthentication);
    }

    public final String getRefreshToken() {
        return this.refreshToken;
    }

    public RefreshTokenRequest setRefreshToken(String refreshToken) {
        this.refreshToken = Preconditions.checkNotNull(refreshToken);
        return this;
    }

    @Override
    public RefreshTokenRequest set(String fieldName, Object value) {
        return (RefreshTokenRequest)super.set(fieldName, value);
    }
}

