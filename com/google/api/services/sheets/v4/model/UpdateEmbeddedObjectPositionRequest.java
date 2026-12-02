/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.EmbeddedObjectPosition;

public final class UpdateEmbeddedObjectPositionRequest
extends GenericJson {
    @Key
    private String fields;
    @Key
    private EmbeddedObjectPosition newPosition;
    @Key
    private Integer objectId;

    public String getFields() {
        return this.fields;
    }

    public UpdateEmbeddedObjectPositionRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public EmbeddedObjectPosition getNewPosition() {
        return this.newPosition;
    }

    public UpdateEmbeddedObjectPositionRequest setNewPosition(EmbeddedObjectPosition embeddedObjectPosition) {
        this.newPosition = embeddedObjectPosition;
        return this;
    }

    public Integer getObjectId() {
        return this.objectId;
    }

    public UpdateEmbeddedObjectPositionRequest setObjectId(Integer n) {
        this.objectId = n;
        return this;
    }

    public UpdateEmbeddedObjectPositionRequest set(String string, Object object) {
        return (UpdateEmbeddedObjectPositionRequest)super.set(string, object);
    }

    public UpdateEmbeddedObjectPositionRequest clone() {
        return (UpdateEmbeddedObjectPositionRequest)super.clone();
    }
}

