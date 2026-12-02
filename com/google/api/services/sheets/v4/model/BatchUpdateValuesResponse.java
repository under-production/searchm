/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.UpdateValuesResponse;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BatchUpdateValuesResponse
extends GenericJson {
    @Key
    private List<UpdateValuesResponse> responses;
    @Key
    private String spreadsheetId;
    @Key
    private Integer totalUpdatedCells;
    @Key
    private Integer totalUpdatedColumns;
    @Key
    private Integer totalUpdatedRows;
    @Key
    private Integer totalUpdatedSheets;

    public List<UpdateValuesResponse> getResponses() {
        return this.responses;
    }

    public BatchUpdateValuesResponse setResponses(List<UpdateValuesResponse> list) {
        this.responses = list;
        return this;
    }

    public String getSpreadsheetId() {
        return this.spreadsheetId;
    }

    public BatchUpdateValuesResponse setSpreadsheetId(String string) {
        this.spreadsheetId = string;
        return this;
    }

    public Integer getTotalUpdatedCells() {
        return this.totalUpdatedCells;
    }

    public BatchUpdateValuesResponse setTotalUpdatedCells(Integer n) {
        this.totalUpdatedCells = n;
        return this;
    }

    public Integer getTotalUpdatedColumns() {
        return this.totalUpdatedColumns;
    }

    public BatchUpdateValuesResponse setTotalUpdatedColumns(Integer n) {
        this.totalUpdatedColumns = n;
        return this;
    }

    public Integer getTotalUpdatedRows() {
        return this.totalUpdatedRows;
    }

    public BatchUpdateValuesResponse setTotalUpdatedRows(Integer n) {
        this.totalUpdatedRows = n;
        return this;
    }

    public Integer getTotalUpdatedSheets() {
        return this.totalUpdatedSheets;
    }

    public BatchUpdateValuesResponse setTotalUpdatedSheets(Integer n) {
        this.totalUpdatedSheets = n;
        return this;
    }

    @Override
    public BatchUpdateValuesResponse set(String string, Object object) {
        return (BatchUpdateValuesResponse)super.set(string, object);
    }

    @Override
    public BatchUpdateValuesResponse clone() {
        return (BatchUpdateValuesResponse)super.clone();
    }
}

