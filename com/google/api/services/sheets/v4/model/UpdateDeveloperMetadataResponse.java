/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DeveloperMetadata;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class UpdateDeveloperMetadataResponse
extends GenericJson {
    @Key
    private List<DeveloperMetadata> developerMetadata;

    public List<DeveloperMetadata> getDeveloperMetadata() {
        return this.developerMetadata;
    }

    public UpdateDeveloperMetadataResponse setDeveloperMetadata(List<DeveloperMetadata> list) {
        this.developerMetadata = list;
        return this;
    }

    @Override
    public UpdateDeveloperMetadataResponse set(String string, Object object) {
        return (UpdateDeveloperMetadataResponse)super.set(string, object);
    }

    @Override
    public UpdateDeveloperMetadataResponse clone() {
        return (UpdateDeveloperMetadataResponse)super.clone();
    }

    static {
        Data.nullOf(DeveloperMetadata.class);
    }
}

