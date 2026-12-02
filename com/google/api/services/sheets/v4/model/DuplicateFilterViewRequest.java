/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class DuplicateFilterViewRequest
extends GenericJson {
    @Key
    private Integer filterId;

    public Integer getFilterId() {
        return this.filterId;
    }

    public DuplicateFilterViewRequest setFilterId(Integer n) {
        this.filterId = n;
        return this;
    }

    public DuplicateFilterViewRequest set(String string, Object object) {
        return (DuplicateFilterViewRequest)super.set(string, object);
    }

    public DuplicateFilterViewRequest clone() {
        return (DuplicateFilterViewRequest)super.clone();
    }
}

