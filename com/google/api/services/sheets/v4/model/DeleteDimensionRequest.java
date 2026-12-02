/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DimensionRange;

public final class DeleteDimensionRequest
extends GenericJson {
    @Key
    private DimensionRange range;

    public DimensionRange getRange() {
        return this.range;
    }

    public DeleteDimensionRequest setRange(DimensionRange dimensionRange) {
        this.range = dimensionRange;
        return this;
    }

    public DeleteDimensionRequest set(String string, Object object) {
        return (DeleteDimensionRequest)super.set(string, object);
    }

    public DeleteDimensionRequest clone() {
        return (DeleteDimensionRequest)super.clone();
    }
}

