/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis.notifications.json;

import com.google.api.client.googleapis.notifications.TypedNotificationCallback;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.util.Beta;
import java.io.IOException;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
@Beta
public abstract class JsonNotificationCallback<T>
extends TypedNotificationCallback<T> {
    private static final long serialVersionUID = 1L;

    @Override
    protected final JsonObjectParser getObjectParser() throws IOException {
        return new JsonObjectParser(this.getJsonFactory());
    }

    protected abstract JsonFactory getJsonFactory() throws IOException;
}

