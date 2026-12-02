/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;

public final class DeleteRangeRequest
extends GenericJson {
    @Key
    private GridRange range;
    @Key
    private String shiftDimension;

    public GridRange getRange() {
        return this.range;
    }

    public DeleteRangeRequest setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public String getShiftDimension() {
        return this.shiftDimension;
    }

    public DeleteRangeRequest setShiftDimension(String string) {
        this.shiftDimension = string;
        return this;
    }

    public DeleteRangeRequest set(String string, Object object) {
        return (DeleteRangeRequest)super.set(string, object);
    }

    public DeleteRangeRequest clone() {
        return (DeleteRangeRequest)super.clone();
    }
}

