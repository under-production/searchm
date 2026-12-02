/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class GridCoordinate
extends GenericJson {
    @Key
    private Integer columnIndex;
    @Key
    private Integer rowIndex;
    @Key
    private Integer sheetId;

    public Integer getColumnIndex() {
        return this.columnIndex;
    }

    public GridCoordinate setColumnIndex(Integer n) {
        this.columnIndex = n;
        return this;
    }

    public Integer getRowIndex() {
        return this.rowIndex;
    }

    public GridCoordinate setRowIndex(Integer n) {
        this.rowIndex = n;
        return this;
    }

    public Integer getSheetId() {
        return this.sheetId;
    }

    public GridCoordinate setSheetId(Integer n) {
        this.sheetId = n;
        return this;
    }

    public GridCoordinate set(String string, Object object) {
        return (GridCoordinate)super.set(string, object);
    }

    public GridCoordinate clone() {
        return (GridCoordinate)super.clone();
    }
}

