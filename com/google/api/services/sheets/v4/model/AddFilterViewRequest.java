/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.FilterView;

public final class AddFilterViewRequest
extends GenericJson {
    @Key
    private FilterView filter;

    public FilterView getFilter() {
        return this.filter;
    }

    public AddFilterViewRequest setFilter(FilterView filterView) {
        this.filter = filterView;
        return this;
    }

    public AddFilterViewRequest set(String string, Object object) {
        return (AddFilterViewRequest)super.set(string, object);
    }

    public AddFilterViewRequest clone() {
        return (AddFilterViewRequest)super.clone();
    }
}

