/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;
import com.google.api.services.sheets.v4.model.FilterView;

public final class UpdateFilterViewRequest
extends GenericJson {
    @Key
    private String fields;
    @Key
    private FilterView filter;

    public String getFields() {
        return this.fields;
    }

    public UpdateFilterViewRequest setFields(String string) {
        this.fields = string;
        return this;
    }

    public FilterView getFilter() {
        return this.filter;
    }

    public UpdateFilterViewRequest setFilter(FilterView filterView) {
        this.filter = filterView;
        return this;
    }

    public UpdateFilterViewRequest set(String string, Object object) {
        return (UpdateFilterViewRequest)super.set(string, object);
    }

    public UpdateFilterViewRequest clone() {
        return (UpdateFilterViewRequest)super.clone();
    }
}

