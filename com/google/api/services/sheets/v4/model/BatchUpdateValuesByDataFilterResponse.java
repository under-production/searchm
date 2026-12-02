/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.UpdateValuesByDataFilterResponse;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class BatchUpdateValuesByDataFilterResponse
extends GenericJson {
    @Key
    private List<UpdateValuesByDataFilterResponse> responses;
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

    public List<UpdateValuesByDataFilterResponse> getResponses() {
        return this.responses;
    }

    public BatchUpdateValuesByDataFilterResponse setResponses(List<UpdateValuesByDataFilterResponse> list) {
        this.responses = list;
        return this;
    }

    public String getSpreadsheetId() {
        return this.spreadsheetId;
    }

    public BatchUpdateValuesByDataFilterResponse setSpreadsheetId(String string) {
        this.spreadsheetId = string;
        return this;
    }

    public Integer getTotalUpdatedCells() {
        return this.totalUpdatedCells;
    }

    public BatchUpdateValuesByDataFilterResponse setTotalUpdatedCells(Integer n) {
        this.totalUpdatedCells = n;
        return this;
    }

    public Integer getTotalUpdatedColumns() {
        return this.totalUpdatedColumns;
    }

    public BatchUpdateValuesByDataFilterResponse setTotalUpdatedColumns(Integer n) {
        this.totalUpdatedColumns = n;
        return this;
    }

    public Integer getTotalUpdatedRows() {
        return this.totalUpdatedRows;
    }

    public BatchUpdateValuesByDataFilterResponse setTotalUpdatedRows(Integer n) {
        this.totalUpdatedRows = n;
        return this;
    }

    public Integer getTotalUpdatedSheets() {
        return this.totalUpdatedSheets;
    }

    public BatchUpdateValuesByDataFilterResponse setTotalUpdatedSheets(Integer n) {
        this.totalUpdatedSheets = n;
        return this;
    }

    @Override
    public BatchUpdateValuesByDataFilterResponse set(String string, Object object) {
        return (BatchUpdateValuesByDataFilterResponse)super.set(string, object);
    }

    @Override
    public BatchUpdateValuesByDataFilterResponse clone() {
        return (BatchUpdateValuesByDataFilterResponse)super.clone();
    }

    static {
        Data.nullOf(UpdateValuesByDataFilterResponse.class);
    }
}

