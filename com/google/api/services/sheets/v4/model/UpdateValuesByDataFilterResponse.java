/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.DataFilter;
import com.google.api.services.sheets.v4.model.ValueRange;

public final class UpdateValuesByDataFilterResponse
extends GenericJson {
    @Key
    private DataFilter dataFilter;
    @Key
    private Integer updatedCells;
    @Key
    private Integer updatedColumns;
    @Key
    private ValueRange updatedData;
    @Key
    private String updatedRange;
    @Key
    private Integer updatedRows;

    public DataFilter getDataFilter() {
        return this.dataFilter;
    }

    public UpdateValuesByDataFilterResponse setDataFilter(DataFilter dataFilter) {
        this.dataFilter = dataFilter;
        return this;
    }

    public Integer getUpdatedCells() {
        return this.updatedCells;
    }

    public UpdateValuesByDataFilterResponse setUpdatedCells(Integer n) {
        this.updatedCells = n;
        return this;
    }

    public Integer getUpdatedColumns() {
        return this.updatedColumns;
    }

    public UpdateValuesByDataFilterResponse setUpdatedColumns(Integer n) {
        this.updatedColumns = n;
        return this;
    }

    public ValueRange getUpdatedData() {
        return this.updatedData;
    }

    public UpdateValuesByDataFilterResponse setUpdatedData(ValueRange valueRange) {
        this.updatedData = valueRange;
        return this;
    }

    public String getUpdatedRange() {
        return this.updatedRange;
    }

    public UpdateValuesByDataFilterResponse setUpdatedRange(String string) {
        this.updatedRange = string;
        return this;
    }

    public Integer getUpdatedRows() {
        return this.updatedRows;
    }

    public UpdateValuesByDataFilterResponse setUpdatedRows(Integer n) {
        this.updatedRows = n;
        return this;
    }

    public UpdateValuesByDataFilterResponse set(String string, Object object) {
        return (UpdateValuesByDataFilterResponse)super.set(string, object);
    }

    public UpdateValuesByDataFilterResponse clone() {
        return (UpdateValuesByDataFilterResponse)super.clone();
    }
}

