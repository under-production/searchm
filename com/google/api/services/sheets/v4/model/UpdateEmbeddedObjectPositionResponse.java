/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.EmbeddedObjectPosition;

public final class UpdateEmbeddedObjectPositionResponse
extends GenericJson {
    @Key
    private EmbeddedObjectPosition position;

    public EmbeddedObjectPosition getPosition() {
        return this.position;
    }

    public UpdateEmbeddedObjectPositionResponse setPosition(EmbeddedObjectPosition embeddedObjectPosition) {
        this.position = embeddedObjectPosition;
        return this;
    }

    public UpdateEmbeddedObjectPositionResponse set(String string, Object object) {
        return (UpdateEmbeddedObjectPositionResponse)super.set(string, object);
    }

    public UpdateEmbeddedObjectPositionResponse clone() {
        return (UpdateEmbeddedObjectPositionResponse)super.clone();
    }
}

