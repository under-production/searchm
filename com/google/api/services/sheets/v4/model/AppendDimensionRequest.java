/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class AppendDimensionRequest
extends GenericJson {
    @Key
    private String dimension;
    @Key
    private Integer length;
    @Key
    private Integer sheetId;

    public String getDimension() {
        return this.dimension;
    }

    public AppendDimensionRequest setDimension(String string) {
        this.dimension = string;
        return this;
    }

    public Integer getLength() {
        return this.length;
    }

    public AppendDimensionRequest setLength(Integer n) {
        this.length = n;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public AppendDimensionRequest setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public AppendDimensionRequest set(String string, Object object) {
        return (AppendDimensionRequest)super.set(string, object);
    }

    public AppendDimensionRequest clone() {
        return (AppendDimensionRequest)super.clone();
    }
}

