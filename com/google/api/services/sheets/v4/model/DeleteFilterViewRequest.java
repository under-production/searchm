/*
 * Decompiled with CFR 0.152.
 */
package com.google.api.services.sheets.v4.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.util.Key;

public final class DeleteFilterViewRequest
extends GenericJson {
    @Key
    private Integer filterId;

    public Integer getFilterId() {
        return this.filterId;
    }

    public DeleteFilterViewRequest setFilterId(Integer n) {
        this.filterId = n;
        return this;
    }

    public DeleteFilterViewRequest set(String string, Object object) {
        return (DeleteFilterViewRequest)super.set(string, object);
    }

    public DeleteFilterViewRequest clone() {
        return (DeleteFilterViewRequest)super.clone();
    }
}

