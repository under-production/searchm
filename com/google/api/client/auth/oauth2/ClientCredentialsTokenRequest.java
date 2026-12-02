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
import java.util.Collection;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class ClientCredentialsTokenRequest
extends TokenRequest {
    public ClientCredentialsTokenRequest(HttpTransport transport, JsonFactory jsonFactory, GenericUrl tokenServerUrl) {
        super(transport, jsonFactory, tokenServerUrl, "client_credentials");
    }

    @Override
    public ClientCredentialsTokenRequest setRequestInitializer(HttpRequestInitializer requestInitializer) {
        return (ClientCredentialsTokenRequest)super.setRequestInitializer(requestInitializer);
    }

    @Override
    public ClientCredentialsTokenRequest setTokenServerUrl(GenericUrl tokenServerUrl) {
        return (ClientCredentialsTokenRequest)super.setTokenServerUrl(tokenServerUrl);
    }

    @Override
    public ClientCredentialsTokenRequest setScopes(Collection<String> scopes) {
        return (ClientCredentialsTokenRequest)super.setScopes(scopes);
    }

    @Override
    public ClientCredentialsTokenRequest setGrantType(String grantType) {
        return (ClientCredentialsTokenRequest)super.setGrantType(grantType);
    }

    @Override
    public ClientCredentialsTokenRequest setClientAuthentication(HttpExecuteInterceptor clientAuthentication) {
        return (ClientCredentialsTokenRequest)super.setClientAuthentication(clientAuthentication);
    }

    @Override
    public ClientCredentialsTokenRequest set(String fieldName, Object value) {
        return (ClientCredentialsTokenRequest)super.set(fieldName, value);
    }
}

