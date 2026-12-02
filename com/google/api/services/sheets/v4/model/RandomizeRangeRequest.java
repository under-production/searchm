/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;

public final class RandomizeRangeRequest
extends GenericJson {
    @Key
    private GridRange range;

    public GridRange getRange() {
        return this.range;
    }

    public RandomizeRangeRequest setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public RandomizeRangeRequest set(String string, Object object) {
        return (RandomizeRangeRequest)super.set(string, object);
    }

    public RandomizeRangeRequest clone() {
        return (RandomizeRangeRequest)super.clone();
    }
}

