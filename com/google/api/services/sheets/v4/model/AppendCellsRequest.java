/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.RowData;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class AppendCellsRequest
extends GenericJson {
    @Key
    private String fields;
    @Key
    private List<RowData> rows;
    @Key
    private Integer sheetId;

    public String getFields() {
        return this.fields;
    }

    public AppendCellsRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public List<RowData> getRows() {
        return this.rows;
    }

    public AppendCellsRequest setRows(List<RowData> list) {
        this.rows = list;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public AppendCellsRequest setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    @Override
    public AppendCellsRequest set(String string, Object object) {
        return (AppendCellsRequest)super.set(string, object);
    }

    @Override
    public AppendCellsRequest clone() {
        return (AppendCellsRequest)super.clone();
    }
}

