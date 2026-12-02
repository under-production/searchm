/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis.batch;

import com.google.api.client.http.HttpHeaders;
import java.io.IOException;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface BatchCallback<T, E> {
    public void onSuccess(T var1, HttpHeaders var2) throws IOException;

    public void onFailure(E var1, HttpHeaders var2) throws IOException;
}

