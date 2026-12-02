/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridCoordinate;
import com.google.api.services.sheets.v4.model.GridRange;
import com.google.api.services.sheets.v4.model.RowData;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class UpdateCellsRequest
extends GenericJson {
    @Key
    private String fields;
    @Key
    private GridRange range;
    @Key
    private List<RowData> rows;
    @Key
    private GridCoordinate start;

    public String getFields() {
        return this.fields;
    }

    public UpdateCellsRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public GridRange getRange() {
        return this.range;
    }

    public UpdateCellsRequest setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public List<RowData> getRows() {
        return this.rows;
    }

    public UpdateCellsRequest setRows(List<RowData> list) {
        this.rows = list;
        return this;
    }

    public GridCoordinate getStart() {
        return this.start;
    }

    public UpdateCellsRequest setStart(GridCoordinate gridCoordinate) {
        this.start = gridCoordinate;
        return this;
    }

    @Override
    public UpdateCellsRequest set(String string, Object object) {
        return (UpdateCellsRequest)super.set(string, object);
    }

    @Override
    public UpdateCellsRequest clone() {
        return (UpdateCellsRequest)super.clone();
    }

    static {
        Data.nullOf(RowData.class);
    }
}

