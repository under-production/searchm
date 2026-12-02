/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DeveloperMetadata;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class DeleteDeveloperMetadataResponse
extends GenericJson {
    @Key
    private List<DeveloperMetadata> deletedDeveloperMetadata;

    public List<DeveloperMetadata> getDeletedDeveloperMetadata() {
        return this.deletedDeveloperMetadata;
    }

    public DeleteDeveloperMetadataResponse setDeletedDeveloperMetadata(List<DeveloperMetadata> list) {
        this.deletedDeveloperMetadata = list;
        return this;
    }

    @Override
    public DeleteDeveloperMetadataResponse set(String string, Object object) {
        return (DeleteDeveloperMetadataResponse)super.set(string, object);
    }

    @Override
    public DeleteDeveloperMetadataResponse clone() {
        return (DeleteDeveloperMetadataResponse)super.clone();
    }
}

