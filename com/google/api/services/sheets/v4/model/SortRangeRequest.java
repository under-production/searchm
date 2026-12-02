/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.GridRange;
import com.google.api.services.sheets.v4.model.SortSpec;
import java.util.List;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public final class SortRangeRequest
extends GenericJson {
    @Key
    private GridRange range;
    @Key
    private List<SortSpec> sortSpecs;

    public GridRange getRange() {
        return this.range;
    }

    public SortRangeRequest setRange(GridRange gridRange) {
        this.range = gridRange;
        return this;
    }

    public List<SortSpec> getSortSpecs() {
        return this.sortSpecs;
    }

    public SortRangeRequest setSortSpecs(List<SortSpec> list) {
        this.sortSpecs = list;
        return this;
    }

    @Override
    public SortRangeRequest set(String string, Object object) {
        return (SortRangeRequest)super.set(string, object);
    }

    @Override
    public SortRangeRequest clone() {
        return (SortRangeRequest)super.clone();
    }
}

