/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DeveloperMetadataLookup;
import com.google.api.services.sheets.v4.model.GridRange;

public final class DataFilter
extends GenericJson {
    @Key
    private String a1Range;
    @Key
    private DeveloperMetadataLookup developerMetadataLookup;
    @Key
    private GridRange gridRange;

    public String getA1Range() {
        return this.a1Range;
    }

    public DataFilter setA1Range(String string) {
        this.a1Range = string;
        return this;
    }

    public DeveloperMetadataLookup getDeveloperMetadataLookup() {
        return this.developerMetadataLookup;
    }

    public DataFilter setDeveloperMetadataLookup(DeveloperMetadataLookup developerMetadataLookup) {
        this.developerMetadataLookup = developerMetadataLookup;
        return this;
    }

    public GridRange getGridRange() {
        return this.gridRange;
    }

    public DataFilter setGridRange(GridRange gridRange) {
        this.gridRange = gridRange;
        return this;
    }

    public DataFilter set(String string, Object object) {
        return (DataFilter)super.set(string, object);
    }

    public DataFilter clone() {
        return (DataFilter)super.clone();
    }
}

