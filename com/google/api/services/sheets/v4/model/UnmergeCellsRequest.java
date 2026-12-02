/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;

public final class UnmergeCellsRequest
extends GenericJson {
    @Key
    private GridRange range;

    public GridRange getRange() {
        return this.range;
    }

    public UnmergeCellsRequest setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public UnmergeCellsRequest set(String string, Object object) {
        return (UnmergeCellsRequest)super.set(string, object);
    }

    public UnmergeCellsRequest clone() {
        return (UnmergeCellsRequest)super.clone();
    }
}

