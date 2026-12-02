/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DimensionRange;

public final class InsertDimensionRequest
extends GenericJson {
    @Key
    private Boolean inheritFromBefore;
    @Key
    private DimensionRange range;

    public Boolean getInheritFromBefore() {
        return this.inheritFromBefore;
    }

    public InsertDimensionRequest setInheritFromBefore(Boolean bl) {
        this.inheritFromBefore = bl;
        return this;
    }

    public DimensionRange getRange() {
        return this.range;
    }

    public InsertDimensionRequest setRange(DimensionRange dimensionRange) {
        this.range = dimensionRange;
        return this;
    }

    public InsertDimensionRequest set(String string, Object object) {
        return (InsertDimensionRequest)super.set(string, object);
    }

    public InsertDimensionRequest clone() {
        return (InsertDimensionRequest)super.clone();
    }
}

