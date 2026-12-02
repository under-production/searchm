/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DataFilter;

public final class DeleteDeveloperMetadataRequest
extends GenericJson {
    @Key
    private DataFilter dataFilter;

    public DataFilter getDataFilter() {
        return this.dataFilter;
    }

    public DeleteDeveloperMetadataRequest setDataFilter(DataFilter dataFilter) {
        this.dataFilter = dataFilter;
        return this;
    }

    public DeleteDeveloperMetadataRequest set(String string, Object object) {
        return (DeleteDeveloperMetadataRequest)super.set(string, object);
    }

    public DeleteDeveloperMetadataRequest clone() {
        return (DeleteDeveloperMetadataRequest)super.clone();
    }
}

