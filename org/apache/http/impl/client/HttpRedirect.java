/*
 * Decompiled with CFR 0.152.
 */
package org.apache.http.impl.client;

import java.net.URI;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.client.methods.HttpRequestBase;

@NotThreadSafe
class HttpRedirect
extends HttpRequestBase {
    private String method;

    public HttpRedirect(String method, URI uri) {
        this.method = method.equalsIgnoreCase("HEAD") ? "HEAD" : "GET";
        this.setURI(uri);
    }

    public String getMethod() {
        return this.method;
    }
}

