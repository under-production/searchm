/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;

public final class InsertRangeRequest
extends GenericJson {
    @Key
    private GridRange range;
    @Key
    private String shiftDimension;

    public GridRange getRange() {
        return this.range;
    }

    public InsertRangeRequest setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public String getShiftDimension() {
        return this.shiftDimension;
    }

    public InsertRangeRequest setShiftDimension(String string) {
        this.shiftDimension = string;
        return this;
    }

    public InsertRangeRequest set(String string, Object object) {
        return (InsertRangeRequest)super.set(string, object);
    }

    public InsertRangeRequest clone() {
        return (InsertRangeRequest)super.clone();
    }
}

