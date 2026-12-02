/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis.notifications;

import com.google.api.client.googleapis.notifications.StoredChannel;
import com.google.api.client.googleapis.notifications.TypedNotification;
import com.google.api.client.googleapis.notifications.UnparsedNotification;
import com.google.api.client.googleapis.notifications.UnparsedNotificationCallback;
import com.google.api.client.http.HttpMediaType;
import com.google.api.client.util.Beta;
import com.google.api.client.util.ObjectParser;
import com.google.api.client.util.Preconditions;
import java.io.IOException;
import java.nio.charset.Charset;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
@Beta
public abstract class TypedNotificationCallback<T>
implements UnparsedNotificationCallback {
    private static final long serialVersionUID = 1L;

    protected abstract void onNotification(StoredChannel var1, TypedNotification<T> var2) throws IOException;

    protected abstract ObjectParser getObjectParser() throws IOException;

    protected abstract Class<T> getDataClass() throws IOException;

    @Override
    public final void onNotification(StoredChannel storedChannel, UnparsedNotification notification) throws IOException {
        TypedNotification<T> typedNotification = new TypedNotification<T>(notification);
        String contentType = notification.getContentType();
        if (contentType != null) {
            Charset charset = new HttpMediaType(contentType).getCharsetParameter();
            Class<T> dataClass = Preconditions.checkNotNull(this.getDataClass());
            typedNotification.setContent(this.getObjectParser().parseAndClose(notification.getContentStream(), charset, dataClass));
        }
        this.onNotification(storedChannel, typedNotification);
    }
}

