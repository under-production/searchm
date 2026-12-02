/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis.batch.json;

import com.google.api.client.googleapis.batch.BatchCallback;
import com.google.api.client.googleapis.json.GoogleJsonError;
import com.google.api.client.googleapis.json.GoogleJsonErrorContainer;
import com.google.api.client.http.HttpHeaders;
import java.io.IOException;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public abstract class JsonBatchCallback<T>
implements BatchCallback<T, GoogleJsonErrorContainer> {
    @Override
    public final void onFailure(GoogleJsonErrorContainer e, HttpHeaders responseHeaders) throws IOException {
        this.onFailure(e.getError(), responseHeaders);
    }

    @Override
    public abstract void onFailure(GoogleJsonError var1, HttpHeaders var2) throws IOException;
}

