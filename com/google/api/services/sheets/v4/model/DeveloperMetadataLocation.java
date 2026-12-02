/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DimensionRange;

public final class DeveloperMetadataLocation
extends GenericJson {
    @Key
    private DimensionRange dimensionRange;
    @Key
    private String locationType;
    @Key
    private Integer sheetId;
    @Key
    private Boolean spreadsheet;

    public DimensionRange getDimensionRange() {
        return this.dimensionRange;
    }

    public DeveloperMetadataLocation setDimensionRange(DimensionRange dimensionRange) {
        this.dimensionRange = dimensionRange;
        return this;
    }

    public String getLocationType() {
        return this.locationType;
    }

    public DeveloperMetadataLocation setLocationType(String string) {
        this.locationType = string;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public DeveloperMetadataLocation setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public Boolean getSpreadsheet() {
        return this.spreadsheet;
    }

    public DeveloperMetadataLocation setSpreadsheet(Boolean bl) {
        this.spreadsheet = bl;
        return this;
    }

    public DeveloperMetadataLocation set(String string, Object object) {
        return (DeveloperMetadataLocation)super.set(string, object);
    }

    public DeveloperMetadataLocation clone() {
        return (DeveloperMetadataLocation)super.clone();
    }
}

