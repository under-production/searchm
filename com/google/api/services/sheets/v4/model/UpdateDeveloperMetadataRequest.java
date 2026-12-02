/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DataFilter;
import com.google.api.services.sheets.v4.model.DeveloperMetadata;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class UpdateDeveloperMetadataRequest
extends GenericJson {
    @Key
    private List<DataFilter> dataFilters;
    @Key
    private DeveloperMetadata developerMetadata;
    @Key
    private String fields;

    public List<DataFilter> getDataFilters() {
        return this.dataFilters;
    }

    public UpdateDeveloperMetadataRequest setDataFilters(List<DataFilter> list) {
        this.dataFilters = list;
        return this;
    }

    public DeveloperMetadata getDeveloperMetadata() {
        return this.developerMetadata;
    }

    public UpdateDeveloperMetadataRequest setDeveloperMetadata(DeveloperMetadata developerMetadata) {
        this.developerMetadata = developerMetadata;
        return this;
    }

    public String getFields() {
        return this.fields;
    }

    public UpdateDeveloperMetadataRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    @Override
    public UpdateDeveloperMetadataRequest set(String string, Object object) {
        return (UpdateDeveloperMetadataRequest)super.set(string, object);
    }

    @Override
    public UpdateDeveloperMetadataRequest clone() {
        return (UpdateDeveloperMetadataRequest)super.clone();
    }
}

