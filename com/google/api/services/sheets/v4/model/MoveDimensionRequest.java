/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DimensionRange;

public final class MoveDimensionRequest
extends GenericJson {
    @Key
    private Integer destinationIndex;
    @Key
    private DimensionRange source;

    public Integer getDestinationIndex() {
        return this.destinationIndex;
    }

    public MoveDimensionRequest setDestinationIndex(Integer n) {
        this.destinationIndex = n;
        return this;
    }

    public DimensionRange getSource() {
        return this.source;
    }

    public MoveDimensionRequest setSource(DimensionRange dimensionRange) {
        this.source = dimensionRange;
        return this;
    }

    public MoveDimensionRequest set(String string, Object object) {
        return (MoveDimensionRequest)super.set(string, object);
    }

    public MoveDimensionRequest clone() {
        return (MoveDimensionRequest)super.clone();
    }
}

