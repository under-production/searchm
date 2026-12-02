/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.FilterView;

public final class DuplicateFilterViewResponse
extends GenericJson {
    @Key
    private FilterView filter;

    public FilterView getFilter() {
        return this.filter;
    }

    public DuplicateFilterViewResponse setFilter(FilterView filterView) {
        this.filter = filterView;
        return this;
    }

    public DuplicateFilterViewResponse set(String string, Object object) {
        return (DuplicateFilterViewResponse)super.set(string, object);
    }

    public DuplicateFilterViewResponse clone() {
        return (DuplicateFilterViewResponse)super.clone();
    }
}

