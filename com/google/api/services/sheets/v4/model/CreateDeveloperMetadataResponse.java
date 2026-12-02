/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DeveloperMetadata;

public final class CreateDeveloperMetadataResponse
extends GenericJson {
    @Key
    private DeveloperMetadata developerMetadata;

    public DeveloperMetadata getDeveloperMetadata() {
        return this.developerMetadata;
    }

    public CreateDeveloperMetadataResponse setDeveloperMetadata(DeveloperMetadata developerMetadata) {
        this.developerMetadata = developerMetadata;
        return this;
    }

    public CreateDeveloperMetadataResponse set(String string, Object object) {
        return (CreateDeveloperMetadataResponse)super.set(string, object);
    }

    public CreateDeveloperMetadataResponse clone() {
        return (CreateDeveloperMetadataResponse)super.clone();
    }
}

