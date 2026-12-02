/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;

public final class MergeCellsRequest
extends GenericJson {
    @Key
    private String mergeType;
    @Key
    private GridRange range;

    public String getMergeType() {
        return this.mergeType;
    }

    public MergeCellsRequest setMergeType(String string) {
        this.mergeType = string;
        return this;
    }

    public GridRange getRange() {
        return this.range;
    }

    public MergeCellsRequest setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public MergeCellsRequest set(String string, Object object) {
        return (MergeCellsRequest)super.set(string, object);
    }

    public MergeCellsRequest clone() {
        return (MergeCellsRequest)super.clone();
    }
}

