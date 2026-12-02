/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis.services.json;

import com.google.api.client.googleapis.services.AbstractGoogleClientRequest;
import com.google.api.client.googleapis.services.CommonGoogleClientRequestInitializer;
import com.google.api.client.googleapis.services.json.AbstractGoogleJsonClientRequest;
import java.io.IOException;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CommonGoogleJsonClientRequestInitializer
extends CommonGoogleClientRequestInitializer {
    public CommonGoogleJsonClientRequestInitializer() {
    }

    public CommonGoogleJsonClientRequestInitializer(String key) {
        super(key);
    }

    public CommonGoogleJsonClientRequestInitializer(String key, String userIp) {
        super(key, userIp);
    }

    @Override
    public final void initialize(AbstractGoogleClientRequest<?> request) throws IOException {
        super.initialize(request);
        this.initializeJsonRequest((AbstractGoogleJsonClientRequest)request);
    }

    protected void initializeJsonRequest(AbstractGoogleJsonClientRequest<?> request) throws IOException {
    }
}

