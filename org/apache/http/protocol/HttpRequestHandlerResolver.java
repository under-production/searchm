/*
 * Decompiled with CFR 0.152.
 */
package org.apache.http.protocol;

import org.apache.http.protocol.HttpRequestHandler;

public interface HttpRequestHandlerResolver {
    public HttpRequestHandler lookup(String var1);
}

