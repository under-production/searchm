/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DeveloperMetadata;

public final class CreateDeveloperMetadataRequest
extends GenericJson {
    @Key
    private DeveloperMetadata developerMetadata;

    public DeveloperMetadata getDeveloperMetadata() {
        return this.developerMetadata;
    }

    public CreateDeveloperMetadataRequest setDeveloperMetadata(DeveloperMetadata developerMetadata) {
        this.developerMetadata = developerMetadata;
        return this;
    }

    public CreateDeveloperMetadataRequest set(String string, Object object) {
        return (CreateDeveloperMetadataRequest)super.set(string, object);
    }

    public CreateDeveloperMetadataRequest clone() {
        return (CreateDeveloperMetadataRequest)super.clone();
    }
}

