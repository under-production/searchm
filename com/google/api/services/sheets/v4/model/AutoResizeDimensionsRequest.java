/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DimensionRange;

public final class AutoResizeDimensionsRequest
extends GenericJson {
    @Key
    private DimensionRange dimensions;

    public DimensionRange getDimensions() {
        return this.dimensions;
    }

    public AutoResizeDimensionsRequest setDimensions(DimensionRange dimensionRange) {
        this.dimensions = dimensionRange;
        return this;
    }

    public AutoResizeDimensionsRequest set(String string, Object object) {
        return (AutoResizeDimensionsRequest)super.set(string, object);
    }

    public AutoResizeDimensionsRequest clone() {
        return (AutoResizeDimensionsRequest)super.clone();
    }
}

