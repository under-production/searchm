/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.CellData;
import com.google.api.services.sheets.v4.model.GridRange;

public final class RepeatCellRequest
extends GenericJson {
    @Key
    private CellData cell;
    @Key
    private String fields;
    @Key
    private GridRange range;

    public CellData getCell() {
        return this.cell;
    }

    public RepeatCellRequest setCell(CellData cellData) {
        this.cell = cellData;
        return this;
    }

    public String getFields() {
        return this.fields;
    }

    public RepeatCellRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public GridRange getRange() {
        return this.range;
    }

    public RepeatCellRequest setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public RepeatCellRequest set(String string, Object object) {
        return (RepeatCellRequest)super.set(string, object);
    }

    public RepeatCellRequest clone() {
        return (RepeatCellRequest)super.clone();
    }
}

