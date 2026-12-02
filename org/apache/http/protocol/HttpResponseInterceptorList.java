/*
 * Decompiled with CFR 0.152.
 */
package org.apache.http.protocol;

import java.util.List;
import org.apache.http.HttpResponseInterceptor;

public interface HttpResponseInterceptorList {
    public void addResponseInterceptor(HttpResponseInterceptor var1);

    public void addResponseInterceptor(HttpResponseInterceptor var1, int var2);

    public int getResponseInterceptorCount();

    public HttpResponseInterceptor getResponseInterceptor(int var1);

    public void clearResponseInterceptors();

    public void removeResponseInterceptorByClass(Class var1);

    public void setInterceptors(List var1);
}

