/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.client.googleapis.notifications;

import com.google.api.client.googleapis.notifications.AbstractNotification;
import com.google.api.client.googleapis.notifications.UnparsedNotification;
import com.google.api.client.util.Beta;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
@Beta
public class TypedNotification<T>
extends AbstractNotification {
    private T content;

    public TypedNotification(long messageNumber, String resourceState, String resourceId, String resourceUri, String channelId) {
        super(messageNumber, resourceState, resourceId, resourceUri, channelId);
    }

    public TypedNotification(UnparsedNotification sourceNotification) {
        super(sourceNotification);
    }

    public final T getContent() {
        return this.content;
    }

    public TypedNotification<T> setContent(T content) {
        this.content = content;
        return this;
    }

    @Override
    public TypedNotification<T> setMessageNumber(long messageNumber) {
        return (TypedNotification)super.setMessageNumber(messageNumber);
    }

    @Override
    public TypedNotification<T> setResourceState(String resourceState) {
        return (TypedNotification)super.setResourceState(resourceState);
    }

    @Override
    public TypedNotification<T> setResourceId(String resourceId) {
        return (TypedNotification)super.setResourceId(resourceId);
    }

    @Override
    public TypedNotification<T> setResourceUri(String resourceUri) {
        return (TypedNotification)super.setResourceUri(resourceUri);
    }

    @Override
    public TypedNotification<T> setChannelId(String channelId) {
        return (TypedNotification)super.setChannelId(channelId);
    }

    @Override
    public TypedNotification<T> setChannelExpiration(String channelExpiration) {
        return (TypedNotification)super.setChannelExpiration(channelExpiration);
    }

    @Override
    public TypedNotification<T> setChannelToken(String channelToken) {
        return (TypedNotification)super.setChannelToken(channelToken);
    }

    @Override
    public TypedNotification<T> setChanged(String changed) {
        return (TypedNotification)super.setChanged(changed);
    }

    @Override
    public String toString() {
        return super.toStringHelper().add("content", this.content).toString();
    }
}

