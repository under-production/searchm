/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;

public final class SourceAndDestination
extends GenericJson {
    @Key
    private String dimension;
    @Key
    private Integer fillLength;
    @Key
    private GridRange source;

    public String getDimension() {
        return this.dimension;
    }

    public SourceAndDestination setDimension(String string) {
        this.dimension = string;
        return this;
    }

    public Integer getFillLength() {
        return this.fillLength;
    }

    public SourceAndDestination setFillLength(Integer n) {
        this.fillLength = n;
        return this;
    }

    public GridRange getSource() {
        return this.source;
    }

    public SourceAndDestination setSource(GridRange gridRange) {
        this.source = gridRange;
        return this;
    }

    public SourceAndDestination set(String string, Object object) {
        return (SourceAndDestination)super.set(string, object);
    }

    public SourceAndDestination clone() {
        return (SourceAndDestination)super.clone();
    }
}

