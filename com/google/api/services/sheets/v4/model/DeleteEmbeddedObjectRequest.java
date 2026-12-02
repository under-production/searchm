/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class DeleteEmbeddedObjectRequest
extends GenericJson {
    @Key
    private Integer objectId;

    public Integer getObjectId() {
        return this.objectId;
    }

    public DeleteEmbeddedObjectRequest setObjectId(Integer n) {
        this.objectId = n;
        return this;
    }

    public DeleteEmbeddedObjectRequest set(String string, Object object) {
        return (DeleteEmbeddedObjectRequest)super.set(string, object);
    }

    public DeleteEmbeddedObjectRequest clone() {
        return (DeleteEmbeddedObjectRequest)super.clone();
    }
}

