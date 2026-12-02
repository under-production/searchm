/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.ValueRange;

public final class UpdateValuesResponse
extends GenericJson {
    @Key
    private String spreadsheetId;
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

    public String getSpreadsheetId() {
        return this.spreadsheetId;
    }

    public UpdateValuesResponse setSpreadsheetId(String string) {
        this.spreadsheetId = string;
        return this;
    }

    public Integer getUpdatedCells() {
        return this.updatedCells;
    }

    public UpdateValuesResponse setUpdatedCells(Integer n) {
        this.updatedCells = n;
        return this;
    }

    public Integer getUpdatedColumns() {
        return this.updatedColumns;
    }

    public UpdateValuesResponse setUpdatedColumns(Integer n) {
        this.updatedColumns = n;
        return this;
    }

    public ValueRange getUpdatedData() {
        return this.updatedData;
    }

    public UpdateValuesResponse setUpdatedData(ValueRange valueRange) {
        this.updatedData = valueRange;
        return this;
    }

    public String getUpdatedRange() {
        return this.updatedRange;
    }

    public UpdateValuesResponse setUpdatedRange(String string) {
        this.updatedRange = string;
        return this;
    }

    public Integer getUpdatedRows() {
        return this.updatedRows;
    }

    public UpdateValuesResponse setUpdatedRows(Integer n) {
        this.updatedRows = n;
        return this;
    }

    public UpdateValuesResponse set(String string, Object object) {
        return (UpdateValuesResponse)super.set(string, object);
    }

    public UpdateValuesResponse clone() {
        return (UpdateValuesResponse)super.clone();
    }
}

