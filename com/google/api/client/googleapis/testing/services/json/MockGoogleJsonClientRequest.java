/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis.testing.services.json;

import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClient;
import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest;
import com.google.api.client.googleapis.testing.services.json.MockGoogleJsonClient;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.util.Beta;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
@Beta
public class MockGoogleJsonClientRequest<T>
extends AbstractGoogleJsonClientRequest<T> {
    public MockGoogleJsonClientRequest(AbstractGoogleJsonClient client, String method, String uriTemplate, Object content, Class<T> responseClass) {
        super(client, method, uriTemplate, content, responseClass);
    }

    @Override
    public MockGoogleJsonClient getAbstractGoogleClient() {
        return (MockGoogleJsonClient)super.getAbstractGoogleClient();
    }

    @Override
    public MockGoogleJsonClientRequest<T> setDisableGZipContent(boolean disableGZipContent) {
        return (MockGoogleJsonClientRequest)super.setDisableGZipContent(disableGZipContent);
    }

    @Override
    public MockGoogleJsonClientRequest<T> setRequestHeaders(HttpHeaders headers) {
        return (MockGoogleJsonClientRequest)super.setRequestHeaders(headers);
    }
}

