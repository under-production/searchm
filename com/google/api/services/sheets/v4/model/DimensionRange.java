/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class DimensionRange
extends GenericJson {
    @Key
    private String dimension;
    @Key
    private Integer endIndex;
    @Key
    private Integer sheetId;
    @Key
    private Integer startIndex;

    public String getDimension() {
        return this.dimension;
    }

    public DimensionRange setDimension(String string) {
        this.dimension = string;
        return this;
    }

    public Integer getEndIndex() {
        return this.endIndex;
    }

    public DimensionRange setEndIndex(Integer n) {
        this.endIndex = n;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public DimensionRange setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public Integer getStartIndex() {
        return this.startIndex;
    }

    public DimensionRange setStartIndex(Integer n) {
        this.startIndex = n;
        return this;
    }

    public DimensionRange set(String string, Object object) {
        return (DimensionRange)super.set(string, object);
    }

    public DimensionRange clone() {
        return (DimensionRange)super.clone();
    }
}

